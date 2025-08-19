package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YLK, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YLK {
    @JvmStatic
    public static AbsSearchViewHolder LIZ(ViewGroup parent, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String str, Function2 function2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (interfaceC872300Y3t == null) {
            int i = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        if (c0y11 == null) {
            int i2 = C0YLZ.h;
            return C876910YLm.LIZ(parent);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3196, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0YJY(64, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, interfaceC872300Y3t, c0y11, a0Var, null, str, function2);
    }
}
