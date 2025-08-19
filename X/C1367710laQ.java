package X;

import Y.AObjectS74S0200000_17;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.filter.core.EditFilterScene;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0laQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367710laQ {
    public static final /* synthetic */ int LJIIL = 0;
    public final InterfaceC726790SWc LIZ;
    public final InterfaceC720500S7x LIZIZ;
    public final InterfaceC1368210lbE LIZJ;
    public final LiveData<C0S24> LIZLLL;
    public final C1367740laT LJ;
    public InterfaceC1367700laP LJFF;
    public FilterBean LJI;
    public FilterBean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public final C1367690laO LJIIJ;
    public final AUListenerS213S0100000_29 LJIIJJI;

    public final void LIZ(float f) {
        boolean z;
        int i;
        FilterBean filterBeanLIZLLL;
        char c = 1;
        char c2 = 0;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (f < 0.0f) {
                c = 65535;
            }
            c2 = c;
        }
        C0R7Z c0r7zLJIIL = this.LIZJ.LJIIL();
        int iLJII = C0SYF.LJII(this.LJI, c0r7zLJIIL);
        if (c2 != 65535) {
            if (c2 != 0) {
                i = iLJII + 1;
            } else {
                i = iLJII;
            }
        } else {
            i = iLJII;
            iLJII--;
        }
        FilterBean filterBeanLIZLLL2 = null;
        if (iLJII < 0) {
            filterBeanLIZLLL = null;
        } else {
            filterBeanLIZLLL = C0SYF.LIZLLL(c0r7zLJIIL, iLJII);
        }
        if (i < C0SYF.LJI(c0r7zLJIIL).size()) {
            filterBeanLIZLLL2 = C0SYF.LIZLLL(c0r7zLJIIL, i);
        }
        InterfaceC1367700laP interfaceC1367700laP = this.LJFF;
        if (interfaceC1367700laP != null) {
            interfaceC1367700laP.LIZ(filterBeanLIZLLL, filterBeanLIZLLL2, f);
        }
    }

    public final boolean LIZIZ(float f, float f2) {
        boolean z;
        ValueAnimator valueAnimatorOfFloat;
        float fAbs;
        float fAbs2;
        if (!this.LJIIIIZZ) {
            return false;
        }
        int width = this.LIZ.getRootView().getWidth();
        C0R7Z filterSource = this.LIZJ.LJIIL();
        if (Math.signum(f2) == Math.signum(f)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.LJII = this.LJI;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, 0.0f);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            fAbs = (long) (width * Math.abs(f2));
            fAbs2 = Math.abs(f);
        } else {
            if (f >= 1.0E-5f) {
                Intrinsics.checkNotNullParameter(filterSource, "filterSource");
                this.LJII = C0SYF.LIZLLL(filterSource, Math.max(0, C0SYF.LJII(this.LJI, filterSource) - 1));
                valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, -1.0f);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            } else {
                Intrinsics.checkNotNullParameter(filterSource, "filterSource");
                this.LJII = C0SYF.LIZLLL(filterSource, Math.min(C0SYF.LJI(filterSource).size() - 1, C0SYF.LJII(this.LJI, filterSource) + 1));
                valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, 1.0f);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            }
            fAbs = (long) (width * (1 - Math.abs(f2)));
            fAbs2 = Math.abs(f);
        }
        long jMin = Math.min((long) (fAbs / ((fAbs2 / 1000) / 2)), 400L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(jMin);
        valueAnimatorOfFloat.addUpdateListener(this.LJIIJJI);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, this.LJIIJ);
        valueAnimatorOfFloat.start();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0laO] */
    public C1367710laQ(EditFilterScene owner, InterfaceC726790SWc gestureService, InterfaceC720500S7x filterIndicatorApi, InterfaceC1368210lbE filterRepository, LiveData currentSelectedFilter, Function1 getInitialFilterCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(filterIndicatorApi, "filterIndicatorApi");
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        Intrinsics.checkNotNullParameter(currentSelectedFilter, "currentSelectedFilter");
        Intrinsics.checkNotNullParameter(getInitialFilterCallback, "getInitialFilterCallback");
        this.LIZ = gestureService;
        this.LIZIZ = filterIndicatorApi;
        this.LIZJ = filterRepository;
        this.LIZLLL = currentSelectedFilter;
        C1367740laT c1367740laT = new C1367740laT(this, gestureService.getRootView());
        this.LJ = c1367740laT;
        this.LJIIIZ = -1;
        gestureService.LJ(new C2312821FYf(0, c1367740laT));
        currentSelectedFilter.observe(owner, new AObjectS74S0200000_17(this, getInitialFilterCallback, 11));
        this.LJIIJ = new AnimatorListenerAdapter() { // from class: X.0laO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJ.d = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1367710laQ c1367710laQ = this.a;
                FilterBean filterBean = c1367710laQ.LJII;
                if (filterBean != null) {
                    c1367710laQ.LJI = filterBean;
                    c1367710laQ.LJ.c = 0.0f;
                    InterfaceC1367700laP interfaceC1367700laP = c1367710laQ.LJFF;
                    if (interfaceC1367700laP != null) {
                        Intrinsics.checkNotNull(interfaceC1367700laP);
                        interfaceC1367700laP.LIZIZ(this.a.LJI);
                    }
                    C1367710laQ c1367710laQ2 = this.a;
                    c1367710laQ2.LIZIZ.IJ0(c1367710laQ2.LJI, false, true, true);
                }
                this.a.LJ.d = false;
            }
        };
        this.LJIIJJI = new AUListenerS213S0100000_29(this, 122);
    }
}
