package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.viewpager.customview.ECLazyRtlViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175030gZe implements ICommodityTabScrollListener {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final ViewGroup LIZJ;
    public final ECSearchParam LIZLLL;
    public View LJ;
    public View LJFF;
    public int LJI;
    public int LJII;

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJI() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return viewGroup.getMeasuredHeight();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final Integer tabShowStatus() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            return Integer.valueOf(viewGroup.getVisibility());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final int LIZIZ() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return 0;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final boolean LJFF() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return false;
        }
        if (LJII() != 0) {
            return true;
        }
        if (this.LJII != 0) {
            LJIIIIZZ(0);
        }
        return false;
    }

    public final int LJII() {
        boolean localVisibleRect;
        Rect rect = new Rect();
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            localVisibleRect = viewGroup.getLocalVisibleRect(rect);
        } else {
            localVisibleRect = true;
        }
        if (rect.top == 0) {
            return 0;
        }
        if (localVisibleRect) {
            return 1;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final boolean LJ() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return false;
        }
        if (LJII() != 2) {
            return true;
        }
        if (this.LJII != LJI()) {
            LJIIIIZZ(LJI());
        }
        return false;
    }

    public final void LJIIIZ(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.height == i) {
                    return;
                } else {
                    layoutParams.height = i;
                }
            }
        } else {
            layoutParams = null;
        }
        ViewGroup viewGroup2 = this.LIZJ;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final void resetTabLayout(Boolean bool) {
        int iLJII = LJII();
        if (iLJII != 0) {
            if (iLJII != 2) {
                int i = this.LJII;
                if (i > 0) {
                    View view = this.LIZIZ;
                    if (view != null) {
                        view.scrollBy(0, -i);
                    }
                    LJIIIIZZ(0);
                    return;
                }
                return;
            }
            View view2 = this.LIZIZ;
            if (view2 != null) {
                view2.scrollBy(0, -LJI());
            }
            LJIIIIZZ(0);
            return;
        }
        LJIIIIZZ(0);
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return;
        }
        View view3 = this.LIZIZ;
        if (view3 != null) {
            view3.scrollBy(0, LJI());
        }
        LJIIIIZZ(LJI());
    }

    public final void LJIIIIZZ(int i) {
        int measuredHeight;
        ECLazyRtlViewPager eCLazyRtlViewPager;
        ECLazyRtlViewPager eCLazyRtlViewPager2;
        ECLazyRtlViewPager eCLazyRtlViewPager3;
        int measuredHeight2;
        this.LJII = i;
        ViewGroup viewGroup = this.LIZ;
        int measuredHeight3 = 0;
        if (viewGroup != null && (measuredHeight2 = viewGroup.getMeasuredHeight()) != 0) {
            this.LJI = measuredHeight2;
        }
        View view = this.LIZIZ;
        if (view != null && view.getMeasuredHeight() != 0) {
            View view2 = this.LIZIZ;
            if (view2 != null) {
                measuredHeight = view2.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            View view3 = this.LJFF;
            if (view3 != null) {
                measuredHeight = view3.getMeasuredHeight();
            }
            int measuredHeight4 = measuredHeight + i;
            Rect rect = new Rect();
            View view4 = this.LJ;
            if (view4 != null && view4.getVisibility() != 8 && view4.getLocalVisibleRect(rect)) {
                measuredHeight4 -= view4.getMeasuredHeight();
            }
            ViewGroup viewGroup2 = this.LIZJ;
            if ((viewGroup2 instanceof ECLazyRtlViewPager) && (eCLazyRtlViewPager3 = (ECLazyRtlViewPager) viewGroup2) != null) {
                eCLazyRtlViewPager3.setScroll(Boolean.FALSE);
            }
            ViewGroup viewGroup3 = this.LIZ;
            if (viewGroup3 != null && viewGroup3.getVisibility() == 8) {
                LJIIIZ(measuredHeight4);
                return;
            }
            ViewGroup viewGroup4 = this.LIZ;
            if (viewGroup4 != null) {
                measuredHeight3 = viewGroup4.getMeasuredHeight();
            }
            LJIIIZ(measuredHeight4 - measuredHeight3);
            if (LJII() == 2) {
                ViewGroup viewGroup5 = this.LIZJ;
                if ((viewGroup5 instanceof ECLazyRtlViewPager) && (eCLazyRtlViewPager2 = (ECLazyRtlViewPager) viewGroup5) != null) {
                    eCLazyRtlViewPager2.setScroll(Boolean.FALSE);
                    return;
                }
                return;
            }
            ViewGroup viewGroup6 = this.LIZJ;
            if (!(viewGroup6 instanceof ECLazyRtlViewPager) || (eCLazyRtlViewPager = (ECLazyRtlViewPager) viewGroup6) == null) {
                return;
            }
            eCLazyRtlViewPager.setScroll(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final void LIZ(int i, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (Math.abs(this.LJII + i) <= LJI() && this.LJII + i >= 0) {
            View view = this.LIZIZ;
            if (view != null) {
                view.scrollBy(0, i);
            }
            consumed[0] = 0;
            consumed[1] = i;
            LJIIIIZZ(this.LJII + i);
            return;
        }
        int i2 = this.LJII;
        if (i2 <= 0) {
            return;
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.scrollBy(0, -i2);
        }
        consumed[0] = 0;
        int i3 = this.LJII;
        int i4 = -i3;
        consumed[1] = i4;
        LJIIIIZZ(i3 + i4);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final void LIZJ(int i, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (this.LJII + i <= LJI()) {
            View view = this.LIZIZ;
            if (view != null) {
                view.scrollBy(0, i);
            }
            consumed[0] = 0;
            consumed[1] = i;
            LJIIIIZZ(this.LJII + i);
            return;
        }
        if (this.LJII + i <= LJI()) {
            return;
        }
        if (this.LJII < LJI()) {
            int iLJI = LJI() - this.LJII;
            View view2 = this.LIZIZ;
            if (view2 != null) {
                view2.scrollBy(0, iLJI);
            }
            consumed[0] = 0;
            consumed[1] = iLJI;
            LJIIIIZZ(this.LJII + iLJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("向上滑动 total > tabHeight totalSlideUp ");
            sb.append(this.LJII);
            sb.append(" ds ");
            sb.append(iLJI);
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("向上滑动 total > tabHeight totalSlideUp ");
        sb2.append(this.LJII);
        sb2.append(" 不滑动 ");
        StringBuilderCache.release(sb2);
    }

    public C1175030gZe(ViewGroup viewGroup, View view, ViewGroup viewGroup2, ECSearchParam eCSearchParam) {
        ViewTreeObserver viewTreeObserver;
        this.LIZ = viewGroup;
        this.LIZIZ = view;
        this.LIZJ = viewGroup2;
        this.LIZLLL = eCSearchParam;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: X.0gZr
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                }
            });
        }
    }
}
