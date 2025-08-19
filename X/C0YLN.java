package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YLN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YLN {
    @JvmStatic
    public static AbsSearchViewHolder LIZ(ViewGroup parent, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String str, Function2 function2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (interfaceC872300Y3t == null) {
            int i = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        if (c0y11 == null) {
            int i2 = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        ISearchBusinessService.LIZ.getClass();
        return new C0YJT(C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d3194, parent), function2, interfaceC872300Y3t, c0y11, a0Var, fragment, null, str, BalanceExecutionNormalLow.ID);
    }
}
