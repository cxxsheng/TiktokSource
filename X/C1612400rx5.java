package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rx5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612400rx5 {
    @JvmStatic
    public static View LIZ(boolean z, int i, DataCenter dataCenter, ViewGroup parent) {
        int i2;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (z) {
            if (i == 1) {
                i2 = R.layout.__res_0x7f0d431c;
            } else {
                i2 = R.layout.__res_0x7f0d431d;
            }
        } else {
            i2 = R.layout.__res_0x7f0d431e;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
