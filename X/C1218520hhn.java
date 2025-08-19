package X;

import android.graphics.Bitmap;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import java.util.List;

/* renamed from: X.0hhn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218520hhn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RemoteImageView remoteImageView, UrlModel urlModel, int i, int i2, Priority priority, C1341880kul c1341880kul) {
        ResizeOptions resizeOptions;
        if (remoteImageView != null && urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null && urlList.isEmpty()) {
                return;
            }
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            ImageRequest[] imageRequestArrLJIILJJIL = FrescoHelper.LJIILJJIL(urlModel, resizeOptions, priority, null, Bitmap.Config.RGB_565);
            if (imageRequestArrLJIILJJIL == null || imageRequestArrLJIILJJIL.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(remoteImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) "");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
            imageRequestArrLJIILJJIL[0].getSourceUri();
            remoteImageView.getContext();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883810z0q(c1341880kul));
            remoteImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }
}
