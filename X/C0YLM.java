package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YLM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YLM {
    @JvmStatic
    public static AbsSearchViewHolder LIZ(ViewGroup parent, a0 a0Var, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 playVideoObserver, Function2 function2, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        if (interfaceC872300Y3t == null) {
            int i = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f74, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new SearchCommodityUserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function2, a0Var, interfaceC872300Y3t, playVideoObserver, null, str);
    }
}
