package X;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.0iEL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238700iEL {
    public static MessageQueue LIZ;
    public static Field LIZIZ;
    public static Field LIZJ;

    public static MessageQueue LIZ() {
        if (LIZ == null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == Looper.myLooper()) {
                LIZ = Looper.myQueue();
            } else {
                LIZ = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
            }
        }
        return LIZ;
    }

    public static Message LIZIZ(MessageQueue messageQueue) {
        Field field = LIZIZ;
        if (field == null) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.MessageQueue").getDeclaredField("mMessages");
                LIZIZ = declaredField;
                declaredField.setAccessible(true);
                return (Message) LIZIZ.get(messageQueue);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperUtil", "gmeob", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        try {
            return (Message) field.get(messageQueue);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mon.collector.LooperUtil", "gmeob", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Message LIZJ(Message message) throws NoSuchFieldException, SecurityException {
        Field field = LIZJ;
        if (field == null) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Message").getDeclaredField("next");
                LIZJ = declaredField;
                declaredField.setAccessible(true);
                return (Message) LIZJ.get(message);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperUtil", "gnexme", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        try {
            return (Message) field.get(message);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mon.collector.LooperUtil", "gnexme", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
