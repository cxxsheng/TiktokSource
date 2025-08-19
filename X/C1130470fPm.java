package X;

import android.animation.Animator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0fPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1130470fPm extends ConstraintLayout implements InterfaceC1130590fPy {
    public final List<InterfaceC1130530fPs> a;
    public float b;
    public float c;
    public float d;
    public float e;
    public long f;
    public MutableLiveData<Integer> g;
    public final Lazy h;
    public C1130460fPl i;
    public boolean j;

    public float I1(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        return 0.0f;
    }

    public float L1(Pair<Float, Float> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        return 0.0f;
    }

    @Override // X.InterfaceC1130590fPy
    public boolean LJII() {
        return true;
    }

    public float P1(float f) {
        return f;
    }

    public C1130460fPl getFloatViewConfig() {
        return this.i;
    }

    public final MutableLiveData<Integer> getMState() {
        return this.g;
    }

    private final int getMTouchSlop() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final Integer getFloatState() {
        return this.g.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.setValue(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        clearAnimation();
        this.g.setValue(0);
        super.onDetachedFromWindow();
    }

    public final boolean Q1() {
        int screenWidth;
        View rootView = getRootView();
        if (rootView == null || (screenWidth = rootView.getWidth()) == 0) {
            screenWidth = ScreenUtils.getScreenWidth(getContext());
        }
        if (getX() + (RangesKt___RangesKt.coerceAtLeast(getWidth(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2) > screenWidth / 2) {
            return false;
        }
        return true;
    }

    public final void setCanDrag(boolean z) {
        getFloatViewConfig().LJJIII = z;
    }

    public void setFloatViewConfig(C1130460fPl value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.i = value;
    }

    public final void setMState(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.g = mutableLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1130470fPm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.g = new MutableLiveData<>(0);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 442));
        this.i = new C1130460fPl(false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, -1);
    }

    public final ViewPropertyAnimator D1(Pair<Float, Float> finalPos) {
        Intrinsics.checkNotNullParameter(finalPos, "finalPos");
        ViewPropertyAnimator listener = animate().x(finalPos.getFirst().floatValue()).y(finalPos.getSecond().floatValue()).setDuration(getFloatViewConfig().LJJII).setInterpolator(new DecelerateInterpolator()).setListener(new Animator.AnimatorListener() { // from class: X.0fPp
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
                C1137170faa.LIZ(3, "FloatViewLayout", "AdsorptionAnimation onAnimationStart");
                this.a.getMState().setValue(2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1137170faa.LIZ(3, "FloatViewLayout", "AdsorptionAnimation onAnimationEnd");
                this.a.getMState().setValue(0);
                C1130470fPm c1130470fPm = this.a;
                Iterator it = ((ArrayList) c1130470fPm.a).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1130530fPs) it.next()).LLLIIIL(c1130470fPm);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
        return listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r2 = r7.getActionMasked()
            r1 = 0
            r0 = 1
            if (r2 == r0) goto L33
            r0 = 2
            if (r2 == r0) goto L2f
            r0 = 3
            if (r2 == r0) goto L33
        L13:
            super.onTouchEvent(r7)
            X.0fPl r0 = r6.getFloatViewConfig()
            boolean r0 = r0.LJJIII
            if (r0 != 0) goto L48
            boolean r0 = r6.LJII()
            if (r0 == 0) goto L48
        L24:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L69
            boolean r5 = r0.booleanValue()
            goto L4a
        L2f:
            r6.E1(r7)
            goto L13
        L33:
            r6.j = r1
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.g
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L45
            int r0 = r0.intValue()
            if (r0 == 0) goto L13
        L45:
            r6.H1(r7)
        L48:
            r1 = 1
            goto L24
        L4a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L5c
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L68
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L5c
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L68
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L5c
            return r5
        L5c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.luckybird.pen1.co.v.mat.el.FloatViewLayout"
            java.lang.String r0 = "com_ss_android_ugc_luckybird_pendant_core_view_material_element_FloatViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L68:
            return r5
        L69:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130470fPm.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E1(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130470fPm.E1(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H1(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130470fPm.H1(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1130470fPm.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }
}
