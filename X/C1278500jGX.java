package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.concurrent.FutureTask;

/* renamed from: X.0jGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278500jGX {
    public static volatile Field LIZ;
    public static volatile Field LIZIZ;

    public static Object LIZ(Object obj) {
        try {
            if (LIZ == null) {
                synchronized (C1278500jGX.class) {
                    if (LIZ == null) {
                        LIZ = obj.getClass().getDeclaredField("callable");
                        LIZ.setAccessible(true);
                    }
                }
            }
            return LIZ.get(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.ThreadPoolUtils", "getFutureTaskFieldValue", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static boolean LIZLLL(Class cls) {
        String name = cls.getName();
        if (!"java.lang.Integer".equals(name) && !"java.lang.Boolean".equals(name) && !"java.lang.Long".equals(name) && !"java.lang.Float".equals(name) && !"java.lang.Double".equals(name) && !"java.lang.String".equals(name) && !"sun.misc.Unsafe".equals(name) && !"bolts.TaskCompletionSource".equals(name) && !"java.util.ArrayList".equals(name) && !name.contains("android.os.Handler") && !name.contains("com.bytedance.common.utility.collection.WeakHandler") && !name.contains("java.util.concurrent.Executors$RunnableAdapter") && !name.contains("bolts.Task") && !cls.isPrimitive()) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    String className = stackTraceElement.getClassName();
                    if (!className.contains("libcore.io") && !className.contains("java.io") && !className.contains("android.database.sqlite") && !className.contains("android.database.AbstractCursor") && !className.contains("dalvik.system") && !className.contains("android.os") && !className.contains("com.ss.android.ugc.conan") && !className.contains("com.lody.whale")) {
                        String methodName = stackTraceElement.getMethodName();
                        if (!methodName.equals("getThreadStackTrace") && !methodName.equals("getStackTrace")) {
                            sb.append("\tat ");
                            sb.append(stackTraceElement.getClassName());
                            sb.append(".");
                            sb.append(stackTraceElement.getMethodName());
                            sb.append("(");
                            sb.append(stackTraceElement.getFileName());
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(stackTraceElement.getLineNumber());
                            sb.append(")\n");
                        }
                    }
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static String LIZJ(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object obj2;
        Object objLIZ;
        if ((obj instanceof FutureTask) && (objLIZ = LIZ(obj)) != null) {
            obj = objLIZ;
        }
        if ("java.util.concurrent.Executors$RunnableAdapter".equals(obj.getClass().getName())) {
            try {
                if (LIZIZ == null) {
                    synchronized (C1278500jGX.class) {
                        if (LIZIZ == null) {
                            LIZIZ = obj.getClass().getDeclaredField("task");
                            LIZIZ.setAccessible(true);
                        }
                    }
                }
                obj2 = LIZIZ.get(obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.ThreadPoolUtils", "getRunnableAdapterTaskFieldValue", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                obj2 = null;
            }
            if (obj2 != null) {
                obj = obj2;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!LIZLLL(obj.getClass())) {
            String string = obj.toString();
            int iIndexOf = string.indexOf("@");
            if (iIndexOf > 0) {
                string = string.substring(0, iIndexOf);
            }
            sb.append(string);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object obj3 = field.get(obj);
                if (obj3 != null) {
                    Class<?> cls = obj3.getClass();
                    if (!LIZLLL(cls)) {
                        String name = cls.getName();
                        int iIndexOf2 = name.indexOf("@");
                        if (iIndexOf2 > 0) {
                            name = name.substring(0, iIndexOf2);
                        }
                        sb.append(name);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.thr2.ThreadPoolUtils", "getTaskDesc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return sb.toString().replaceAll("class ", "");
    }
}
