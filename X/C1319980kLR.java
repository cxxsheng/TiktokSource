package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319980kLR {
    public static HotSpotViewHolder LIZ(int i, ViewGroup view) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == 2) {
            i2 = R.layout.__res_0x7f0d160a;
        } else if (i == 1) {
            i2 = R.layout.__res_0x7f0d15d5;
        } else {
            i2 = R.layout.__res_0x7f0d160b;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), i2, view, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new HotSpotViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
    }
}
