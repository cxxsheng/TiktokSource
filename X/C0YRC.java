package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRC {
    public static C0YRB LIZ(ViewGroup parent, String channel, String entrance) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (C1198550hBa.LIZ(channel, entrance)) {
            i = R.layout.__res_0x7f0d27c9;
        } else {
            i = R.layout.__res_0x7f0d27c8;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C0YRB c0yrb = new C0YRB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c0yrb.p1 = channel;
        c0yrb.u1 = entrance;
        return c0yrb;
    }
}
