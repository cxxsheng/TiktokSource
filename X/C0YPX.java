package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdBrandInnovationLiveViewHolder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YPX {
    @JvmStatic
    public static ICommonSearchViewHolder LIZ(ViewGroup parent, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Function2 function2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (interfaceC872300Y3t == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        if (c0y11 == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        ISearchBusinessService.LIZ.getClass();
        return new ECSearchAdBrandInnovationLiveViewHolder(C877210YMq.LIZ().LJJJJJ(R.layout.__res_0x7f0d2f4a, parent), interfaceC872300Y3t, c0y11, a0Var, function2);
    }
}
