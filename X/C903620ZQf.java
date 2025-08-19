package X;

import android.content.Context;
import com.GlobalProxyLancet;

/* renamed from: X.0ZQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903620ZQf {
    public static int LIZ;
    public static int LIZIZ;

    public static int LIZ(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context == null || context.getResources() == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }
}
