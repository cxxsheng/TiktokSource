package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.common.topsection.ECSearchFilterCard;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184340gof {
    public static ECSearchFilterCard LIZ(Fragment fragment, ViewGroup parent, ViewGroup pinnedParent, Integer num) {
        Context context;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(pinnedParent, "pinnedParent");
        ECSearchFilterCard eCSearchFilterCard = new ECSearchFilterCard();
        if (eCSearchFilterCard.LIZ == null && (context = fragment.getContext()) != null) {
            C1188040gud c1188040gud = new C1188040gud(parent, fragment, new HashMap(C1187270gtO.LIZ), new C1182460gld(context, fragment), num);
            eCSearchFilterCard.LIZ = c1188040gud;
            LinearLayout linearLayout2 = c1188040gud.LJIIZILJ;
            if (linearLayout2 != null) {
                C0YN2.LJIIJ(linearLayout2, 20, true, true, false, false);
                parent.addView(linearLayout2);
            }
            C1188040gud c1188040gud2 = eCSearchFilterCard.LIZ;
            if (c1188040gud2 != null && (linearLayout = c1188040gud2.LJIJJ) != null) {
                pinnedParent.addView(linearLayout);
            }
            float f = FilterSelectStatusViewModel.l;
            eCSearchFilterCard.LIZIZ = C1182640glv.LIZ(fragment);
        }
        return eCSearchFilterCard;
    }
}
