package X;

import android.app.ActivityThread;
import android.app.LoadedApk;
import android.app.ResourcesManager;
import android.content.pm.ApplicationInfo;
import android.content.res.CompatibilityInfo;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0HqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457770HqW {
    public static final Constructor<?> LIZ;

    public static String LIZ(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1148310837);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    static {
        try {
            Class cls = Boolean.TYPE;
            Constructor<?> declaredConstructor = LoadedApk.class.getDeclaredConstructor(ActivityThread.class, ApplicationInfo.class, CompatibilityInfo.class, ClassLoader.class, cls, cls, cls);
            LIZ = declaredConstructor;
            declaredConstructor.setAccessible(true);
        } catch (Throwable unused) {
            LIZ = null;
        }
    }

    public static boolean LIZJ() {
        try {
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB == null || !c458800HsB.LJJIIZ || ResourcesManager.getInstance() == null) {
                return false;
            }
            synchronized (ResourcesManager.getInstance()) {
                Object objLIZIZ = C457750HqU.LIZIZ();
                Object objLIZIZ2 = C02TL.LIZIZ(objLIZIZ, "mPackages");
                ArrayMap arrayMap = new ArrayMap(64);
                Iterator it = ((ArrayList) C458010Hqu.LIZIZ().LJI()).iterator();
                while (it.hasNext()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, ((Plugin) it.next()).a, null);
                }
                if (objLIZIZ2 instanceof Map) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll(arrayMap, (Map) objLIZIZ2);
                }
                C02TL.LJ(objLIZIZ, "mPackages", arrayMap);
            }
            return true;
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/load", "LoadedApkFactory expansionMaps Fail.", th);
            return false;
        }
    }

    public static LoadedApk LIZLLL(String str) {
        Map map;
        Object obj;
        try {
            map = (Map) C02TL.LIZIZ(C457750HqU.LIZIZ(), "mPackages");
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/load", "LoadedApkFactory getLoadedApkMap Fail.", th);
            map = null;
        }
        if (map == null || (obj = map.get(str)) == null) {
            return null;
        }
        try {
            return (LoadedApk) ((WeakReference) obj).get();
        } catch (Throwable th2) {
            MiraLogger.LIZIZ("mira/load", "LoadedApkFactory getLoadedApk Fail.", th2);
            return null;
        }
    }

    public static LoadedApk LIZIZ(ApplicationInfo applicationInfo, Object obj) {
        Map map;
        try {
            Constructor<?> constructor = LIZ;
            if (constructor == null) {
                MiraLogger.LIZIZ("mira/load", "LoadedApkFactory createLoadedApk Fail. sLoadedApkConstructor==null !", null);
                return null;
            }
            Boolean bool = Boolean.FALSE;
            LoadedApk loadedApk = (LoadedApk) constructor.newInstance((ActivityThread) C457750HqU.LIZIZ(), applicationInfo, (CompatibilityInfo) obj, null, bool, Boolean.TRUE, bool);
            try {
                map = (Map) C02TL.LIZIZ(C457750HqU.LIZIZ(), "mPackages");
            } catch (Throwable th) {
                MiraLogger.LIZIZ("mira/load", "LoadedApkFactory getLoadedApkMap Fail.", th);
                map = null;
            }
            if (map != null) {
                map.put(LIZ(applicationInfo), new WeakReference(loadedApk));
            }
            return loadedApk;
        } catch (Throwable th2) {
            MiraLogger.LIZIZ("mira/load", "LoadedApkFactory createLoadedApk Fail.", th2);
            return null;
        }
    }
}
