package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.bullet.KiwiLynxAutoPlayHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C881660YbZ extends SearchCommodityHittingArea {
    public final Rect u;

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final boolean LJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final void LJI() {
        InterfaceC881850Ybs interfaceC881850Ybs;
        ViewGroup viewGroupWv;
        super.LJI();
        View view = this.b;
        if (view instanceof RecyclerView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            Object adapter = ((RecyclerView) view).getAdapter();
            LinearLayout linearLayoutKJ0 = null;
            if (adapter instanceof InterfaceC881850Ybs) {
                interfaceC881850Ybs = (InterfaceC881850Ybs) adapter;
            } else {
                if (!(adapter instanceof C1020100cXl)) {
                    return;
                }
                Object obj = ((C1020100cXl) adapter).a;
                if (!(obj instanceof InterfaceC881850Ybs)) {
                    return;
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.topsection.ITopSectionProvider");
                interfaceC881850Ybs = (InterfaceC881850Ybs) obj;
            }
            if (interfaceC881850Ybs != null) {
                this.b.getGlobalVisibleRect(this.u);
                InterfaceC881890Ybw interfaceC881890YbwLLJJJJ = interfaceC881850Ybs.LLJJJJ();
                if (interfaceC881890YbwLLJJJJ != null) {
                    viewGroupWv = interfaceC881890YbwLLJJJJ.wv();
                } else {
                    viewGroupWv = null;
                }
                Rect rect = new Rect();
                if (viewGroupWv != null) {
                    viewGroupWv.getGlobalVisibleRect(rect);
                }
                int i = rect.top;
                if (i > 0) {
                    Rect rect2 = this.u;
                    rect2.top = i;
                    rect2.left = rect.left;
                }
                InterfaceC881890Ybw interfaceC881890YbwLLJJJJ2 = interfaceC881850Ybs.LLJJJJ();
                if (interfaceC881890YbwLLJJJJ2 != null) {
                    linearLayoutKJ0 = interfaceC881890YbwLLJJJJ2.kJ0();
                }
                Rect rect3 = new Rect();
                if (linearLayoutKJ0 != null) {
                    linearLayoutKJ0.getGlobalVisibleRect(rect3);
                }
                int i2 = rect3.top;
                if (i2 > 0) {
                    Rect rect4 = this.u;
                    rect4.top = i2;
                    rect4.left = rect3.left;
                    return;
                }
                return;
            }
            return;
        }
        view.getGlobalVisibleRect(this.u);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final void LJJIFFI(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        for (ScrollStateObserver scrollStateObserver : observers) {
            if (C881670Yba.LIZ(scrollStateObserver) != null) {
                scrollStateObserver.LJIJ();
            }
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                ecommerceServiceLIZIZ.LJJLJLI(scrollStateObserver);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final boolean LJJ(ScrollStateObserver scrollStateObserver) {
        Boolean boolLJLIIIL;
        if (scrollStateObserver != 0) {
            int i = scrollStateObserver.getLocation().top;
            int i2 = scrollStateObserver.getLocation().bottom;
            int i3 = i2 - i;
            boolean z = scrollStateObserver instanceof InterfaceC880610YZs;
            if (z) {
                InterfaceC880610YZs interfaceC880610YZs = (InterfaceC880610YZs) scrollStateObserver;
                if (interfaceC880610YZs.LJFF() != null) {
                    InterfaceC880620YZt interfaceC880620YZtLJFF = interfaceC880610YZs.LJFF();
                    Intrinsics.checkNotNull(interfaceC880620YZtLJFF);
                    if (interfaceC880620YZtLJFF.LIZ(interfaceC880610YZs)) {
                        return true;
                    }
                }
            }
            if ((scrollStateObserver instanceof InterfaceC875410YFs) && z && ((C880600YZr) this.d.getValue()).LIZ((InterfaceC880610YZs) scrollStateObserver)) {
                return true;
            }
            KiwiLynxAutoPlayHelper kiwiLynxAutoPlayHelperLIZ = C881670Yba.LIZ(scrollStateObserver);
            if (kiwiLynxAutoPlayHelperLIZ != null) {
                return kiwiLynxAutoPlayHelperLIZ.LIZLLL(scrollStateObserver);
            }
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && (boolLJLIIIL = ecommerceServiceLIZIZ.LJLIIIL(scrollStateObserver)) != null) {
                return boolLJLIIIL.booleanValue();
            }
            Rect rect = this.u;
            int i4 = rect.top;
            if (i4 <= i && rect.bottom >= i2) {
                return true;
            }
            if (i < i4) {
                if (i3 * this.h.getRollInAreaPercent() >= i2 - this.u.top) {
                    return false;
                }
                return true;
            }
            if (rect.bottom < i2 && i3 * this.h.getRollInAreaPercent() < this.u.bottom - i) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final boolean LJJI(ScrollStateObserver scrollStateObserver) {
        Boolean boolLJLIIIL;
        boolean zBooleanValue;
        if (scrollStateObserver != 0) {
            int i = scrollStateObserver.getLocation().top;
            int i2 = scrollStateObserver.getLocation().bottom;
            int i3 = i2 - i;
            if (scrollStateObserver instanceof InterfaceC880610YZs) {
                InterfaceC880610YZs interfaceC880610YZs = (InterfaceC880610YZs) scrollStateObserver;
                if (interfaceC880610YZs.LJFF() != null) {
                    InterfaceC880620YZt interfaceC880620YZtLJFF = interfaceC880610YZs.LJFF();
                    Intrinsics.checkNotNull(interfaceC880620YZtLJFF);
                    if (interfaceC880620YZtLJFF.LIZ(interfaceC880610YZs)) {
                        return false;
                    }
                }
            }
            KiwiLynxAutoPlayHelper kiwiLynxAutoPlayHelperLIZ = C881670Yba.LIZ(scrollStateObserver);
            if (kiwiLynxAutoPlayHelperLIZ != null) {
                zBooleanValue = kiwiLynxAutoPlayHelperLIZ.LIZLLL(scrollStateObserver);
            } else {
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null && (boolLJLIIIL = ecommerceServiceLIZIZ.LJLIIIL(scrollStateObserver)) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isObserverOutRegion: SaaS kiwiFruit，stopPlay = ");
                    sb.append(!boolLJLIIIL.booleanValue());
                    Logger.d("SearchCommodityHittingArea", StringBuilderCache.release(sb));
                    zBooleanValue = boolLJLIIIL.booleanValue();
                } else {
                    Rect rect = this.u;
                    if (i < rect.top) {
                        if (i3 * this.h.getRollOutAreaPercent() <= i2 - this.u.top) {
                            return false;
                        }
                        return true;
                    }
                    if (rect.bottom < i2 && i3 * this.h.getRollOutAreaPercent() > this.u.bottom - i) {
                        return true;
                    }
                }
            }
            return !zBooleanValue;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final boolean LJIILL(ScrollStateObserver scrollStateObserver, ScrollStateObserver scrollStateObserver2) {
        if (scrollStateObserver == scrollStateObserver2) {
            if (C881670Yba.LIZ(scrollStateObserver2) == null) {
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ == null || !ecommerceServiceLIZIZ.LJJJZ(scrollStateObserver2)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881660YbZ(FragmentActivity fragmentActivity, RecyclerView view, a0 manager) {
        super(fragmentActivity, view, manager, null);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.u = new Rect();
    }
}
