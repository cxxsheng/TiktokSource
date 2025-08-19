package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319990kLS {
    public static C1320370kM4 LIZ(int i, ViewGroup view) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
        if (i == 1) {
            i2 = R.layout.__res_0x7f0d15f1;
        } else {
            i2 = R.layout.__res_0x7f0d15f2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, view, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1320370kM4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
    }
}
