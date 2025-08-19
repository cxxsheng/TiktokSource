package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878450YRk {
    public static final /* synthetic */ int LIZ = 0;

    public static ViewOnClickListenerC878430YRi LIZ(ViewGroup parent, String keyword, C0YR9 pp) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(pp, "pp");
        int i = ViewOnClickListenerC878430YRi.u;
        ViewOnClickListenerC878430YRi viewOnClickListenerC878430YRi = new ViewOnClickListenerC878430YRi(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3063, parent), pp);
        viewOnClickListenerC878430YRi.f2597t = keyword;
        viewOnClickListenerC878430YRi.r = "search_result";
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq = viewOnClickListenerC878430YRi.s;
        if (viewOnClickListenerC878510YRq != null) {
            viewOnClickListenerC878510YRq.g = "search_result";
        }
        return viewOnClickListenerC878430YRi;
    }
}
