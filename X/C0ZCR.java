package X;

import Y.ASListenerS12S0100000_21;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotThreeTabAutoPlayFixAB;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ZCR, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCR extends AbstractC1217050hfQ {
    public final View LIZIZ;
    public final RecyclerView LIZJ;
    public final C0ZCS LIZLLL;
    public ViewPropertyAnimator LJ;
    public final ASListenerS12S0100000_21 LJFF;

    @Override // X.AbstractC1217050hfQ
    public final void LIZJ() {
    }

    public final boolean LJIIJ() {
        View view = this.LIZIZ;
        if (view == null || view.getVisibility() == 8 || this.LIZIZ.getTranslationY() == 0.0f) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        View view = this.LIZIZ;
        if (view == null || view.getVisibility() == 8) {
            return true;
        }
        if (this.LIZIZ.getTranslationY() < 0.0f && Math.abs(this.LIZIZ.getTranslationY()) >= this.LIZIZ.getHeight()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return LIZIZ().LIZ(ev);
    }

    @Override // X.AbstractC1217050hfQ
    public final void LJIIIIZZ(View target, int i) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(target, "target");
        LIZIZ().LJI(i, target);
        LIZIZ().stopNestedScroll(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll: tab.top: ");
        View view = this.LIZIZ;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getTop());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    public C0ZCR(View view, RecyclerView recyclerView, C0ZCO c0zco) {
        this.LIZIZ = view;
        this.LIZJ = recyclerView;
        this.LIZLLL = c0zco;
        ASListenerS12S0100000_21 aSListenerS12S0100000_21 = new ASListenerS12S0100000_21(this, 9);
        this.LJFF = aSListenerS12S0100000_21;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(aSListenerS12S0100000_21);
        }
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LJ(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        boolean zLIZJ = LIZIZ().LIZJ(f, f2, target);
        if (LJIIIZ() || LJIIJ()) {
            return LIZIZ().dispatchNestedPreFling(f, f2);
        }
        return zLIZJ;
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LIZLLL(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        boolean zLIZIZ = LIZIZ().LIZIZ(target, f, f2, z);
        if (LJIIIZ() || LJIIJ()) {
            return LIZIZ().dispatchNestedFling(f, f2, z);
        }
        return zLIZIZ;
    }

    @Override // X.AbstractC1217050hfQ
    public final boolean LJII(View child, View target, int i, int i2) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.LIZIZ == null) {
            return LIZIZ().LJFF(child, target, i, i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartNestedScroll: tab.translationY: ");
        sb.append(this.LIZIZ.getTranslationY());
        sb.append("  tab.height: ");
        View view = this.LIZIZ;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" result:");
        sb.append(LJIIIZ());
        StringBuilderCache.release(sb);
        ViewPropertyAnimator viewPropertyAnimator = this.LJ;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.LJ = null;
        LIZIZ().startNestedScroll(i, i2);
        if (i == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1217050hfQ
    public final void LJFF(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (this.LIZIZ == null) {
            LIZIZ().LIZLLL(target, i, i2, consumed, i3);
            return;
        }
        if (i2 > 0) {
            if (LJIIIZ()) {
                C0ZCS c0zcs = this.LIZLLL;
                if (c0zcs != null) {
                    c0zcs.LIZ(-this.LIZIZ.getHeight());
                }
                C0ZCS c0zcs2 = this.LIZLLL;
                if (c0zcs2 != null) {
                    c0zcs2.LIZIZ();
                }
                LIZIZ().LIZLLL(target, i, i2, consumed, i3);
                if (LJIIIZ() || LJIIJ()) {
                    LIZIZ().dispatchNestedPreScroll(i, i2, consumed, null, i3);
                    return;
                }
                return;
            }
            this.LIZIZ.setTranslationY(RangesKt___RangesKt.coerceAtLeast(this.LIZIZ.getTranslationY() - i2, -this.LIZIZ.getHeight()));
        } else if (i2 < 0) {
            if (LJIIJ()) {
                C0ZCS c0zcs3 = this.LIZLLL;
                if (c0zcs3 != null) {
                    c0zcs3.LIZ(0.0f);
                }
                C0ZCS c0zcs4 = this.LIZLLL;
                if (c0zcs4 != null) {
                    c0zcs4.LIZJ();
                }
                LIZIZ().LIZLLL(LIZIZ(), i, i2, consumed, i3);
                if (LJIIIZ() || LJIIJ()) {
                    LIZIZ().dispatchNestedPreScroll(i, i2, consumed, null, i3);
                    return;
                }
                return;
            }
            this.LIZIZ.setTranslationY(RangesKt___RangesKt.coerceAtMost(this.LIZIZ.getTranslationY() - i2, 0.0f));
        }
        C0ZCS c0zcs5 = this.LIZLLL;
        if (c0zcs5 != null) {
            c0zcs5.LIZ(this.LIZIZ.getTranslationY());
        }
        consumed[1] = i2;
    }

    @Override // X.AbstractC1217050hfQ
    public final void LJI(View target, int i, int i2, int i3, int i4, int i5) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(target, "target");
        Lazy lazy = SearchHotSpotThreeTabAutoPlayFixAB.LIZ;
        if (((Boolean) SearchHotSpotThreeTabAutoPlayFixAB.LIZ.getValue()).booleanValue() && i5 == 1 && LJIIJ() && (recyclerView = this.LIZJ) != null && recyclerView.computeVerticalScrollOffset() == 0 && i2 < 0) {
            if (this.LIZJ.getScrollState() != 0) {
                this.LIZJ.stopScroll();
            }
        } else {
            LIZIZ().LJ(target, i, i2, i3, i4, i5);
            if (LJIIIZ() || LJIIJ()) {
                LIZIZ().dispatchNestedScroll(i, i2, i3, i4, null, i5);
            }
        }
    }
}
