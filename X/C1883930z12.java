package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.0z12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883930z12 {
    public static boolean LIZIZ(Uri uri) {
        if (uri == null) {
            return false;
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
    }

    public static void LIZJ(String str, final InterfaceC1883950z14 interfaceC1883950z14) {
        if (str == null || str.isEmpty() || LIZIZ(Uri.parse(str))) {
            return;
        }
        ImagePipelineFactory.getInstance().getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(str), null).subscribe(new BaseDataSubscriber<Void>() { // from class: X.0z13
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<Void> dataSource) {
                InterfaceC1883950z14 interfaceC1883950z142 = interfaceC1883950z14;
                if (interfaceC1883950z142 != null) {
                    interfaceC1883950z142.LIZ();
                }
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<Void> dataSource) {
                InterfaceC1883950z14 interfaceC1883950z142 = interfaceC1883950z14;
                if (interfaceC1883950z142 != null) {
                    interfaceC1883950z142.LIZIZ();
                }
            }
        }, ThreadUtils.LIZIZ());
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ControllerListener controllerListener) {
        if (simpleDraweeView != null && simpleDraweeView.getContext() != null && urlModel != null && !CollectionUtils.isEmpty(urlModel.getUrlList())) {
            ImageRequest[] imageRequestArrLJIILJJIL = FrescoHelper.LJIILJJIL(urlModel, null, Priority.MEDIUM, null, Bitmap.Config.ARGB_8888);
            if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
                imageRequestArrLJIILJJIL[0].getSourceUri();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883810z0q(controllerListener));
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }
}
