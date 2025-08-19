package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNoneScrollViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ga5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175300ga5 implements ICommodityTabScrollListener {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final ViewGroup LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final int LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final int LIZIZ() {
        return LJI();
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
    public final boolean LJFF() {
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            return false;
        }
        if (LJII() != 0) {
            return true;
        }
        if (this.LJ != 0) {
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
        if (this.LJ != LJI()) {
            LJIIIIZZ(LJI());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final void resetTabLayout(Boolean bool) {
        int iLJII = LJII();
        if (iLJII != 0) {
            if (iLJII != 2) {
                int i = this.LJ;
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
    }

    public final void LJIIIIZZ(int i) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        CommodityNoneScrollViewPager commodityNoneScrollViewPager;
        CommodityNoneScrollViewPager commodityNoneScrollViewPager2;
        int measuredHeight;
        int measuredHeight2;
        ViewGroup.LayoutParams layoutParams2;
        CommodityNoneScrollViewPager commodityNoneScrollViewPager3;
        int measuredHeight3;
        this.LJ = i;
        ViewGroup viewGroup = this.LIZ;
        int measuredHeight4 = 0;
        if (viewGroup != null && (measuredHeight3 = viewGroup.getMeasuredHeight()) != 0) {
            this.LIZLLL = measuredHeight3;
        }
        View view = this.LIZIZ;
        if (view != null && view.getMeasuredHeight() != 0) {
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup2 != null && viewGroup2.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf = null;
            if (z) {
                ViewGroup viewGroup3 = this.LIZJ;
                if (viewGroup3 != null) {
                    layoutParams2 = viewGroup3.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                ViewGroup viewGroup4 = this.LIZJ;
                if ((viewGroup4 instanceof CommodityNoneScrollViewPager) && (commodityNoneScrollViewPager3 = (CommodityNoneScrollViewPager) viewGroup4) != null) {
                    commodityNoneScrollViewPager3.setScroll(false);
                }
                if (layoutParams2 != null) {
                    View view2 = this.LIZIZ;
                    if (view2 != null) {
                        measuredHeight4 = view2.getMeasuredHeight();
                    }
                    layoutParams2.height = measuredHeight4 + i;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetTabLayout tabLayoutContainer不可见 ");
                if (layoutParams2 != null) {
                    numValueOf = Integer.valueOf(layoutParams2.height);
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                ViewGroup viewGroup5 = this.LIZJ;
                if (viewGroup5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup5, layoutParams2);
                    return;
                }
                return;
            }
            ViewGroup viewGroup6 = this.LIZJ;
            if (viewGroup6 != null) {
                layoutParams = viewGroup6.getLayoutParams();
                if (layoutParams != null) {
                    View view3 = this.LIZIZ;
                    if (view3 != null) {
                        measuredHeight = view3.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    ViewGroup viewGroup7 = this.LIZ;
                    if (viewGroup7 != null) {
                        measuredHeight2 = viewGroup7.getMeasuredHeight();
                    } else {
                        measuredHeight2 = 0;
                    }
                    layoutParams.height = (measuredHeight - measuredHeight2) + i;
                }
            } else {
                layoutParams = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resetTabLayout tabLayoutContainer可见 ");
            if (layoutParams != null) {
                numValueOf = Integer.valueOf(layoutParams.height);
            }
            sb2.append(numValueOf);
            StringBuilderCache.release(sb2);
            ViewGroup viewGroup8 = this.LIZJ;
            if (viewGroup8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup8, layoutParams);
            }
            if (LJII() == 2) {
                ViewGroup viewGroup9 = this.LIZJ;
                if ((viewGroup9 instanceof CommodityNoneScrollViewPager) && (commodityNoneScrollViewPager2 = (CommodityNoneScrollViewPager) viewGroup9) != null) {
                    commodityNoneScrollViewPager2.setScroll(false);
                    return;
                }
                return;
            }
            ViewGroup viewGroup10 = this.LIZJ;
            if (!(viewGroup10 instanceof CommodityNoneScrollViewPager) || (commodityNoneScrollViewPager = (CommodityNoneScrollViewPager) viewGroup10) == null) {
                return;
            }
            commodityNoneScrollViewPager.setScroll(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final void LIZ(int i, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (Math.abs(this.LJ + i) <= LJI() && this.LJ + i >= 0) {
            View view = this.LIZIZ;
            if (view != null) {
                view.scrollBy(0, i);
            }
            consumed[0] = 0;
            consumed[1] = i;
            LJIIIIZZ(this.LJ + i);
            return;
        }
        int i2 = this.LJ;
        if (i2 <= 0) {
            return;
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.scrollBy(0, -i2);
        }
        consumed[0] = 0;
        int i3 = this.LJ;
        int i4 = -i3;
        consumed[1] = i4;
        LJIIIIZZ(i3 + i4);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener
    public final void LIZJ(int i, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (this.LJ + i <= LJI()) {
            View view = this.LIZIZ;
            if (view != null) {
                view.scrollBy(0, i);
            }
            consumed[0] = 0;
            consumed[1] = i;
            LJIIIIZZ(this.LJ + i);
            return;
        }
        if (this.LJ + i <= LJI()) {
            return;
        }
        if (this.LJ < LJI()) {
            int iLJI = LJI() - this.LJ;
            View view2 = this.LIZIZ;
            if (view2 != null) {
                view2.scrollBy(0, iLJI);
            }
            consumed[0] = 0;
            consumed[1] = iLJI;
            LJIIIIZZ(this.LJ + iLJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("向上滑动 total > tabHeight totalSlideUp ");
            sb.append(this.LJ);
            sb.append(" ds ");
            sb.append(iLJI);
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("向上滑动 total > tabHeight totalSlideUp ");
        sb2.append(this.LJ);
        sb2.append(" 不滑动 ");
        StringBuilderCache.release(sb2);
    }

    public C1175300ga5(ViewGroup viewGroup, View view, ViewGroup viewGroup2) {
        this.LIZ = viewGroup;
        this.LIZIZ = view;
        this.LIZJ = viewGroup2;
    }
}
