package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YKH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YKH {
    public static C0YK8 LIZ(ViewGroup parent, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, Function2 function2, InterfaceC876570YKe interfaceC876570YKe, Lifecycle lifecycle, SearchGridCommodityFragment searchGridCommodityFragment, String str, int i) throws Throwable {
        SearchGridCommodityFragment searchGridCommodityFragment2 = searchGridCommodityFragment;
        Lifecycle lifecycle2 = lifecycle;
        InterfaceC876570YKe interfaceC876570YKe2 = interfaceC876570YKe;
        Function2 function22 = function2;
        C0Y11 c0y112 = c0y11;
        a0 a0Var2 = a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t2 = interfaceC872300Y3t;
        int i2 = C0YK8.Z;
        String str2 = null;
        if ((i & 2) != 0) {
            interfaceC872300Y3t2 = null;
        }
        if ((i & 4) != 0) {
            a0Var2 = null;
        }
        if ((i & 8) != 0) {
            c0y112 = null;
        }
        if ((i & 16) != 0) {
            function22 = null;
        }
        if ((i & 32) != 0) {
            interfaceC876570YKe2 = null;
        }
        if ((i & 64) != 0) {
            lifecycle2 = null;
        }
        if ((i & 128) != 0) {
            searchGridCommodityFragment2 = null;
        }
        if ((i & 256) == 0) {
            str2 = str;
        }
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3198, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0YK8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function22, interfaceC872300Y3t2, a0Var2, c0y112, interfaceC876570YKe2, lifecycle2, searchGridCommodityFragment2, str2, null, false, 1536);
    }
}
