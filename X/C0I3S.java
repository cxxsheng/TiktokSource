package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.util.AppWidgetMobUtil$notifyWidgetStatusChanged$1;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I3S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3S {
    public static final C0I3S LIZ = new C0I3S();
    public static boolean LIZIZ = true;
    public static boolean LIZJ;

    public final synchronized Map<String, Integer> LIZLLL() {
        boolean z;
        String string = AppWidgetKevaHelper.LIZ().getString("status_map", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            HashMap map = (HashMap) GsonUtil.fromJson(string, (Class) new HashMap().getClass());
            Set<String> setKeySet = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String str : setKeySet) {
                Intrinsics.checkNotNull(map);
                Object obj = map.get(str);
                Intrinsics.checkNotNull(obj);
                map.put(str, Integer.valueOf(((Number) obj).intValue()));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLocalWidgetStatus() returned: widgetStatusMap = ");
            sb.append(map);
            C464610I3s.LIZ(4, "AppWidgetMobUtil", StringBuilderCache.release(sb));
            return map;
        } catch (Throwable th) {
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get local widget status failed, the exception is ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                sb2.append('.');
                CrashlyticsWrapper.log(6, "AppWidgetMobUtil", StringBuilderCache.release(sb2));
            }
            return null;
        }
    }

    public static void LJII(AppWidgetKey key) {
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LIZJ) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
            eventMapBuilderNewBuilder.appendParam("update_time", System.currentTimeMillis() / 1000);
            eventMapBuilderNewBuilder.appendParam("is_active", !LIZIZ ? 1 : 0);
            LIZIZ(bundle, eventMapBuilderNewBuilder);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C464610I3s.LIZIZ(mapBuilder, "ug_widget_refresh");
            LIZJ = true;
        }
    }

    public static void LJIIIIZZ(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            jSONObject2.put((String) entry.getKey(), ((Number) entry.getValue()).intValue());
        }
        jSONObject.put("status_map", jSONObject2);
        C464610I3s.LIZIZ(jSONObject, "ug_widget_status");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:4:0x0014, B:6:0x001a, B:8:0x002f, B:7:0x002a), top: B:15:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(com.example.ug.explore.api.widget.AppWidgetKey r5) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.keva.Keva r1 = com.example.ug.explore.api.keva.AppWidgetKevaHelper.LIZ()
            java.lang.String r4 = "ug_widget_guide_show_map"
            java.lang.String r0 = ""
            java.lang.String r1 = r1.getString(r4, r0)
            if (r1 == 0) goto L2a
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L2a
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L52
            r0.<init>()     // Catch: java.lang.Throwable -> L52
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L52
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L52
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L52
            goto L2f
        L2a:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L52
            r0.<init>()     // Catch: java.lang.Throwable -> L52
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L52
            java.lang.String r3 = r5.getValue()     // Catch: java.lang.Throwable -> L52
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L52
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L52
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L52
            com.bytedance.keva.Keva r1 = com.example.ug.explore.api.keva.AppWidgetKevaHelper.LIZ()     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r0)     // Catch: java.lang.Throwable -> L52
            r1.storeString(r4, r0)     // Catch: java.lang.Throwable -> L52
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L52
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L52
            goto L5a
        L52:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L5a:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto L7f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get local widget status failed, the exception is "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            r0 = 46
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 6
            java.lang.String r0 = "AppWidgetMobUtil"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I3S.LJIL(com.example.ug.explore.api.widget.AppWidgetKey):void");
    }

    public final synchronized void LJJ(Map<String, Integer> map) {
        Object objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLocalWidgetStatus() called with: map = ");
        sb.append(map);
        C464610I3s.LIZ(4, "AppWidgetMobUtil", StringBuilderCache.release(sb));
        try {
            AppWidgetKevaHelper.LIZ().storeString("status_map", GsonUtil.toJson(map));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            CrashlyticsWrapper.log(6, "AppWidgetMobUtil", "update local widget status failed.");
        }
    }

    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [long] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static boolean LJ(AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = AppWidgetKevaHelper.LIZ().getString("ug_widget_guide_show_map", "");
        boolean z = false;
        z = false;
        ?? CurrentTimeMillis = 0;
        z = false;
        if (string != null && string.length() != 0) {
            try {
                HashMap map = (HashMap) GsonUtil.fromJson(string, (Class) new HashMap().getClass());
                if (map.containsKey(key.getValue())) {
                    Object obj = map.get(key.getValue());
                    Intrinsics.checkNotNull(obj);
                    CurrentTimeMillis = System.currentTimeMillis() - ((Number) obj).longValue();
                    if (CurrentTimeMillis < 600000) {
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                z = CurrentTimeMillis;
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get local widget status failed, the exception is ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    sb.append('.');
                    CrashlyticsWrapper.log(6, "AppWidgetMobUtil", StringBuilderCache.release(sb));
                    z = CurrentTimeMillis;
                }
            }
        }
        return z;
    }

    public static void LIZIZ(Bundle bundle, EventMapBuilder eventMapBuilder) {
        for (String str : bundle.keySet()) {
            eventMapBuilder.appendParam(str, bundle.get(str));
        }
    }

    public static void LJI(AppWidgetKey key, String gdLabel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("gd_label", "desktop_" + key.getValue() + '_' + gdLabel);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("launch_log", eventMapBuilderNewBuilder.builder(), "com.example.ug.explore.api.util.AppWidgetMobUtil", "com.example.ug.explore.api.util.AppWidgetMobUtil", "mobLaunchLog", "(Lcom/example/ug/explore/api/widget/AppWidgetKey;Ljava/lang/String;)V", "0");
    }

    public final synchronized void LJFF(String triggerType, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Map<String, Integer> mapLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAppWidgetStatus() called with: map = ");
        sb.append(map);
        sb.append(", triggerType = ");
        sb.append(triggerType);
        sb.append(", localWidgetStatus = ");
        sb.append(mapLIZLLL);
        C464610I3s.LIZ(4, "AppWidgetMobUtil", StringBuilderCache.release(sb));
        Collection collectionValues = ((HashMap) map).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Number) it.next()).intValue() != 0) {
                    if (Intrinsics.areEqual(triggerType, "cold_launch") || !Intrinsics.areEqual(map, mapLIZLLL)) {
                        LJIIIIZZ(map);
                    }
                }
            }
        }
        if (mapLIZLLL != null && !mapLIZLLL.isEmpty()) {
            LIZJ(triggerType, map, mapLIZLLL);
            LJJ(map);
        } else {
            LJJ(map);
        }
    }

    public static void LJIIJJI(AppWidgetKey key, String popType, Bundle extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
        eventMapBuilderNewBuilder.appendParam("pop_type", popType);
        LIZIZ(extra, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "widget_auth_show");
    }

    public static void LJIILIIL(AppWidgetKey key, String str, Bundle extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("click_target", str);
        LIZIZ(extra, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "ug_widget_click");
    }

    public static void LJIJJLI(AppWidgetKey key, String eventType, double d) {
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam("complete_ratio", Double.valueOf(d));
        LIZIZ(bundle, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "widget_guide_floating_window");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (r2.equals("default") == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r2.equals("auto_add") == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r2.equals("auth_pop") == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.example.ug.explore.api.widget.AppWidgetKey r5, boolean r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "addWidgetType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r4 = "auto_add"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            java.lang.String r3 = "guide_pop"
            if (r0 == 0) goto L52
            boolean r0 = LJ(r5)
            if (r0 == 0) goto L52
            r2 = r3
        L1b:
            int r0 = r2.hashCode()
            java.lang.String r1 = "auth_pop"
            switch(r0) {
                case -2076098930: goto L4b;
                case 1432595258: goto L44;
                case 1439045137: goto L3d;
                case 1544803905: goto L34;
                default: goto L24;
            }
        L24:
            if (r6 != 0) goto L27
            r1 = r4
        L27:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r0 == 0) goto L54
            boolean r0 = LJ(r5)
            if (r0 == 0) goto L54
            return r3
        L34:
            java.lang.String r0 = "default"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L55
            goto L24
        L3d:
            boolean r0 = r2.equals(r4)
            if (r0 != 0) goto L55
            goto L24
        L44:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L55
            goto L24
        L4b:
            boolean r0 = r2.equals(r3)
            if (r0 == 0) goto L24
            return r2
        L52:
            r2 = r7
            goto L1b
        L54:
            return r1
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I3S.LIZ(com.example.ug.explore.api.widget.AppWidgetKey, boolean, java.lang.String):java.lang.String");
    }

    public final void LJIILL(AppWidgetKey key, String widgetSource, Bundle extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobWidgetDeleted() called with: key = ");
        sb.append(key);
        sb.append(", widgetSource = ");
        sb.append(widgetSource);
        sb.append(", extra = ");
        sb.append(extra);
        C464610I3s.LIZ(4, "AppWidgetMobUtil", StringBuilderCache.release(sb));
        LJIILLIIL(this, key, widgetSource, extra, 0, null, 24);
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AppWidgetMobUtil$notifyWidgetStatusChanged$1("remove", key, null), 2, null);
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        LJIIIIZZ(InstallStatusUtil.LJII());
    }

    public final void LJIJI(AppWidgetKey key, String widgetSource, Bundle extra) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(widgetSource, "widgetSource");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobWidgetInstalled() called with: key = ");
        sb.append(key);
        sb.append(", widgetSource = ");
        sb.append(widgetSource);
        sb.append(", extra = ");
        sb.append(extra);
        C464610I3s.LIZ(4, "AppWidgetMobUtil", StringBuilderCache.release(sb));
        LJIJJ(this, key, widgetSource, extra, 0, null, 24);
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AppWidgetMobUtil$notifyWidgetStatusChanged$1("show", key, null), 2, null);
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        LJIIIIZZ(InstallStatusUtil.LJII());
    }

    public static void LIZJ(String str, Map map, Map map2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("diffWidgetStatusAndMob() called with: curWidgetStatus = ");
        sb.append(map);
        sb.append(", localWidgetStatus = ");
        sb.append(map2);
        sb.append(", triggerType = ");
        sb.append(str);
        int i = 4;
        C464610I3s.LIZ(4, "AppWidgetMobUtil", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(map, map2)) {
            return;
        }
        HashMap map3 = (HashMap) map;
        for (String str2 : map3.keySet()) {
            AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(str2);
            int iIntValue = 0;
            if (appWidgetKeyLIZIZ != null) {
                AppWidgetUtils.LIZ.getRomStatus().getClass();
                if (RomStatusUtil.LIZLLL(appWidgetKeyLIZIZ)) {
                }
            }
            Integer num = (Integer) map3.get(str2);
            if (num != null) {
                int iIntValue2 = num.intValue();
                Integer num2 = (Integer) map2.get(str2);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                }
                int i2 = iIntValue2 - iIntValue;
                if (i2 != 0) {
                    C0I3S c0i3s = LIZ;
                    if (i2 > 0) {
                        int i3 = 1;
                        while (true) {
                            AppWidgetKey appWidgetKeyLIZIZ2 = C1117860f5R.LIZIZ(str2);
                            if (appWidgetKeyLIZIZ2 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("supply mob widget install Event, widget key is ");
                                sb2.append(appWidgetKeyLIZIZ2.getValue());
                                CrashlyticsWrapper.log(i, "AppWidgetMobUtil", StringBuilderCache.release(sb2));
                                LJIJJ(c0i3s, appWidgetKeyLIZIZ2, null, null, 1, str, 6);
                            }
                            if (i3 == i2) {
                                break;
                            }
                            i3++;
                            i = 4;
                        }
                    } else {
                        do {
                            AppWidgetKey appWidgetKeyLIZIZ3 = C1117860f5R.LIZIZ(str2);
                            if (appWidgetKeyLIZIZ3 != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("supply mob widget delete Event, widget key is ");
                                sb3.append(appWidgetKeyLIZIZ3.getValue());
                                CrashlyticsWrapper.log(4, "AppWidgetMobUtil", StringBuilderCache.release(sb3));
                                LJIILLIIL(c0i3s, appWidgetKeyLIZIZ3, null, null, 1, str, 6);
                            }
                            i2++;
                        } while (i2 < 0);
                    }
                    i = 4;
                }
            }
        }
    }

    public static void LJIJ(AppWidgetKey key, String loadType, int i, Bundle extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
        eventMapBuilderNewBuilder.appendParam("show_type", i);
        eventMapBuilderNewBuilder.appendParam("load_type", loadType);
        LIZIZ(extra, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "ug_widget_guide_show");
    }

    public static void LJIIIZ(AppWidgetKey key, String popType, String clickTarget, Bundle extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
        eventMapBuilderNewBuilder.appendParam("pop_type", popType);
        eventMapBuilderNewBuilder.appendParam("click_target", clickTarget);
        LIZIZ(extra, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "widget_auth_click");
    }

    public static void LJIIZILJ(int i, Bundle extra, AppWidgetKey key, String loadType, String clickTarget) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", key.getValue());
        eventMapBuilderNewBuilder.appendParam("show_type", i);
        eventMapBuilderNewBuilder.appendParam("load_type", loadType);
        eventMapBuilderNewBuilder.appendParam("click_target", clickTarget);
        LIZIZ(extra, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "ug_widget_guide_click");
    }

    public static void LJIILLIIL(C0I3S c0i3s, AppWidgetKey appWidgetKey, String str, Bundle bundle, int i, String str2, int i2) {
        long jCurrentTimeMillis;
        if ((i2 & 2) != 0) {
            str = "default";
        }
        if ((i2 & 4) != 0) {
            bundle = new Bundle();
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            str2 = "user_operation";
        }
        c0i3s.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", appWidgetKey.getValue());
        eventMapBuilderNewBuilder.appendParam("widget_source", str);
        eventMapBuilderNewBuilder.appendParam("event_type", "remove");
        eventMapBuilderNewBuilder.appendParam("is_fallback", i);
        eventMapBuilderNewBuilder.appendParam("trigger_type", str2);
        if (!Intrinsics.areEqual(str2, "cold_launch")) {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        } else {
            jCurrentTimeMillis = 0;
        }
        eventMapBuilderNewBuilder.appendParam("update_time", jCurrentTimeMillis);
        LIZIZ(bundle, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C464610I3s.LIZIZ(mapBuilder, "ug_widget");
    }

    public static void LJIJJ(C0I3S c0i3s, AppWidgetKey appWidgetKey, String str, Bundle bundle, int i, String str2, int i2) throws JSONException {
        long jCurrentTimeMillis;
        if ((i2 & 2) != 0) {
            str = "default";
        }
        if ((i2 & 4) != 0) {
            bundle = new Bundle();
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            str2 = "user_operation";
        }
        c0i3s.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("widget_type", appWidgetKey.getValue());
        jSONObject.put("widget_source", str);
        jSONObject.put("event_type", "show");
        jSONObject.put("is_fallback", i);
        jSONObject.put("trigger_type", str2);
        if (!Intrinsics.areEqual(str2, "cold_launch")) {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        } else {
            jCurrentTimeMillis = 0;
        }
        jSONObject.put("update_time", jCurrentTimeMillis);
        for (String str3 : bundle.keySet()) {
            jSONObject.put(str3, bundle.get(str3));
        }
        C464610I3s.LIZIZ(jSONObject, "ug_widget");
    }
}
