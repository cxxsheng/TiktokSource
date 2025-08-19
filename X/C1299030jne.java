package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299030jne {
    public static C1724920usZ LIZ(ViewGroup viewGroup) throws Throwable {
        if (viewGroup == null || viewGroup.getContext() == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1911, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1724920usZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
