package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058M, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C058M {
    public static C058L LIZ(ViewGroup parent, Function2 onClick) throws Throwable {
        int i = C058L.f;
        AFLambdaS354S0000000_2 onShow = AFLambdaS354S0000000_2.get$arr$(113);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0612, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C058L(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, onShow, onClick);
    }
}
