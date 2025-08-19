package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0z0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883810z0q implements ControllerListener<ImageInfo> {
    public final /* synthetic */ ControllerListener LIZ;

    public C1883810z0q(ControllerListener controllerListener) {
        this.LIZ = controllerListener;
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
        ControllerListener controllerListener = this.LIZ;
        if (controllerListener != null) {
            controllerListener.onRelease(str);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        ControllerListener controllerListener = this.LIZ;
        if (controllerListener != null) {
            controllerListener.onFailure(str, th);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        ControllerListener controllerListener = this.LIZ;
        if (controllerListener != null) {
            controllerListener.onIntermediateImageFailed(str, th);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        ControllerListener controllerListener = this.LIZ;
        if (controllerListener != null) {
            controllerListener.onIntermediateImageSet(str, imageInfo);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        ControllerListener controllerListener = this.LIZ;
        if (controllerListener != null) {
            controllerListener.onSubmit(str, obj);
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        ControllerListener controllerListener = this.LIZ;
        if (controllerListener != null) {
            controllerListener.onFinalImageSet(str, imageInfo, animatable);
        }
    }
}
