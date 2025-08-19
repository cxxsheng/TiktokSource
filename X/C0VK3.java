package X;

import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VK3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VK3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Window window, boolean z) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
        if (z) {
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility ^ 8192);
            }
        } else {
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
        }
    }
}
