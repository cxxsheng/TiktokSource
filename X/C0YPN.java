package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchAdCommodityBrandBannerViewHolder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YPN {
    @JvmStatic
    public static ICommonSearchViewHolder LIZ(ViewGroup parent, InterfaceC872300Y3t interfaceC872300Y3t, String searchEnterFrom, Function2 function2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(searchEnterFrom, "searchEnterFrom");
        if (interfaceC872300Y3t == null) {
            return new C0YPV(new View(parent.getContext()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f45, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchAdCommodityBrandBannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function2, interfaceC872300Y3t, searchEnterFrom);
    }
}
