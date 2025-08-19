package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.Reference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0H8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440330H8i {
    public static Application LIZ;

    public static void LIZ(Context context) {
        try {
            LIZ = (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(context.getApplicationInfo().className).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.nou", "crea1app2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJFF(Context context) throws NoSuchMethodException, SecurityException {
        Application application = LIZ;
        if (application != null) {
            try {
                Method declaredMethod = Application.class.getDeclaredMethod("attach", Context.class);
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, application, new Object[]{context});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.nou", "strea1app2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LIZ.onCreate();
        }
    }

    public static void LIZJ(Context context) {
        if (ApplicationHolder.getApplication() == null && context != null && context.getApplicationContext() != null && context.getApplicationInfo() != null && TextUtils.equals(Application.class.getName(), context.getApplicationInfo().className)) {
            Application application = (Application) context.getApplicationContext();
            try {
                LIZ(context);
                LJ(application, application, LIZ);
                LJFF(application.getBaseContext());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.nou", "pat2nou1app2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static Object LIZIZ(Context context, Class<?> cls) {
        if (cls == null) {
            try {
                cls = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spl.nou", "gacth", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        Method method = cls.getMethod("currentActivityThread", new Class[0]);
        method.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null && context != null) {
            Field field = context.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(context);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        }
        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }

    public static void LJ(Context context, Application application, Application application2) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Object objLIZIZ = LIZIZ(context, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            Application application3 = (Application) declaredField.get(objLIZIZ);
            if (application2 != null) {
                if (application3 == application) {
                    declaredField.set(objLIZIZ, application2);
                }
                Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mAllApplications");
                declaredField2.setAccessible(true);
                List list = (List) declaredField2.get(objLIZIZ);
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i) == application) {
                        list.set(i, application2);
                    }
                }
            }
            LIZLLL(application, application2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, objLIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spl.nou", "reprea1app2", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IllegalStateException(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.reflect.Field] */
    public static void LIZLLL(Application application, Application application2, Class cls, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Field field;
        String declaredField = ProfileManager.VERSION;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.LoadedApk");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.nou", "reploa2apkapp2", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread$PackageInfo");
        }
        Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mApplication");
        declaredField2.setAccessible(true);
        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mResDir").setAccessible(true);
        try {
            declaredField = Application.class.getDeclaredField("mLoadedApk");
            field = declaredField;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spl.nou", "reploa2apkapp2", "java/lang/NoSuchFieldException", declaredField);
            field = null;
        }
        String[] strArr = {"mPackages", "mResourcePackages"};
        int i = 0;
        do {
            Field declaredField3 = cls.getDeclaredField(strArr[i]);
            declaredField3.setAccessible(true);
            Iterator it = ((Map) declaredField3.get(obj)).entrySet().iterator();
            while (it.hasNext()) {
                Object obj2 = ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (obj2 != null && declaredField2.get(obj2) == application && application2 != null) {
                    declaredField2.set(obj2, application2);
                    if (field != null) {
                        field.set(application2, obj2);
                    }
                }
            }
            i++;
        } while (i < 2);
    }
}
