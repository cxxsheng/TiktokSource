package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.File;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0hgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217850hgi {
    @JvmStatic
    public static final void LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Fresco.getImagePipeline().evictFromCache(uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(final X.C1199240hCh r12) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1217850hgi.LIZLLL(X.0hCh):void");
    }

    public static void LIZIZ(PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder, final C1199240hCh c1199240hCh) {
        c1199240hCh.getClass();
        if (TextUtils.isEmpty("")) {
            if (pipelineDraweeControllerBuilder != null) {
                pipelineDraweeControllerBuilder.setControllerListener(c1199240hCh.LJ);
            }
        } else if (pipelineDraweeControllerBuilder != null) {
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0hgj
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onRelease(str);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onControllerStart(ImageRequest imageRequest, long j) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onControllerStart(imageRequest, j);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFailure(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageFailed(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String str, Object obj) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageSet(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onSubmit(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFinalImageSet(str, obj, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageSet(str, imageInfo, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1199240hCh.LJ;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFinalImageSet(str, imageInfo, animatable);
                    }
                }
            });
        }
    }

    public static ImageRequestBuilder LIZJ(String str, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, boolean z) {
        boolean z2;
        Uri uriFromFile;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = null;
        if (z2) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            uriFromFile = Uri.fromFile(new File(str));
        } else {
            uriFromFile = Uri.parse(str);
        }
        if (uriFromFile != null) {
            imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
            if (priority != null) {
                imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
            }
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            imageDecodeOptionsBuilder.setForceStaticImage(z);
            if (config != null) {
                imageDecodeOptionsBuilder.setBitmapConfig(config);
            }
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
        }
        return imageRequestBuilderNewBuilderWithSource;
    }
}
