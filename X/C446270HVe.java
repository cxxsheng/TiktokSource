package X;

import android.app.servertransaction.ClientTransaction;
import android.app.servertransaction.ClientTransactionItem;
import android.app.servertransaction.LaunchActivityItem;
import android.app.servertransaction.ResumeActivityItem;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0HVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446270HVe {
    public static volatile C446270HVe LIZ;

    public static C446290HVg LIZJ(Message message) {
        Object obj = message.obj;
        try {
            if (message.what == 113) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                Objects.toString(intent);
                return new C446290HVg(2, intent);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.ut.ActivityThreadUtils", "prrec4", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("ActivityThreadUtils", "error when processReceiver", th);
            return null;
        }
    }

    public static C446290HVg LIZLLL(Message message) {
        try {
            Object obj = message.obj;
            int i = message.what;
            if (i == 114) {
                Field declaredField = obj.getClass().getDeclaredField("info");
                declaredField.setAccessible(true);
                Objects.toString((ServiceInfo) declaredField.get(obj));
                return null;
            }
            if (i == 115) {
                Field declaredField2 = obj.getClass().getDeclaredField("args");
                declaredField2.setAccessible(true);
                Intent intent = (Intent) declaredField2.get(obj);
                Objects.toString(intent);
                return new C446290HVg(1, intent);
            }
            if (i == 121) {
                Field declaredField3 = obj.getClass().getDeclaredField("intent");
                declaredField3.setAccessible(true);
                Intent intent2 = (Intent) declaredField3.get(obj);
                Objects.toString(intent2);
                return new C446290HVg(1, intent2);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.ut.ActivityThreadUtils", "prser", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("ActivityThreadUtils", "error when processService", th);
            return null;
        }
    }

    public static C446290HVg LIZIZ(Message message) {
        Object obj = message.obj;
        try {
            int i = message.what;
            if (i == 100) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                Objects.toString(intent);
                return new C446290HVg(3, intent);
            }
            if (i == 159 && (obj instanceof ClientTransaction) && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]), obj, new Object[0]) instanceof ResumeActivityItem)) {
                Method declaredMethod = ClientTransaction.class.getDeclaredMethod("getCallbacks", new Class[0]);
                declaredMethod.setAccessible(true);
                List list = (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0]);
                if (list.size() != 0) {
                    ClientTransactionItem clientTransactionItem = (ClientTransactionItem) list.get(0);
                    Field fieldLIZLLL = C02ZK.LIZLLL(LaunchActivityItem.class, "mIntent");
                    Field fieldLIZLLL2 = C02ZK.LIZLLL(LaunchActivityItem.class, "mInfo");
                    fieldLIZLLL.setAccessible(true);
                    fieldLIZLLL2.setAccessible(true);
                    Intent intent2 = (Intent) fieldLIZLLL.get(clientTransactionItem);
                    intent2.setExtrasClassLoader(C446270HVe.class.getClassLoader());
                    intent2.toString();
                    return new C446290HVg(3, intent2);
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.ut.ActivityThreadUtils", "prac", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("ActivityThreadUtils", "error when processActivity ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static C446290HVg LIZ(Method method, Object[] objArr) {
        try {
            if (TextUtils.equals(method.getName(), "handleMessage")) {
                Message message = (Message) objArr[0];
                int i = message.what;
                if (i != 100) {
                    if (i != 121) {
                        if (i != 159) {
                            switch (i) {
                                case 113:
                                    break;
                                case 114:
                                    break;
                                case 115:
                                    break;
                                default:
                                    String.format("handleMessage:%s", Integer.valueOf(i));
                                    break;
                            }
                            return LIZLLL(message);
                        }
                        try {
                            Method methodLJIIIIZZ = C02ZK.LJIIIIZZ(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]);
                            methodLJIIIIZZ.setAccessible(true);
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJIIIIZZ, message.obj, new Object[0]) instanceof ResumeActivityItem) {
                                return LIZIZ(message);
                            }
                            return null;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.us.eng1.ut.ActivityThreadUtils", "parseLaunchComponent", "java/lang/Throwable", ProfileManager.VERSION);
                            C463080Hz5.LIZJ("ActivityThreadUtils", "handleMessage:error when parse EXECUTE_TRANSACTION ", th);
                            return null;
                        }
                    }
                    return LIZLLL(message);
                }
                return LIZIZ(message);
            }
            return null;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.us.eng1.ut.ActivityThreadUtils", "parseLaunchComponent", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LIZJ("ActivityThreadUtils", "error when handleMessage ", th2);
            return null;
        }
    }
}
