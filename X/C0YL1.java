package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YL1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YL1 {
    @JvmStatic
    public static C0YKC LIZ(ViewGroup parent, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String str, Function2 function2) {
        View view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ == null || (view = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d3199, parent)) == null) {
            view = new View(parent.getContext());
        }
        return new C0YKC(64, view, fragment, interfaceC872300Y3t, c0y11, a0Var, null, str, function2);
    }
}
