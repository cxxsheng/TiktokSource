package X;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440450H8u implements Application.ActivityLifecycleCallbacks {
    public static final C440450H8u a = new C440450H8u();
    public static volatile CopyOnWriteArrayList<InterfaceC440460H8v> b = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final ArrayList<String> d = new ArrayList<>();
    public static WeakReference<Activity> e;

    public static List LIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(1);
        }
        Object[] objArr = {1};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1672733846);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    static {
        Context applicationContext;
        Application application;
        Object systemService;
        String string;
        ActivityManager activityManager = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        } else {
            applicationContext = null;
        }
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        } else {
            application = null;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.ArrayMap<*, *>");
            ArrayMap arrayMap = (ArrayMap) obj;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread$ActivityClientRecord");
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField("stopped");
            declaredField2.setAccessible(true);
            Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField("activity");
            declaredField3.setAccessible(true);
            if (application == null) {
                systemService = null;
            } else {
                systemService = application.getSystemService("activity");
            }
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            }
            int size = arrayMap.size();
            for (int i = 0; i < size; i++) {
                Object activityObject = arrayMap.valueAt(i);
                Object obj2 = declaredField2.get(activityObject);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                if (!((Boolean) obj2).booleanValue()) {
                    Object obj3 = declaredField3.get(activityObject);
                    if (obj3 != null && (string = obj3.toString()) != null) {
                        ArrayList<String> arrayList = d;
                        if (!arrayList.contains(string)) {
                            arrayList.add(string);
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(activityObject, "activityObject");
                    LIZIZ(declaredField3, activityObject, activityManager);
                }
            }
            c.set(d.isEmpty());
            if (application != null) {
                application.registerActivityLifecycleCallbacks(a);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.ut.ActivityLifecycleMonitor", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Activity activity2;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference2 = e;
        if (weakReference2 != null) {
            activity2 = weakReference2.get();
        } else {
            activity2 = null;
        }
        if (Intrinsics.areEqual(activity2, activity) && (weakReference = e) != null) {
            weakReference.clear();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = e;
        if (weakReference != null) {
            weakReference.clear();
        }
        e = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (c.get()) {
            Iterator<InterfaceC440460H8v> it = b.iterator();
            while (it.hasNext()) {
                it.next().onAppForeground();
            }
        }
        ArrayList<String> arrayList = d;
        if (!arrayList.contains(activity.toString())) {
            arrayList.add(activity.toString());
            c.set(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList<String> arrayList = d;
        if (arrayList.contains(activity.toString())) {
            arrayList.remove(activity.toString());
            if (arrayList.size() == 0) {
                c.set(true);
                Iterator<InterfaceC440460H8v> it = b.iterator();
                while (it.hasNext()) {
                    it.next().onAppBackground();
                }
            }
        }
    }

    public static void LIZIZ(Field field, Object obj, ActivityManager activityManager) {
        Activity activity;
        List listLIZ;
        ComponentName componentName;
        WeakReference<Activity> weakReference = e;
        ComponentName componentName2 = null;
        if (weakReference != null && weakReference.get() != null) {
            return;
        }
        try {
            Object obj2 = field.get(obj);
            if (obj2 instanceof Activity) {
                activity = (Activity) obj2;
            } else {
                activity = null;
            }
            if (activityManager != null && (listLIZ = LIZ(activityManager)) != null && !listLIZ.isEmpty() && (componentName = ((ActivityManager.RunningTaskInfo) listLIZ.get(0)).topActivity) != null) {
                if (activity != null) {
                    componentName2 = activity.getComponentName();
                }
                if (Intrinsics.areEqual(componentName, componentName2)) {
                    e = new WeakReference<>(activity);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.ut.ActivityLifecycleMonitor", "tryGetCurrentActivity", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
