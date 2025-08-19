package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.MessageQueue;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C653202Zz {
    public static void LIZJ(Handler handler, HandlerC660102b6 handlerC660102b6) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (handler == null) {
            return;
        }
        try {
            Field fieldLIZIZ = C625802Pl.LIZIZ(Handler.class, "mQueue");
            fieldLIZIZ.setAccessible(true);
            MessageQueue messageQueue = (MessageQueue) fieldLIZIZ.get(handler);
            if (messageQueue != null) {
                try {
                    Field fieldLIZIZ2 = C625802Pl.LIZIZ(MessageQueue.class, "mMessages");
                    fieldLIZIZ2.setAccessible(true);
                    Message message = (Message) fieldLIZIZ2.get(messageQueue);
                    while (message != null) {
                        if (message.getTarget() == handler) {
                            message.setTarget(handlerC660102b6);
                        }
                        try {
                            Field fieldLIZIZ3 = C625802Pl.LIZIZ(Message.class, "next");
                            fieldLIZIZ3.setAccessible(true);
                            Object obj = fieldLIZIZ3.get(message);
                            if (obj != null) {
                                message = (Message) obj;
                            } else {
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.qmi.com.FixTools", "nexme", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.qmi.com.FixTools", "replaceMessagesHandler", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.qmi.com.FixTools", "gmequ", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static int LIZ(Object obj, String str, HandlerC660102b6 handlerC660102b6) {
        Field fieldLIZIZ;
        int i = 0;
        try {
            fieldLIZIZ = C625802Pl.LIZIZ(obj.getClass(), str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.qmi.com.FixTools", "repdis12han", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (fieldLIZIZ == null) {
            return 0;
        }
        fieldLIZIZ.setAccessible(true);
        Object obj2 = fieldLIZIZ.get(obj);
        if (obj2 instanceof ArrayMap) {
            for (Object obj3 : ((ArrayMap) obj2).values()) {
                if (obj3 instanceof ArrayMap) {
                    for (Object obj4 : ((ArrayMap) obj3).values()) {
                        try {
                            Field fieldLIZIZ2 = C625802Pl.LIZIZ(obj4.getClass(), "mActivityThread");
                            if (fieldLIZIZ2 != null) {
                                fieldLIZIZ2.setAccessible(true);
                                fieldLIZIZ2.set(obj4, handlerC660102b6);
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.qmi.com.FixTools", "replaceHandler", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        i++;
                    }
                }
            }
        }
        return i;
    }

    public static void LIZIZ(Context context, Object obj, HandlerC660102b6 handlerC660102b6) {
        try {
            Method methodLJ = C625802Pl.LJ(obj.getClass(), "peekPackageInfo", String.class, Boolean.TYPE);
            methodLJ.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, obj, new Object[]{context.getPackageName(), Boolean.TRUE});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                return;
            }
            LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "mReceivers", handlerC660102b6);
            LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "mServices", handlerC660102b6);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.qmi.com.FixTools", "reploa2apkhan", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
