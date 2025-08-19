package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;

/* renamed from: X.1HDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358521HDz extends C1HE0 {
    public C2358521HDz(C1HE2 c1he2) {
        super(c1he2);
    }

    public final void LIZLLL(final Drawable drawable, int i, final C2358511HDy c2358511HDy, C1041780d6j c1041780d6j) {
        C1025700cgn transConfig = this.LIZ.getTransConfig();
        C1HEG c1hegLIZ = transConfig.LIZ();
        String str = transConfig.LJII.get(i);
        final C1HE5 c1he5 = new C1HE5(i, c1041780d6j, this, transConfig, c2358511HDy);
        final C1777110wEk c1777110wEk = (C1777110wEk) c1hegLIZ;
        c1777110wEk.getClass();
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestBuild, null);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(c2358511HDy.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.1HDa
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
                Drawable drawable2 = drawable;
                if (drawable2 != null) {
                    c2358511HDy.setImageDrawable(drawable2);
                    c2358511HDy.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
                C1HEI c1hei = c1he5;
                if (c1hei != null) {
                    ((C1HE5) c1hei).LIZ(0);
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str2, Object obj) {
                C1HEI c1hei = c1he5;
                if (c1hei != null) {
                    C1HE5 c1he52 = (C1HE5) c1hei;
                    C1041780d6j c1041780d6j2 = c1he52.LIZ;
                    View view = c1041780d6j2.LIZ.get(c1he52.LIZIZ);
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) throws Throwable {
                CloseableReference closeableReference;
                Bitmap underlyingBitmap;
                try {
                    closeableReference = (CloseableReference) dataSourceFetchDecodedImage.getResult();
                    if (closeableReference != null) {
                        try {
                            CloseableImage closeableImage = (CloseableImage) closeableReference.get();
                            if ((closeableImage instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableStaticBitmap) closeableImage).getUnderlyingBitmap()) != null) {
                                ImageView imageView = c2358511HDy;
                                c1777110wEk.getClass();
                                imageView.setImageBitmap(C1777110wEk.LIZIZ(underlyingBitmap));
                                c2358511HDy.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            }
                        } catch (Throwable th) {
                            th = th;
                            dataSourceFetchDecodedImage.close();
                            CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
                            throw th;
                        }
                    }
                    dataSourceFetchDecodedImage.close();
                    CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
                    C1HEI c1hei = c1he5;
                    if (c1hei != null) {
                        ((C1HE5) c1hei).LIZ(1);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeableReference = null;
                }
            }
        });
        c2358511HDy.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
