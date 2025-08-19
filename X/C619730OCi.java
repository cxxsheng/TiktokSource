package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0OCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619730OCi {
    public static void LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        try {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
                Window window = topActivity.getWindow();
                if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setHapticFeedbackEnabled(true);
                }
                Window window2 = topActivity.getWindow();
                if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.performHapticFeedback(3);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ada.vh.com7.bot.bot31.dig16", "trivib1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }
}
