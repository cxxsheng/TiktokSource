package X;

import Y.ASListenerS8S0200000_24;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037870d0Q extends UIModule<C1037750d0E, C1037850d0O> {
    public static final /* synthetic */ int j = 0;
    public final C1047690dGG e;
    public ViewStub f;
    public ConstraintLayout g;
    public ViewGroup h;
    public ASListenerS8S0200000_24 i;

    public final void LJJIIJ() {
        InterfaceC1048310dHG interfaceC1048310dHG;
        RecyclerView recyclerViewLJIJI;
        Fragment fragment = this.e.e;
        if (fragment == null) {
            return;
        }
        C1043750d9u c1043750d9uLIZ = C1037980d0b.LIZ(fragment);
        c1043750d9uLIZ.f2842O = 0;
        c1043750d9uLIZ.P = false;
        ASListenerS8S0200000_24 aSListenerS8S0200000_24 = this.i;
        if (aSListenerS8S0200000_24 != null && (interfaceC1048310dHG = (InterfaceC1048310dHG) C1056400dUJ.LIZ(InterfaceC1048310dHG.class, fragment)) != null && (recyclerViewLJIJI = interfaceC1048310dHG.LJIJI()) != null) {
            recyclerViewLJIJI.removeOnScrollListener(aSListenerS8S0200000_24);
        }
        this.i = null;
    }

    public final void hide() {
        final ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2 = this.g;
        if ((constraintLayout2 == null || constraintLayout2.getVisibility() != 8) && (constraintLayout = this.g) != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "translationY", 200.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03cY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    constraintLayout.setVisibility(8);
                    constraintLayout.setTranslationY(0.0f);
                }
            });
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        C1037750d0E s = (C1037750d0E) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        C1063160dfD<Boolean> c1063160dfD = s.LIZ;
        if (c1063160dfD != null && Intrinsics.areEqual(c1063160dfD.LIZ, Boolean.TRUE)) {
            ConstraintLayout constraintLayout = this.g;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            LJJIIJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(android.view.View r6) {
        /*
            r5 = this;
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.LJJII(r6)
            r0 = 2131385589(0x7f0a5cf5, float:1.8391612E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            r5.f = r2
            X.0dGG r0 = r5.e
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r1 = r0.g
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_LIGHT
            if (r1 != r0) goto L96
            if (r2 == 0) goto L23
            r0 = 2131559538(0x7f0d0472, float:1.8744423E38)
            r2.setLayoutResource(r0)
        L23:
            X.0dGG r0 = r5.e
            androidx.fragment.app.Fragment r1 = r0.e
            if (r1 == 0) goto L3f
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()
            if (r0 == 0) goto L85
            java.lang.Class<X.0d6l> r0 = X.InterfaceC1041800d6l.class
            X.0WaA r0 = X.C1056400dUJ.LIZ(r0, r1)
            X.0d6l r0 = (X.InterfaceC1041800d6l) r0
            if (r0 == 0) goto L94
            android.view.ViewGroup r0 = r0.S8()
        L3d:
            r5.h = r0
        L3f:
            X.0dGG r0 = r5.e
            androidx.fragment.app.Fragment r4 = r0.e
            if (r4 == 0) goto L74
            X.0d9u r3 = X.C1037980d0b.LIZ(r4)
            java.lang.Class<X.0dAV> r1 = X.C1044120dAV.class
            X.0dAV r0 = new X.0dAV
            r0.<init>()
            X.C1056400dUJ.LJ(r1, r0, r4)
            java.lang.Class<X.0dAU> r1 = X.C1044110dAU.class
            X.0dAU r0 = new X.0dAU
            r0.<init>()
            X.C1056400dUJ.LJ(r1, r0, r4)
            java.lang.Class<X.0dAV> r2 = X.C1044120dAV.class
            Y.AObjectS128S0300000_24 r1 = new Y.AObjectS128S0300000_24
            r0 = 2
            r1.<init>(r4, r5, r3, r0)
            X.C1056400dUJ.LIZJ(r2, r4, r1)
            java.lang.Class<X.0dAU> r2 = X.C1044110dAU.class
            Y.AObjectS162S0100000_24 r1 = new Y.AObjectS162S0100000_24
            r0 = 139(0x8b, float:1.95E-43)
            r1.<init>(r5, r0)
            X.C1056400dUJ.LIZJ(r2, r4, r1)
        L74:
            boolean r0 = X.C1037450czk.LIZ
            if (r0 != 0) goto L84
            VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r1 = r5.a
            X.0d0P r0 = new X.0d0P
            r0.<init>()
            r1.getClass()
            r1.e = r0
        L84:
            return
        L85:
            java.lang.Class<X.0d1m> r0 = X.InterfaceC1038710d1m.class
            X.0WaA r0 = X.C1056400dUJ.LIZ(r0, r1)
            X.0d1m r0 = (X.InterfaceC1038710d1m) r0
            if (r0 == 0) goto L94
            android.view.ViewGroup r0 = r0.S8()
            goto L3d
        L94:
            r0 = 0
            goto L3d
        L96:
            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_DARK
            if (r1 != r0) goto L23
            if (r2 == 0) goto L23
            r0 = 2131559539(0x7f0d0473, float:1.8744425E38)
            r2.setLayoutResource(r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1037870d0Q.LJJII(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037870d0Q(C1047690dGG cmtContext, C1037850d0O viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
    }
}
