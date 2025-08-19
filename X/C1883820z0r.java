package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.ControllerListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883820z0r<INFO> implements ControllerListener<INFO> {
    public final ControllerListener<INFO>[] LIZ;

    public C1883820z0r(ControllerListener<INFO>... listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
        ControllerListener<INFO>[] controllerListenerArr = this.LIZ;
        if (controllerListenerArr != null) {
            for (ControllerListener<INFO> controllerListener : controllerListenerArr) {
                if (controllerListener != null) {
                    controllerListener.onRelease(str);
                }
            }
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        ControllerListener<INFO>[] controllerListenerArr = this.LIZ;
        if (controllerListenerArr != null) {
            for (ControllerListener<INFO> controllerListener : controllerListenerArr) {
                if (controllerListener != null) {
                    controllerListener.onFailure(str, th);
                }
            }
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        ControllerListener<INFO>[] controllerListenerArr = this.LIZ;
        if (controllerListenerArr != null) {
            for (ControllerListener<INFO> controllerListener : controllerListenerArr) {
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageFailed(str, th);
                }
            }
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, INFO info) {
        ControllerListener<INFO>[] controllerListenerArr = this.LIZ;
        if (controllerListenerArr != null) {
            for (ControllerListener<INFO> controllerListener : controllerListenerArr) {
                if (controllerListener != null) {
                    controllerListener.onIntermediateImageSet(str, info);
                }
            }
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        ControllerListener<INFO>[] controllerListenerArr = this.LIZ;
        if (controllerListenerArr != null) {
            for (ControllerListener<INFO> controllerListener : controllerListenerArr) {
                if (controllerListener != null) {
                    controllerListener.onSubmit(str, obj);
                }
            }
        }
    }

    @Override // com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, INFO info, Animatable animatable) {
        ControllerListener<INFO>[] controllerListenerArr = this.LIZ;
        if (controllerListenerArr != null) {
            for (ControllerListener<INFO> controllerListener : controllerListenerArr) {
                if (controllerListener != null) {
                    controllerListener.onFinalImageSet(str, info, animatable);
                }
            }
        }
    }
}
