package X;

import android.content.Intent;
import android.os.Build;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0hXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211980hXF {
    public static boolean LIZ;

    public static Intent LIZ(Message message) {
        Intent intent;
        Object obj;
        Object obj2;
        int i = message.what;
        String str = "intent";
        if (i != 100) {
            if (i != 121) {
                if (i != 159) {
                    switch (i) {
                        case 113:
                            if (!"intent".isEmpty() && (obj2 = message.obj) != null) {
                                try {
                                    return (Intent) C623902Os.LIZIZ(obj2, "intent");
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.apm.lau.LaunchSceneHelper", "getReceiverComponentIntent", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                            }
                            return null;
                        case 114:
                        case 115:
                            break;
                        default:
                            return null;
                    }
                }
            }
            if (i != 114 && i != 121) {
                str = i == 115 ? "args" : "";
            }
            if (!str.isEmpty() && (obj = message.obj) != null) {
                try {
                    return (Intent) C623902Os.LIZIZ(obj, str);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.apm.lau.LaunchSceneHelper", "getServiceComponentIntent", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
            return null;
        }
        Object obj3 = message.obj;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28 && i == 100) {
            try {
                return (Intent) C623902Os.LIZIZ(obj3, "intent");
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.lau.LaunchSceneHelper", "getActivityComponentIntent", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        if (i2 >= 28 && i == 159) {
            try {
                List list = (List) C623902Os.LIZIZ(obj3, "mActivityCallbacks");
                if (list != null) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        Object obj4 = list.get(i3);
                        if (obj4 != null && (intent = (Intent) C623902Os.LIZIZ(obj4, "mIntent")) != null) {
                            return intent;
                        }
                    }
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.apm.lau.LaunchSceneHelper", "getActivityComponentIntent", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return null;
    }
}
