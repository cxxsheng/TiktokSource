package X;

import android.view.VelocityTracker;
import android.widget.OverScroller;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1IPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387061IPt {
    public final C2387041IPr LIZ;
    public final C1IQ3 LIZIZ;
    public final ParentViewScrollStateContext LIZJ;
    public int LIZLLL;
    public long LJ;
    public final OverScroller LJFF;
    public final C1IQ1 LJI;
    public final RunnableC2387071IPu LJII;
    public final VelocityTracker LJIIIIZZ;

    public final int LIZ() {
        this.LJIIIIZZ.computeCurrentVelocity(1000, this.LIZJ.LIZIZ);
        return -((int) this.LJIIIIZZ.getYVelocity());
    }

    public final void LIZIZ() {
        ParentViewScrollStateContext parentViewScrollStateContext = this.LIZJ;
        parentViewScrollStateContext.LJIJ = 0;
        boolean z = parentViewScrollStateContext.LJ;
        parentViewScrollStateContext.LJ = false;
        parentViewScrollStateContext.LIZIZ(ParentViewScrollStateContext.State.CHILD_UN_NESTED_FLING, z, false);
        this.LJ = -1L;
        this.LIZLLL = 0;
        this.LJFF.abortAnimation();
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJI);
        TimonTransmit.android_view_View_removeCallbacks(this.LIZ, this.LJII);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1IQ1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1IPu] */
    public C2387061IPt(C2387041IPr parentNestedScrollView, C1IQ3 nestProvider, ParentViewScrollStateContext sContext) {
        Intrinsics.checkNotNullParameter(parentNestedScrollView, "parentNestedScrollView");
        Intrinsics.checkNotNullParameter(nestProvider, "nestProvider");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.LIZ = parentNestedScrollView;
        this.LIZIZ = nestProvider;
        this.LIZJ = sContext;
        this.LJ = -1L;
        this.LJFF = new OverScroller(parentNestedScrollView.getContext());
        this.LJI = new Runnable() { // from class: X.1IQ1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int realScrollY = this.a.LIZ.getRealScrollY();
                C2387061IPt c2387061IPt = this.a;
                if (realScrollY == c2387061IPt.LIZLLL) {
                    c2387061IPt.LIZIZ();
                } else {
                    c2387061IPt.LIZLLL = realScrollY;
                    TimonTransmit.android_view_View_postDelayed(c2387061IPt.LIZ, this, 100L);
                }
            }
        };
        this.LJII = new Runnable() { // from class: X.1IPu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF.computeScrollOffset();
                int i = -((int) this.a.LJFF.getCurrVelocity());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check child view, velocityY=[");
                sb.append(i);
                sb.append(']');
                C1FY6.LIZ("NS_ParentFlingHelper", StringBuilderCache.release(sb));
                if (this.a.LJ >= 0 && System.currentTimeMillis() - this.a.LJ <= 3500 && i != 0) {
                    if (this.a.LIZ.getRealScrollY() <= this.a.LIZIZ.N8() && this.a.LIZIZ.LIZIZ()) {
                        this.a.LIZIZ();
                        this.a.LIZ.fling(i);
                        return;
                    } else {
                        TimonTransmit.android_view_View_postOnAnimation(this.a.LIZ, this);
                        return;
                    }
                }
                this.a.LIZIZ();
            }
        };
        this.LJIIIIZZ = VelocityTracker.obtain();
    }
}
