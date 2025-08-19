package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.result.viewholder.ECSearchProductOnlySingleViewHolder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YP8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YP8 {
    public static ECSearchProductOnlySingleViewHolder LIZ(ViewGroup parent, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, Function2 function2, Lifecycle lifecycle, Fragment fragment, int i) throws Throwable {
        Lifecycle lifecycle2 = lifecycle;
        Function2 function22 = function2;
        C0Y11 c0y112 = c0y11;
        a0 a0Var2 = a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t2 = interfaceC872300Y3t;
        int i2 = ECSearchProductOnlySingleViewHolder.L0;
        Fragment fragment2 = null;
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
            lifecycle2 = null;
        }
        if ((i & 64) == 0) {
            fragment2 = fragment;
        }
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3198, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ECSearchProductOnlySingleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t2, a0Var2, c0y112, function22, fragment2, lifecycle2, null);
    }
}
