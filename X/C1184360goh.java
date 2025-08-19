package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.commodity.topsection.ECSearchHybridFilterCard;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184360goh {
    public static ECSearchHybridFilterCard LIZ(SearchGridCommodityFragment fragment, ViewGroup parent, ViewGroup pinnedParent) {
        Context context;
        FragmentActivity activity;
        C1182470gle c1182470gleLJJIJL;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(pinnedParent, "pinnedParent");
        ECSearchHybridFilterCard eCSearchHybridFilterCard = new ECSearchHybridFilterCard();
        if (eCSearchHybridFilterCard.LIZ == null && (context = fragment.getContext()) != null && (activity = fragment.getActivity()) != null) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            SelectStatusViewModel selectStatusViewModelLIZLLL = null;
            if (ecommerceServiceLIZIZ != null) {
                c1182470gleLJJIJL = ecommerceServiceLIZIZ.LJJIJL(context, fragment);
            } else {
                c1182470gleLJJIJL = null;
            }
            if ((c1182470gleLJJIJL instanceof InterfaceC1186810gse) && c1182470gleLJJIJL != null) {
                C1188040gud c1188040gud = new C1188040gud(parent, fragment, new HashMap(C1187270gtO.LIZ), c1182470gleLJJIJL, null);
                eCSearchHybridFilterCard.LIZ = c1188040gud;
                LinearLayout linearLayout2 = c1188040gud.LJIIZILJ;
                if (linearLayout2 != null) {
                    C0YN2.LJIIJ(linearLayout2, 20, true, true, false, false);
                    parent.addView(linearLayout2);
                }
                C1188040gud c1188040gud2 = eCSearchHybridFilterCard.LIZ;
                if (c1188040gud2 != null && (linearLayout = c1188040gud2.LJIJJ) != null) {
                    pinnedParent.addView(linearLayout);
                }
                EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ2 != null) {
                    selectStatusViewModelLIZLLL = ecommerceServiceLIZIZ2.LIZLLL(activity);
                }
                eCSearchHybridFilterCard.LIZIZ = selectStatusViewModelLIZLLL;
            }
        }
        return eCSearchHybridFilterCard;
    }
}
