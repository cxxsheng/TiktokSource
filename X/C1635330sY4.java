package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.bytedance.android.livesdk.gift.platform.business.normal.anim.compat.ObjectAnimatorCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0sY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635330sY4 implements InterfaceC1637730sbw {
    @Override // X.InterfaceC1637730sbw
    public final Animator LIZJ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
        ObjectAnimatorCompat objectAnimatorCompatLIZ = C1635340sY5.LIZ(view, "alpha", 1.0f, 0.0f);
        objectAnimatorCompatLIZ.f = 250L;
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompatLIZ, new AnimatorListenerAdapter() { // from class: X.0sY3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZIZ();
                }
            }
        });
        return objectAnimatorCompatLIZ;
    }

    @Override // X.InterfaceC1637730sbw
    public final Animator LIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
        List methods = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"scaleX", "scaleY"});
        Intrinsics.checkNotNullParameter(methods, "methods");
        ObjectAnimatorCompat objectAnimatorCompat = new ObjectAnimatorCompat();
        objectAnimatorCompat.setTarget(view);
        ((ArrayList) objectAnimatorCompat.b).addAll(methods);
        objectAnimatorCompat.d = 1.35f;
        objectAnimatorCompat.e = 1.0f;
        objectAnimatorCompat.f = 200L;
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompat, new AnimatorListenerAdapter() { // from class: X.0sXm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZLLL();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LJ();
                }
            }
        });
        return objectAnimatorCompat;
    }

    @Override // X.InterfaceC1637730sbw
    public final Animator LIZIZ(View view, final InterfaceC1635130sXk interfaceC1635130sXk) {
        float x;
        if (view != null) {
            x = view.getX();
        } else {
            x = 0.0f;
        }
        ObjectAnimatorCompat objectAnimatorCompatLIZ = C1635340sY5.LIZ(view, "translationX", x, 0.0f);
        objectAnimatorCompatLIZ.f = 250L;
        objectAnimatorCompatLIZ.g = new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorCompatLIZ, new AnimatorListenerAdapter() { // from class: X.0sXf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1635130sXk interfaceC1635130sXk2 = interfaceC1635130sXk;
                if (interfaceC1635130sXk2 != null) {
                    interfaceC1635130sXk2.LIZJ();
                }
            }
        });
        return objectAnimatorCompatLIZ;
    }

    @Override // X.InterfaceC1637730sbw
    public final void LIZLLL(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        view.setX(i);
        view.setY(i2);
    }
}
