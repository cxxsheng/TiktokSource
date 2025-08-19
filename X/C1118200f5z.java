package X;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.search.api.appwidget.mob.SearchWidgetMobEvent;
import com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithHotspotProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.DySearchWidgetWordWithToolsProvider2;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithHotspotProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider;
import com.ss.android.ugc.aweme.search.widget.appwidget.SearchWidgetWordWithToolsProvider2;
import com.ss.android.ugc.aweme.search.widget.miuiwidget.core.SearchMiuiWidgetProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118200f5z {
    public static String LIZ = "manual";

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Class<?> LIZ(Class<?> delegateProvider) {
        T t2;
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (Intrinsics.areEqual(delegateProvider, DySearchWidgetWordWithHotspotProvider.class)) {
                t2 = SearchWidgetWordWithHotspotProvider.class;
            } else if (Intrinsics.areEqual(delegateProvider, DySearchWidgetWordWithToolsProvider.class)) {
                t2 = SearchWidgetWordWithToolsProvider.class;
            } else if (Intrinsics.areEqual(delegateProvider, DySearchWidgetWordWithToolsProvider2.class)) {
                t2 = SearchWidgetWordWithToolsProvider2.class;
            } else if (Intrinsics.areEqual(delegateProvider, SearchMiuiWidgetProvider.class)) {
                t2 = SearchMiuiWidgetProvider.class;
            } else {
                t2 = SearchWidgetWordWithHotspotProvider.class;
            }
            callResult.value = t2;
        }
        return (Class) callScope.getCallResult().value;
    }

    @JvmStatic
    public static final void LIZJ(Context context, Class<?> providerClass) {
        long j;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providerClass, "providerClass");
        C1118380f6H c1118380f6H = C1118380f6H.LJFF;
        c1118380f6H.getClass();
        if (AppMonitor.INSTANCE.getForegroundActivityCount() > 0 || ((weakReference = c1118380f6H.LIZ) != null && weakReference.get() != null)) {
            j = C227000nR.LIZ;
        } else {
            j = C226900nQ.LIZ;
        }
        Class<?> clsLIZ = LIZ(providerClass);
        ComponentName componentName = new ComponentName(context, clsLIZ);
        SearchWidgetKevaHelper.LIZ().storeLong(clsLIZ.getName(), j);
        int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(componentName);
        if (appWidgetIds != null) {
            String name = clsLIZ.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C0I7O.LIZ(j, context, name, appWidgetIds);
        }
    }

    public static void LIZIZ(Context context, Intent it, String str, String str2) {
        Bundle appWidgetOptions;
        String string;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle extras = it.getExtras();
        if (extras != null) {
            String str3 = LIZ;
            String str4 = "page_button";
            if (!Intrinsics.areEqual(str3, "page_button")) {
                str4 = "permission";
                if (!Intrinsics.areEqual(str3, "permission")) {
                    str4 = "manual";
                }
            }
            int[] intArray = extras.getIntArray("appWidgetIds");
            if (intArray != null) {
                for (int i : intArray) {
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                    if (appWidgetManager != null && (appWidgetOptions = appWidgetManager.getAppWidgetOptions(i)) != null && ((string = appWidgetOptions.getString("addWidgetType")) == null || string.length() == 0)) {
                        appWidgetOptions.putString("addWidgetType", str4);
                        if (Intrinsics.areEqual(SearchWidgetKevaHelper.LIZ().getString(String.valueOf(i), "0"), "0")) {
                            AppWidgetManager appWidgetManager2 = AppWidgetManager.getInstance(context);
                            if (appWidgetManager2 != null) {
                                appWidgetManager2.updateAppWidgetOptions(i, appWidgetOptions);
                            }
                            SearchWidgetKevaHelper.LIZ().storeString(String.valueOf(i), str4);
                            LIZ = "manual";
                            SearchWidgetMobEvent searchWidgetMobEvent = new SearchWidgetMobEvent();
                            searchWidgetMobEvent.appendCustomParams("event_type", "search_widget_create");
                            searchWidgetMobEvent.appendCustomParams("widget_type", str);
                            searchWidgetMobEvent.appendCustomParams("widget_tool_type", str2);
                            searchWidgetMobEvent.appendCustomParams("add_widget_type", str4);
                            searchWidgetMobEvent.post();
                        } else {
                            AppWidgetManager appWidgetManager3 = AppWidgetManager.getInstance(context);
                            if (appWidgetManager3 != null) {
                                appWidgetManager3.updateAppWidgetOptions(i, appWidgetOptions);
                            }
                            SearchWidgetKevaHelper.LIZ().storeString(String.valueOf(i), str4);
                            LIZ = "manual";
                        }
                        LIZJ(context, C1118200f5z.class);
                    }
                }
            }
        }
    }
}
