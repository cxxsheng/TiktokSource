package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188110guk {
    public static C1188100guj LIZ(PhotoSearchBaseFragment fragment, C1199340hCr parent, C1194030h4I params, boolean z, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(params, "params");
        C1188100guj c1188100guj = new C1188100guj();
        if (c1188100guj.LIZ == null) {
            HashMap map = new HashMap(C1187270gtO.LIZ);
            Context contextRequireContext = fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C1188080guh c1188080guh = new C1188080guh(fragment, map, new C1182470gle(contextRequireContext, null));
            c1188100guj.LIZ = c1188080guh;
            c1188080guh.LJIIIIZZ = z;
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.widget.AppBarPinLinearLayout");
            c1188080guh.LJI = parent;
            FilterViewModel filterViewModel = c1188080guh.LJII;
            if (filterViewModel != null) {
                filterViewModel.A = parent.getChildCount();
            }
            FilterViewModel filterViewModel2 = c1188080guh.LJII;
            if (filterViewModel2 != null) {
                Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.vision.widget.AppBarPinLinearLayout.LayoutParams");
                filterViewModel2.B = params;
            }
            c1188080guh.LJIIIZ = str;
        }
        return c1188100guj;
    }
}
