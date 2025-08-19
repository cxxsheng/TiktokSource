package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875300YFh {
    public static C875290YFg LIZ(ViewGroup parent, Function2 onClick, int i, Function1 onShow, Function1 function1) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    i2 = 0;
                } else {
                    i2 = R.layout.__res_0x7f0d2f42;
                }
            } else {
                i2 = R.layout.__res_0x7f0d2f43;
            }
        } else {
            i2 = R.layout.__res_0x7f0d2f3e;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C875290YFg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, onClick, onShow, function1);
    }
}
