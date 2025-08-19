package X;

import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.0jqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301070jqw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Window window, boolean z) {
        int i;
        if (window != null && !TiktokSkinHelper.isNightMode()) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
            if (z) {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
            }
            if (i != iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), i);
            }
        }
    }
}
