package X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.xr.business.preview.AvCallPreviewConfig;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821830xOs extends AbstractC1821840xOt {
    public final InterfaceC1822100xPJ LJIIIZ;
    public AvCallPreviewConfig.AvPreviewRegion LJIIJ;

    @Override // X.AbstractC1821840xOt
    public final float LJIIJJI() {
        return 1.0f;
    }

    public final void LJIILL() {
        if (this.LIZ.getParent() == null) {
            return;
        }
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        AvCallPreviewConfig.AvPreviewRegion avPreviewRegion = this.LJIIJ;
        boolean z = true;
        if (avPreviewRegion == AvCallPreviewConfig.AvPreviewRegion.REGION_INIT) {
            float translationX = this.LIZ.getTranslationX() + (this.LIZ.getWidth() / 2.0f);
            float width = view.getWidth();
            float f = 1;
            AvCallPreviewConfig avCallPreviewConfig = AvCallPreviewConfig.LIZ;
            avCallPreviewConfig.getClass();
            float f2 = AvCallPreviewConfig.LJ;
            if (translationX > (width * (f + f2)) / 2.0f) {
                LJIIIIZZ();
            } else {
                float translationX2 = this.LIZ.getTranslationX() + (this.LIZ.getWidth() / 2.0f);
                float width2 = view.getWidth();
                avCallPreviewConfig.getClass();
                if (translationX2 < (width2 * (f - f2)) / 2.0f) {
                    LJII();
                }
            }
            z = false;
        } else {
            int i = C1821820xOr.LIZ[avPreviewRegion.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                    }
                } else {
                    LJIIIIZZ();
                }
            } else {
                LJII();
            }
            z = false;
        }
        this.LJIIIZ.LJII(this.LIZ, z);
    }

    @Override // X.AbstractC1821840xOt
    public final void LJIIIZ(Float f) {
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
        if (this.LJIIIZ.isAnimating()) {
            Intrinsics.checkNotNull(viewPropertyAnimatorAnimate.setListener(new Animator.AnimatorListener() { // from class: X.0xPK
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    viewPropertyAnimatorAnimate.setListener(null);
                    this.LJIILL();
                }
            }));
        } else {
            LJIILL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1821830xOs(View host, InterfaceC1822100xPJ regionDetectCallback) {
        super(host, XrSceneEnum.CALLING, true, true);
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(regionDetectCallback, "regionDetectCallback");
        this.LJIIIZ = regionDetectCallback;
        this.LJIIJ = AvCallPreviewConfig.AvPreviewRegion.REGION_INIT;
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJI(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = this.LIZ.getTranslationX();
        this.LJII = this.LIZ.getTranslationY();
        this.LJIIIZ.LJIILIIL(this.LIZ);
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZIZ(int i, int i2) {
        AvCallPreviewConfig.AvPreviewRegion avPreviewRegion;
        if (!this.LIZJ || this.LJIIIZ.isAnimating()) {
            return;
        }
        float f = (i - this.LJ) + this.LJI;
        float f2 = (i2 - this.LJFF) + this.LJII;
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        float width = (this.LIZ.getWidth() / 2.0f) + f;
        float height = (this.LIZ.getHeight() / 2.0f) + f2;
        float width2 = ((View) parent).getWidth();
        float f3 = 1;
        AvCallPreviewConfig.LIZ.getClass();
        float f4 = AvCallPreviewConfig.LJ;
        if (width < (width2 * (f3 - f4)) / 2.0f) {
            avPreviewRegion = AvCallPreviewConfig.AvPreviewRegion.REGION_ONE;
        } else if (width > (r6.getWidth() * (f3 + f4)) / 2.0f) {
            avPreviewRegion = AvCallPreviewConfig.AvPreviewRegion.REGION_FOUR;
        } else if (0.0f <= height && height <= r6.getHeight() / 2.0f) {
            avPreviewRegion = AvCallPreviewConfig.AvPreviewRegion.REGION_TWO;
        } else {
            avPreviewRegion = AvCallPreviewConfig.AvPreviewRegion.REGION_THREE;
        }
        if (!this.LJIIIZ.LIZLLL()) {
            super.LIZIZ(i, i2);
        } else {
            this.LIZ.setTranslationX(f);
            this.LIZ.setTranslationY(f2);
        }
        this.LJIIJ = avPreviewRegion;
        this.LJIIIZ.LJIIJJI(this.LIZ, avPreviewRegion, width, height);
    }
}
