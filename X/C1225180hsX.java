package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMergerOpt;

/* renamed from: X.0hsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225180hsX {
    public static void LIZ(Activity activity) {
        if (SystemFlagMergerOpt.LIZ(activity)) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
            int i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 1024;
            if (i != iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), i);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 1024);
    }
}
