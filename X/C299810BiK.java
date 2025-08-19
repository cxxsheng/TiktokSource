package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minilunaplayer.views.base.VisibilityControlScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299810BiK implements InterfaceC2200151Ax0 {
    public View a;
    public ObjectAnimator b;

    @Override // X.InterfaceC2200151Ax0
    public final void LIZ() {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LIZLLL(float f, long j, boolean z, C2200131Awy c2200131Awy) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJII(float f, float f2, long j) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIIZZ(boolean z) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIZ(float f) {
    }

    public C299810BiK(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tl8);
    }

    public final void LIZIZ(final boolean z) {
        Pair pair;
        ObjectAnimator objectAnimator = this.b;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        if (z) {
            pair = new Pair(Float.valueOf(0.0f), Float.valueOf(1.0f));
        } else {
            pair = new Pair(Float.valueOf(1.0f), Float.valueOf(0.0f));
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue()).setDuration(250L);
        duration.setInterpolator(new InterpolatorC299830BiM(0));
        TimonTransmit.android_animation_Animator_addListener(duration, new AbstractC299820BiL() { // from class: X.0BiJ
            public DelegateAnimatorListener _d_p;

            @Override // X.AbstractC299820BiL
            public final void LIZLLL(Animator animation) {
                InterfaceC299790BiI interfaceC299790BiI;
                Intrinsics.checkNotNullParameter(animation, "animation");
                KeyEvent.Callback callback = this.b.a;
                if ((callback instanceof InterfaceC299790BiI) && (interfaceC299790BiI = (InterfaceC299790BiI) callback) != null) {
                    interfaceC299790BiI.LIZ(VisibilityControlScene.SeekBar, 0);
                }
            }

            @Override // X.AbstractC299820BiL
            public final void LIZ(Animator animation) {
                InterfaceC299790BiI interfaceC299790BiI;
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.b.a;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
                C299810BiK c299810BiK = this.b;
                boolean z2 = z;
                KeyEvent.Callback callback = c299810BiK.a;
                if ((callback instanceof InterfaceC299790BiI) && (interfaceC299790BiI = (InterfaceC299790BiI) callback) != null) {
                    VisibilityControlScene visibilityControlScene = VisibilityControlScene.SeekBar;
                    if (z2) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    interfaceC299790BiI.LIZ(visibilityControlScene, i);
                }
                this.b.b = null;
            }

            @Override // X.AbstractC299820BiL
            public final void LIZIZ(Animator animation) {
                InterfaceC299790BiI interfaceC299790BiI;
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.b.a;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
                C299810BiK c299810BiK = this.b;
                boolean z2 = z;
                KeyEvent.Callback callback = c299810BiK.a;
                if ((callback instanceof InterfaceC299790BiI) && (interfaceC299790BiI = (InterfaceC299790BiI) callback) != null) {
                    VisibilityControlScene visibilityControlScene = VisibilityControlScene.SeekBar;
                    if (z2) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    interfaceC299790BiI.LIZ(visibilityControlScene, i);
                }
                this.b.b = null;
            }
        });
        duration.start();
        this.b = duration;
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJ(float f, float f2, long j) {
        LIZIZ(false);
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJI(float f, float f2, long j, boolean z, C2200131Awy c2200131Awy) {
        LIZIZ(true);
    }
}
