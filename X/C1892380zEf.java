package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.ArrayList;

/* renamed from: X.0zEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892380zEf extends BaseControllerListener<ImageInfo> implements ImageOriginListener {
    public SmartImageView LIZ;
    public ImageDisplayListener LIZIZ;
    public Uri LIZJ;
    public CloseableAnimatedImage LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public C1892360zEd LJI;
    public int LJII = -1;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
        super.onRelease(str);
        ImageDisplayListener imageDisplayListener = this.LIZIZ;
        if (imageDisplayListener != null) {
            imageDisplayListener.onRelease(this.LIZJ);
        }
        this.LJ = false;
        this.LJFF = false;
    }

    public final void LIZIZ(C1892360zEd c1892360zEd) {
        this.LJI = c1892360zEd;
        this.LIZ = (SmartImageView) c1892360zEd.LJJIIZI;
        this.LIZIZ = c1892360zEd.LJJIJIIJI;
        BaseImageUrlModel baseImageUrlModel = c1892360zEd.LJJIZ;
        if (baseImageUrlModel != null && !baseImageUrlModel.LIZ()) {
            this.LIZJ = Uri.parse((String) ((ArrayList) c1892360zEd.LJJIZ.LIZ).get(0));
        } else {
            this.LIZJ = c1892360zEd.LIZ;
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        ImageDisplayListener imageDisplayListener = this.LIZIZ;
        if (imageDisplayListener != null) {
            imageDisplayListener.onFailed(this.LIZJ, this.LIZ, th);
        }
        this.LJ = false;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        ImageDisplayListener imageDisplayListener = this.LIZIZ;
        if (imageDisplayListener != null) {
            imageDisplayListener.onStart(this.LIZJ, this.LIZ);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        super.onIntermediateImageFailed(str, th);
        ImageDisplayListener imageDisplayListener = this.LIZIZ;
        if (imageDisplayListener != null) {
            imageDisplayListener.onIntermediateImageFailed(this.LIZJ, th);
        }
        this.LJ = false;
        this.LJFF = false;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, Object obj) {
        ImageInfo imageInfo = (ImageInfo) obj;
        super.onIntermediateImageSet(str, imageInfo);
        ImageDisplayListener imageDisplayListener = this.LIZIZ;
        if (imageDisplayListener != null) {
            if (imageInfo != null) {
                this.LIZIZ.onIntermediateImageSet(this.LIZJ, new com.bytedance.lighten.core.ImageInfo(imageInfo.getWidth(), imageInfo.getHeight(), this.LJII));
            } else {
                imageDisplayListener.onIntermediateImageSet(this.LIZJ, null);
            }
        }
        this.LJ = false;
        this.LJFF = false;
    }

    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
    public final void onImageLoaded(String str, int i, boolean z) {
        this.LJII = i;
        SmartImageView smartImageView = this.LIZ;
        if (smartImageView != null) {
            smartImageView.onImageLoaded(z);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        ImageInfo imageInfo = (ImageInfo) obj;
        boolean z = imageInfo instanceof CloseableAnimatedImage;
        if (z) {
            this.LIZLLL = (CloseableAnimatedImage) imageInfo;
        }
        boolean z2 = true;
        this.LJFF = true;
        if (animatable == null) {
            z2 = false;
        }
        this.LJ = z2;
        ImageDisplayListener imageDisplayListener = this.LIZIZ;
        if (imageDisplayListener != null) {
            if (imageInfo != null) {
                com.bytedance.lighten.core.ImageInfo imageInfo2 = new com.bytedance.lighten.core.ImageInfo(imageInfo.getWidth(), imageInfo.getHeight(), this.LJII);
                imageInfo2.LIZLLL = imageInfo;
                this.LIZIZ.onComplete(this.LIZJ, this.LIZ, imageInfo2, animatable);
            } else {
                imageDisplayListener.onComplete(this.LIZJ, this.LIZ, null, animatable);
            }
        }
        if (this.LIZLLL != null && this.LJI.LJJIJL && !TextUtils.isEmpty(this.LIZ.getAnimPreviewFrameCacheKey())) {
            C1887150z6E c1887150z6E = C679100Qdd.LIZ;
            if (c1887150z6E.LIZJ(this.LIZ.getAnimPreviewFrameCacheKey()) == null && z) {
                c1887150z6E.LIZ(this.LIZ.getAnimPreviewFrameCacheKey(), this.LIZLLL);
            }
        }
        if (this.LJ && this.LJI.LIZLLL) {
            this.LIZ.startAnimation();
        }
    }
}
