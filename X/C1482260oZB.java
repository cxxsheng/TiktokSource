package X;

import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;

/* renamed from: X.0oZB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482260oZB {
    public static boolean LIZ(Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null || (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & 8192) != 8192) {
            return false;
        }
        return true;
    }
}
