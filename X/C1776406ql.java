package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;

/* renamed from: X.06ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1776406ql {
    public static void LIZ(Activity activity) {
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        C071L c071l = C071K.LIZJ;
        c071l.LIZ();
        c071l.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
        c071l.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }
}
