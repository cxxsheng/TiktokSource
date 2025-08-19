package X;

import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0I36, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I36 {
    public static final C0I36 LIZ = new C0I36();

    public static String LIZ(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(940573961);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static Map LIZJ() {
        Context applicationContext;
        String value;
        String packageName;
        String packageName2;
        Application application = C0I37.LIZ;
        if (application == null) {
            applicationContext = null;
        } else {
            applicationContext = application.getApplicationContext();
        }
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(applicationContext);
        ArrayList arrayList = new ArrayList();
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                if (applicationContext == null) {
                    packageName2 = null;
                } else {
                    packageName2 = applicationContext.getPackageName();
                }
                arrayList.addAll(appWidgetManager.getInstalledProvidersForPackage(packageName2, null));
            } else {
                List<AppWidgetProviderInfo> installedProviders = appWidgetManager.getInstalledProviders();
                Intrinsics.checkNotNullExpressionValue(installedProviders, "appWidgetManager.installedProviders");
                for (AppWidgetProviderInfo appWidgetProviderInfo : installedProviders) {
                    String strLIZ = LIZ(appWidgetProviderInfo.provider);
                    if (applicationContext == null) {
                        packageName = null;
                    } else {
                        packageName = applicationContext.getPackageName();
                    }
                    if (Intrinsics.areEqual(strLIZ, packageName)) {
                        arrayList.add(appWidgetProviderInfo);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.w.tem.InstallStatusUtil", "getWidgetStatus", "java/lang/Exception", ProfileManager.VERSION);
            Intrinsics.stringPlus("get appwidget list failed, message: ", e.getMessage());
        }
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AppWidgetProviderInfo appWidgetProviderInfo2 = (AppWidgetProviderInfo) it.next();
            String className = appWidgetProviderInfo2.provider.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "it.provider.className");
            String strSubstring = className.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) className, ".", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            AppWidgetKey appWidgetKey = (AppWidgetKey) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ShoppingIconWidgetProvider", AppWidgetKey.DESKTOP_ICON_SHOPPING)).get(strSubstring);
            if (appWidgetKey == null) {
                value = null;
            } else {
                value = appWidgetKey.getValue();
            }
            if (value != null) {
                int length = appWidgetManager.getAppWidgetIds(appWidgetProviderInfo2.provider).length;
                Integer num = (Integer) map.get(value);
                if (num == null) {
                    num = 0;
                }
                map.put(value, Integer.valueOf(length + num.intValue()));
            }
        }
        return map;
    }

    public static int[] LIZIZ(Context context, AppWidgetKey key) {
        ComponentName componentName;
        Intrinsics.checkNotNullParameter(key, "key");
        if (context == null) {
            return new int[0];
        }
        AppWidgetUtils.LIZIZ().getClass();
        Class clsLIZJ = C0I3A.LIZJ(key);
        if (clsLIZJ == null) {
            componentName = null;
        } else {
            componentName = new ComponentName(context, (Class<?>) clsLIZJ);
        }
        try {
            int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(componentName);
            Intrinsics.checkNotNullExpressionValue(appWidgetIds, "{\n            AppWidgetM…(componentName)\n        }");
            return appWidgetIds;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.w.tem.InstallStatusUtil", "gappwidids", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return new int[0];
        }
    }
}
