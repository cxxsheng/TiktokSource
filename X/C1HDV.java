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

/* renamed from: X.1HDV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDV extends C1HDU {
    public C1HDV(C1HDQ c1hdq) {
        super(c1hdq);
    }

    public final void LIZLLL(final Drawable drawable, int i, final C2358461HDt c2358461HDt, C2358381HDl c2358381HDl) {
        C1HDW transConfig = this.LIZ.getTransConfig();
        if (transConfig != null && transConfig.LIZ() != null && transConfig.LJII != null) {
            InterfaceC2358401HDn interfaceC2358401HDnLIZ = transConfig.LIZ();
            String str = transConfig.LJII.get(i);
            final C1HDY c1hdy = new C1HDY(i, c2358381HDl, this, transConfig, c2358461HDt);
            final C1776930wES c1776930wES = (C1776930wES) interfaceC2358401HDnLIZ;
            c1776930wES.getClass();
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestBuild, null);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(c2358461HDt.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.1HDZ
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str2, Throwable th) {
                    Drawable drawable2 = drawable;
                    if (drawable2 != null) {
                        c2358461HDt.setImageDrawable(drawable2);
                        c2358461HDt.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                    InterfaceC2358421HDp interfaceC2358421HDp = c1hdy;
                    if (interfaceC2358421HDp != null) {
                        ((C1HDY) interfaceC2358421HDp).LIZ(0);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str2, Object obj) {
                    InterfaceC2358421HDp interfaceC2358421HDp = c1hdy;
                    if (interfaceC2358421HDp != null) {
                        C1HDY c1hdy2 = (C1HDY) interfaceC2358421HDp;
                        C2358381HDl c2358381HDl2 = c1hdy2.LIZ;
                        View view = c2358381HDl2.LIZ.get(c1hdy2.LIZIZ);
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
                                    ImageView imageView = c2358461HDt;
                                    c1776930wES.getClass();
                                    imageView.setImageBitmap(C1776930wES.LJ(underlyingBitmap));
                                    c2358461HDt.setScaleType(ImageView.ScaleType.FIT_CENTER);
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
                        InterfaceC2358421HDp interfaceC2358421HDp = c1hdy;
                        if (interfaceC2358421HDp != null) {
                            ((C1HDY) interfaceC2358421HDp).LIZ(1);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeableReference = null;
                    }
                }
            });
            c2358461HDt.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }
}
