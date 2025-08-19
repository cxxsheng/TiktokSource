package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695620RAf implements InterfaceC705130ReW<InterfaceC704420RdN>, InterfaceC704420RdN {
    public final C0RAP a;
    public FrameLayout b;
    public float c;

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
    }

    @Override // X.InterfaceC705130ReW
    public final void init() {
        Context context = this.a.LIZ().getCkCameraViewLikeFunction().getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-1);
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(0.0f);
        this.b = frameLayout;
        C0RAV ckCameraViewLikeFunction = this.a.LIZ().getCkCameraViewLikeFunction();
        FrameLayout frameLayout2 = this.b;
        FrameLayout frameLayout3 = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
            frameLayout2 = null;
        }
        ckCameraViewLikeFunction.addView(frameLayout2);
        FrameLayout frameLayout4 = this.b;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
        } else {
            frameLayout3 = frameLayout4;
        }
        frameLayout3.bringToFront();
    }

    @Override // X.InterfaceC704420RdN
    public final void n8() {
        Window window = this.a.getActivity().getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        WindowManager.LayoutParams attributes = window.getAttributes();
        this.c = attributes.screenBrightness;
        attributes.screenBrightness = 1.0f;
        window.setAttributes(attributes);
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
            frameLayout = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 0.5f);
        objectAnimatorOfFloat.setDuration(25L);
        objectAnimatorOfFloat.start();
    }

    public C695620RAf(C0RAP ckCameraViewContext) {
        Intrinsics.checkNotNullParameter(ckCameraViewContext, "ckCameraViewContext");
        this.a = ckCameraViewContext;
        this.c = -1.0f;
    }

    @Override // X.InterfaceC704420RdN
    public final void LIZJ(boolean z, boolean z2) {
        float f;
        FrameLayout frameLayout = null;
        if (z2) {
            FrameLayout frameLayout2 = this.b;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
                frameLayout2 = null;
            }
            if (frameLayout2.getAlpha() == 0.0f) {
                return;
            }
        }
        Window window = this.a.getActivity().getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (z2) {
            f = this.c;
        } else {
            f = -1.0f;
        }
        attributes.screenBrightness = f;
        window.setAttributes(attributes);
        if (z) {
            FrameLayout frameLayout3 = this.b;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
                frameLayout3 = null;
            }
            if (frameLayout3.getAlpha() == 0.5f) {
                FrameLayout frameLayout4 = this.b;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
                } else {
                    frameLayout = frameLayout4;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "alpha", 0.5f, 0.0f);
                objectAnimatorOfFloat.setDuration(25L);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        FrameLayout frameLayout5 = this.b;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeFlashLayout");
        } else {
            frameLayout = frameLayout5;
        }
        frameLayout.setAlpha(0.0f);
    }
}
