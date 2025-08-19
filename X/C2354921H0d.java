package X;

import Y.AUListenerS233S0100000_51;
import android.animation.FloatEvaluator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1H0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2354921H0d {
    public static final FloatEvaluator LJJIIZ = new FloatEvaluator();
    public final SwipeDismissFrameLayout LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public float LJ;
    public float LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public VelocityTracker LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public Pair<Boolean, Boolean> LJIILLIIL;
    public final DecelerateInterpolator LJIIZILJ;
    public boolean LJIJ;
    public float LJIJI;
    public boolean LJIJJ;
    public FragmentActivity LJIJJLI;
    public C841900Wtd LJIL;
    public String LJJ;
    public boolean LJJI;
    public AbstractC21647719h2 LJJIFFI;
    public long LJJII;
    public float LJJIII;
    public float LJJIIJ;
    public boolean LJJIIJZLJL;

    public boolean LIZ() {
        String currentPagerName;
        if (this.LIZ.getEnableDragDown()) {
            AbstractC21647719h2 abstractC21647719h2 = this.LJJIFFI;
            if (abstractC21647719h2 != null) {
                currentPagerName = abstractC21647719h2.getCurrentPagerName();
            } else {
                currentPagerName = null;
            }
            if (Intrinsics.areEqual(currentPagerName, "page_feed")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL() {
        this.LJIJ = false;
        this.LIZ.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(this.LJIIZILJ).setUpdateListener(new AUListenerS233S0100000_51(this, 9)).withEndAction(new Runnable() { // from class: X.1H0e
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC2354961H0h> dragCallbacks = this.a.LIZ.getDragCallbacks();
                C2354921H0d c2354921H0d = this.a;
                Iterator<T> it = dragCallbacks.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2354961H0h) it.next()).LIZIZ(c2354921H0d.LIZ);
                }
                C2354921H0d c2354921H0d2 = this.a;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = c2354921H0d2.LIZ.animate();
                if (viewPropertyAnimatorAnimate != null) {
                    viewPropertyAnimatorAnimate.cancel();
                }
                c2354921H0d2.LIZ.setTranslationX(0.0f);
                c2354921H0d2.LJIJ = false;
            }
        }).start();
    }

    public final void LJI() {
        VelocityTracker velocityTracker = this.LJIIIZ;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.LJIIIZ = null;
        this.LJIIL = 0.0f;
        this.LJIILIIL = 0.0f;
        this.LJ = 0.0f;
        this.LJFF = 0.0f;
        this.LJI = false;
        Boolean bool = Boolean.FALSE;
        this.LJIILLIIL = new Pair<>(bool, bool);
        this.LJIIIIZZ = false;
        this.LJII = true;
        this.LJJI = false;
    }

    public final void LJFF(boolean z) {
        if (this.LIZ.getParent() != null) {
            this.LIZ.getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getPointerCount()
            r2 = 1
            if (r0 == r2) goto L8
            return
        L8:
            boolean r0 = r6.LJI
            if (r0 != 0) goto L59
            float r5 = r7.getRawX()
            float r0 = r6.LJ
            float r5 = r5 - r0
            float r4 = r7.getRawY()
            float r0 = r6.LJFF
            float r4 = r4 - r0
            float r1 = r5 * r5
            float r0 = r4 * r4
            float r1 = r1 + r0
            int r0 = r6.LIZIZ
            int r0 = r0 * r0
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4e
            int r0 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            r3 = 0
            if (r0 <= 0) goto L5a
            boolean r0 = r6.LJII
            if (r0 == 0) goto L78
            float r1 = java.lang.Math.abs(r4)
            X.0joA r0 = com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB.LIZJ()
            float r0 = r0.LIZJ()
            float r1 = r1 * r0
            float r0 = java.lang.Math.abs(r5)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L78
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L78
        L49:
            r0 = 1
        L4a:
            r6.LJI = r0
            r6.LJII = r0
        L4e:
            boolean r0 = r6.LJI
            if (r0 == 0) goto L59
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 > 0) goto L57
            r2 = 0
        L57:
            r6.LJJI = r2
        L59:
            return
        L5a:
            boolean r0 = r6.LJII
            if (r0 == 0) goto L78
            float r1 = java.lang.Math.abs(r5)
            X.0joA r0 = com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB.LIZJ()
            float r0 = r0.LIZJ()
            float r1 = r1 * r0
            float r0 = java.lang.Math.abs(r4)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L78
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 <= 0) goto L78
            goto L49
        L78:
            r0 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2354921H0d.LJIIIIZZ(android.view.MotionEvent):void");
    }

    public static boolean LJ(SwipeDismissFrameLayout layout, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        Iterator<T> it = layout.getDragCallbacks().iterator();
        while (it.hasNext()) {
            if (((InterfaceC2354961H0h) it.next()).LIZLLL(ev)) {
                return true;
            }
        }
        return false;
    }

    public C2354921H0d(SwipeDismissFrameLayout layout, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ = layout;
        this.LJII = true;
        Boolean bool = Boolean.FALSE;
        this.LJIILLIIL = new Pair<>(bool, bool);
        this.LJIJI = 0.25f;
        this.LJJ = "";
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.LIZIZ = viewConfiguration.getScaledTouchSlop();
        this.LIZJ = viewConfiguration.getScaledMinimumFlingVelocity();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        this.LJIIZILJ = new DecelerateInterpolator(1.0f);
        this.LJJII = -1L;
    }

    public final void LJII(float f, float f2) {
        float height;
        float f3;
        float f4;
        try {
            if (!this.LJJI) {
                height = f / this.LIZ.getWidth();
            } else {
                height = f2 / this.LIZ.getHeight();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.swi.swi1", "sepro2", "java/lang/Exception", ProfileManager.VERSION);
            height = 1.0f;
        }
        if (!this.LJIJ) {
            Iterator<T> it = this.LIZ.getDragCallbacks().iterator();
            while (it.hasNext()) {
                ((InterfaceC2354961H0h) it.next()).LIZ(this.LIZ);
            }
        }
        this.LJIJ = true;
        if (this.LIZ.getEnableSwipeFreeWithShrink()) {
            Float fEvaluate = LJJIIZ.evaluate(height, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(0.6f));
            Intrinsics.checkNotNull(fEvaluate);
            float fFloatValue = fEvaluate.floatValue();
            if (fFloatValue > 0.6f) {
                f3 = fFloatValue * f;
            } else {
                f3 = f;
            }
            this.LJIIL = f3;
            this.LIZ.setTranslationX(f3);
            float fFloatValue2 = fEvaluate.floatValue();
            float fFloatValue3 = fEvaluate.floatValue();
            if (fFloatValue3 > 0.6f) {
                f4 = fFloatValue3 * f2;
            } else {
                f4 = f2;
            }
            this.LIZ.setScaleX(fFloatValue2);
            this.LIZ.setScaleY(fFloatValue2);
            this.LJIILIIL = f4;
            this.LIZ.setTranslationY(f4);
        } else {
            this.LJIIL = RangesKt___RangesKt.coerceAtLeast(f, 0.0f);
            this.LIZ.setTranslationX(RangesKt___RangesKt.coerceAtLeast(f, 0.0f));
        }
        if (!this.LJJI) {
            if (f <= 0.0f) {
                return;
            }
        } else if (f2 <= 0.0f) {
            return;
        }
        Iterator<T> it2 = this.LIZ.getDragCallbacks().iterator();
        while (it2.hasNext()) {
            ((InterfaceC2354961H0h) it2.next()).LIZJ(this.LIZ, height);
        }
    }

    public static boolean LIZIZ(View view, boolean z, float f, float f2, float f3) {
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                float f4 = scrollX + f2;
                if (f4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && f4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) {
                    float f5 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + f3;
                    if (f5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && f5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, f, f4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), f5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally((int) (-f))) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(View view, boolean z, float f, float f2, float f3) {
        if (!LIZ()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                float f4 = f2 + scrollX;
                if (f4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && f4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) {
                    float f5 = f3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    if (f5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && f5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, f, f4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), f5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && view.canScrollVertically((int) (-f))) {
            return true;
        }
        return false;
    }
}
