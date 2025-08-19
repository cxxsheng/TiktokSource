package X;

import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250910iY2 {
    public static final /* synthetic */ int LIZ = 0;

    public static C1250920iY3 LIZ() {
        try {
            AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(47);
            MessageQueue queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
            if (queue != null) {
                for (Message message = (Message) LIZJ(queue, "mMessages"); message != null; message = (Message) LIZJ(message, "next")) {
                    if (((Boolean) aFLambdaS385S0000000_27.invoke(message)).booleanValue()) {
                        return LJ(message);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.pre1.ut.CJLaunchInfoUtils", "getColdLaunchInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Object LIZLLL(Message message) {
        if (message != null) {
            Object obj = message.obj;
            Intrinsics.checkNotNullExpressionValue(obj, "obj");
            List list = (List) C1250890iY0.LIZJ(obj, "mActivityCallbacks");
            if (list != null) {
                for (Object obj2 : list) {
                    if (Intrinsics.areEqual("android.app.servertransaction.LaunchActivityItem", obj2.getClass().getName())) {
                        return obj2;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static C1250920iY3 LJ(Message message) {
        String str = null;
        if (Build.VERSION.SDK_INT >= 28) {
            Object objLIZLLL = LIZLLL(message);
            if (objLIZLLL == null) {
                return null;
            }
            String str2 = (String) LIZJ(objLIZLLL, "mReferrer");
            ActivityInfo activityInfo = (ActivityInfo) LIZJ(objLIZLLL, "mInfo");
            if (activityInfo != null) {
                str = activityInfo.name;
            }
            return new C1250920iY3(str, str2);
        }
        Object obj = message.obj;
        Intrinsics.checkNotNull(obj);
        String str3 = (String) LIZJ(obj, "referrer");
        ActivityInfo activityInfo2 = (ActivityInfo) LIZJ(obj, "activityInfo");
        if (activityInfo2 != null) {
            str = activityInfo2.name;
        }
        return new C1250920iY3(str, str3);
    }

    public static Object LIZJ(Object obj, String str) {
        try {
            Field fieldLIZIZ = LIZIZ(obj.getClass(), str);
            if (fieldLIZIZ != null) {
                fieldLIZIZ.setAccessible(true);
                return fieldLIZIZ.get(obj);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.pre1.ut.CJLaunchInfoUtils", "getFieldValueRecursion", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Field LIZIZ(Class cls, String str) {
        Field field = null;
        while (cls != null && !Intrinsics.areEqual(cls.getName(), Object.class.getName())) {
            try {
                field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.pre1.ut.CJLaunchInfoUtils", "gfie", "java/lang/Exception", ProfileManager.VERSION);
                field = null;
            }
            if (field != null) {
                break;
            }
            cls = cls.getSuperclass();
        }
        return field;
    }
}
