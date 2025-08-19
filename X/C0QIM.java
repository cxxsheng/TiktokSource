package X;

import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;

/* renamed from: X.0QIM, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QIM {
    public static void LIZ(Window window, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & i) == i) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i | iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
    }
}
