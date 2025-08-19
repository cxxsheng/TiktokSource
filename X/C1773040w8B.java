package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w8B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773040w8B {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        Activity topActivity;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        try {
            if (C1795780wir.LIZ().LJIIIIZZ().LIZIZ() && (topActivity = C1795780wir.LIZ().LJI().getTopActivity()) != null && !topActivity.isFinishing() && !topActivity.isDestroyed()) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.uti.mom7", "trivib1", "java/lang/Throwable", ProfileManager.VERSION);
            C1795780wir.LIZ().getMonitorService().ensureNotReachHere(th);
        }
    }

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
            return true;
        }
        return false;
    }
}
