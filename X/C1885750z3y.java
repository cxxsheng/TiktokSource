package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.FirstAvailableDataSourceSupplier;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.0z3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885750z3y implements InterfaceC1604770rkm {
    @Override // X.InterfaceC1604770rkm
    public final void LJJLIIIJJIZ(String str) {
        C1885740z3x.LIZJ(str, null);
    }

    @Override // X.InterfaceC1604770rkm
    public final void LJIIZILJ(boolean z) {
        if (z) {
            AnimatedDrawable2.setFrameSchedulerFactory(new InterfaceC1877650yqu() { // from class: X.0yqw
                @Override // X.InterfaceC1877650yqu
                public final InterfaceC1890990zCQ LIZ(AnimationBackend animationBackend, Object obj, int i, ImageFormat imageFormat) {
                    return new C1890170zB6(animationBackend);
                }
            });
        } else {
            AnimatedDrawable2.setFrameSchedulerFactory(null);
        }
    }

    @Override // X.InterfaceC1604770rkm
    public final String getImageFilePath(String str) {
        File file;
        Executor executor = C1885740z3x.LIZ;
        if (str == null || str.isEmpty()) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (!C632550Okk.LIZ.getValue().booleanValue() && !C1885740z3x.LIZIZ(uri)) {
            return "";
        }
        BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
        if (resource == null || (file = ((FileBinaryResource) resource).getFile()) == null) {
            return "";
        }
        return file.getAbsolutePath();
    }

    @Override // X.InterfaceC1604770rkm
    public final String LJJL(IImageModel iImageModel) {
        File file;
        ImageModel imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
        Executor executor = C1885740z3x.LIZ;
        if (imageModel != null && imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
            if (!C632550Okk.LIZ.getValue().booleanValue()) {
                for (ImageRequest imageRequest : C1885740z3x.LIZ(imageModel)) {
                    if (!ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest, null))) {
                    }
                }
                return "";
            }
            for (ImageRequest imageRequest2 : C1885740z3x.LIZ(imageModel)) {
                BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest2, null));
                if (resource != null && (file = ((FileBinaryResource) resource).getFile()) != null) {
                    return file.getAbsolutePath();
                }
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC1604770rkm
    public final void LJJLIIIIJ(String str, C1604790rko c1604790rko) {
        C1885740z3x.LIZJ(str, c1604790rko);
    }

    @Override // X.InterfaceC1604770rkm
    public final void LJJLIIIJL(IImageModel iImageModel, final InterfaceC915670ZpK interfaceC915670ZpK) {
        ImageModel imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
        BaseBitmapDataSubscriber baseBitmapDataSubscriber = new BaseBitmapDataSubscriber() { // from class: X.0ZpL
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                interfaceC915670ZpK.LIZ(bitmap);
            }
        };
        ImageRequest[] imageRequestArrLIZ = C1885740z3x.LIZ(imageModel);
        if (imageRequestArrLIZ != null && imageRequestArrLIZ.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (ImageRequest imageRequest : imageRequestArrLIZ) {
                if (imageRequest != null) {
                    arrayList.add(Fresco.getImagePipeline().getDataSourceSupplier(imageRequest, null, ImageRequest.RequestLevel.FULL_FETCH));
                }
            }
            if (!arrayList.isEmpty()) {
                FirstAvailableDataSourceSupplier.create(arrayList).get().subscribe(baseBitmapDataSubscriber, UiThreadImmediateExecutorService.getInstance());
            }
        }
    }
}
