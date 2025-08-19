package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import kotlin.jvm.internal.ALambdaS148S0101000_52;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1IPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387031IPq {
    public final C1IQ3 LIZ;
    public final C2387041IPr LIZIZ;
    public final ParentPullDownView LIZJ;
    public final ParentViewScrollStateContext LIZLLL;
    public final C1IQ0 LJ;
    public final C2387121IPz LJFF;

    public final int LIZ(int i, int i2) {
        int iN8;
        C1IQ0 c1iq0 = this.LJ;
        if (c1iq0.LIZ.getRealScrollY() > c1iq0.LIZJ.N8() && i < 0 && Math.abs(i) > c1iq0.LIZLLL.LIZ) {
            C1IQ0 c1iq02 = this.LJ;
            if (c1iq02.LJ == null) {
                int realScrollY = c1iq02.LIZ.getRealScrollY();
                if (c1iq02.LIZJ.LIZ()) {
                    iN8 = 0;
                } else {
                    iN8 = c1iq02.LIZJ.N8();
                }
                c1iq02.LIZLLL.LJIJJ = true;
                ValueAnimator valueAnimator = C2310451FPc.LIZ;
                Intrinsics.checkNotNullExpressionValue(c1iq02.LIZ.getContext(), "getContext(...)");
                ALambdaS148S0101000_52 aLambdaS148S0101000_52 = new ALambdaS148S0101000_52(c1iq02, iN8, 0);
                ValueAnimator valueAnimator2 = C2310451FPc.LIZ;
                valueAnimator2.removeAllUpdateListeners();
                valueAnimator2.cancel();
                valueAnimator2.setIntValues(realScrollY, iN8);
                valueAnimator2.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS148S0101000_52, 355));
                valueAnimator2.setInterpolator(new DecelerateInterpolator());
                valueAnimator2.setDuration((Math.abs(realScrollY - iN8) * 1000) / C0ZPC.LIZ(r5, 1200));
                valueAnimator2.start();
                Intrinsics.checkNotNull(valueAnimator2);
                c1iq02.LJ = valueAnimator2;
            }
        } else {
            if (this.LIZIZ.getUserStrategy().LIZIZ) {
                return i;
            }
            ParentViewScrollStateContext parentViewScrollStateContext = this.LIZLLL;
            if (!parentViewScrollStateContext.LJFF && !parentViewScrollStateContext.LJI && !parentViewScrollStateContext.LIZLLL && !parentViewScrollStateContext.LIZJ && parentViewScrollStateContext.LJIJ >= 0) {
                if (!parentViewScrollStateContext.LJIJI) {
                    return i;
                }
            } else {
                int iLIZIZ = LIZIZ(i, i2);
                if (iLIZIZ != 0 && i != iLIZIZ) {
                    return LIZIZ(iLIZIZ, i2);
                }
                return iLIZIZ;
            }
        }
        return 0;
    }

    public final int LIZIZ(int i, int i2) {
        int iLJI;
        int i3;
        C2387121IPz c2387121IPz = this.LJFF;
        int iN8 = 0;
        if (c2387121IPz.LIZLLL.LJII || c2387121IPz.LIZIZ.getPullDownHeight() > 0 || (c2387121IPz.LIZJ.LIZIZ() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2387121IPz.LIZ) <= 0 && c2387121IPz.LIZIZ.getPullDownHeight() == 0 && i < 0)) {
            C2387121IPz c2387121IPz2 = this.LJFF;
            c2387121IPz2.LIZ.setScrollY(0);
            if (i2 == 0) {
                ParentViewScrollStateContext parentViewScrollStateContext = c2387121IPz2.LIZLLL;
                int i4 = parentViewScrollStateContext.LJIIJ;
                if (i4 >= 0 && (i3 = parentViewScrollStateContext.LJIIL) >= 0) {
                    c2387121IPz2.LIZIZ.LIZ(i3 - i4);
                }
            } else {
                long jLIZ = c2387121IPz2.LIZLLL.LIZ();
                if (jLIZ < 0 && !c2387121IPz2.LIZIZ.LIZIZ()) {
                    ParentPullDownView parentPullDownView = c2387121IPz2.LIZIZ;
                    C2387041IPr parentNestedScrollView = c2387121IPz2.LIZ;
                    float f = jLIZ / 2;
                    parentPullDownView.getClass();
                    Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
                    if (parentPullDownView.getPullDownHeight() == 0 && f < 0.0f && parentPullDownView.a.isFinished()) {
                        C1IQ3 nestedScrollProvider$profile_release = parentNestedScrollView.getNestedScrollProvider$profile_release();
                        if (nestedScrollProvider$profile_release != null) {
                            iLJI = nestedScrollProvider$profile_release.LJI();
                        } else {
                            iLJI = 0;
                        }
                        parentPullDownView.a.fling(0, 0, 0, -((int) f), 0, 0, 0, iLJI);
                        TimonTransmit.android_view_View_postOnAnimation(parentPullDownView, parentPullDownView.h);
                        parentPullDownView.b = System.currentTimeMillis();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startFling, velocityY=[");
                        sb.append(f);
                        sb.append("], maxY=[");
                        sb.append(iLJI);
                        sb.append(']');
                        C1FY6.LIZ("NS_ParentPullDownView", StringBuilderCache.release(sb));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 3, 0.0f, 0.0f, 0);
                    C1IQ3 c1iq3 = c2387121IPz2.LIZJ;
                    Intrinsics.checkNotNull(motionEventObtain);
                    c1iq3.LIZJ(motionEventObtain);
                }
            }
            return 0;
        }
        C1IQ0 c1iq0 = this.LJ;
        if (c1iq0.LIZIZ.getPullDownHeight() > 0) {
            return i;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c1iq0.LIZ);
        int iN82 = c1iq0.LIZJ.N8();
        if ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < 0 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= iN82) && (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY != iN82 || i >= 0 || !c1iq0.LIZJ.LIZIZ())) {
            return i;
        }
        C1IQ0 c1iq02 = this.LJ;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c1iq02.LIZ) + i;
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 >= 0) {
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 > c1iq02.LIZJ.N8()) {
                iN8 = c1iq02.LIZJ.N8();
            } else {
                iN8 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2;
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY3 = iN8 - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c1iq02.LIZ);
        c1iq02.LIZ.setScrollY(iN8);
        return i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY3;
    }

    public C2387031IPq(C1IQ3 nestedScrollProvider, C2387041IPr parentNestedScrollView, ParentViewScrollStateContext sContext, ParentPullDownView pullDownView) {
        Intrinsics.checkNotNullParameter(nestedScrollProvider, "nestedScrollProvider");
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(pullDownView, "pullDownView");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.LIZ = nestedScrollProvider;
        this.LIZIZ = parentNestedScrollView;
        this.LIZJ = pullDownView;
        this.LIZLLL = sContext;
        this.LJ = new C1IQ0(nestedScrollProvider, parentNestedScrollView, sContext, pullDownView);
        this.LJFF = new C2387121IPz(nestedScrollProvider, parentNestedScrollView, sContext, pullDownView);
    }
}
