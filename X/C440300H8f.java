package X;

import O.O;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0H8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440300H8f {
    public static volatile AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sdk.account.ticketguard.AccountTicketGuardHelper").getDeclaredMethod("onAccountSettingsUpdate", new Class[0]), null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.ticketguard.AccountTicketGuardManager", "onAccountSettingsUpdate", "java/lang/Exception", ProfileManager.VERSION);
            C0VYC.LIZIZ("AccountTicketGuardManag", O.C("onAccountSettingsUpdate: fail for exception:", Log.getStackTraceString(e)));
        }
    }

    public static void LIZJ() {
        if (LIZ.compareAndSet(false, true)) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sdk.account.ticketguard.AccountTicketGuardHelper").getDeclaredMethod("initTicketInstance", new Class[0]), null, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.ticketguard.AccountTicketGuardManager", "tryInitTicketInstance", "java/lang/Exception", ProfileManager.VERSION);
                C0VYC.LIZIZ("AccountTicketGuardManag", O.C("tryInitTicketInstance: fail for exception:", Log.getStackTraceString(e)));
            }
        }
    }

    public static void LIZIZ(Context context, Function1 function1) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.sdk.account.ticketguard.AccountTicketGuardHelper").getDeclaredMethod("initTicketGuard", Context.class, Function1.class), null, new Object[]{context, function1});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.ticketguard.AccountTicketGuardManager", "trin", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccountTicketGuardManager.tryInit: fail for exception:");
            sb.append(Log.getStackTraceString(e));
            C0VYC.LIZIZ("AccountTicketGuardManag", StringBuilderCache.release(sb));
            function1.invoke(Boolean.FALSE);
        }
    }
}
