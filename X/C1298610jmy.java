package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298610jmy extends C1342320kvT {
    public final Function1<View, Unit> d;

    public C1298610jmy(Function1 function1) {
        super(R.layout.__res_0x7f0d3749, function1, true);
        this.d = function1;
    }

    @Override // X.InterfaceC1342490kvk
    public final void LIZ(ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3749, container, true);
        Function1<View, Unit> function1 = this.d;
        if (function1 != null) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }
}
