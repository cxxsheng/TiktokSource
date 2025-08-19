package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334910kjW {
    public static final View LIZ(boolean z, Context context, int i, ViewGroup viewGroup) throws Throwable {
        if (z) {
            View viewLIZIZ = C2234501CQz.LIZIZ(context, i, viewGroup, false, -1);
            Intrinsics.checkNotNull(viewLIZIZ);
            return viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
