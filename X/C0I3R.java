package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.template.AppWidgetKevaHelper;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetMobUtil$notifyWidgetStatusChanged$1;
import com.bytedance.widget.template.AppWidgetUtils;
import com.google.gson.Gson;
import java.util.HashMap;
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

/* renamed from: X.0I3R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3R {
    public static final C0I3R LIZ = new C0I3R();
    public static boolean LIZIZ;

    public final synchronized Map<String, Integer> LIZJ() {
        boolean z;
        String strLIZIZ = AppWidgetKevaHelper.LIZ().LIZIZ("status_map", "");
        if (strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            Class<?> cls = new HashMap().getClass();
            if (C0I3Y.LIZ == null) {
                C0I3Y.LIZ = new Gson();
            }
            HashMap map = (HashMap) GsonProtectorUtils.fromJson(C0I3Y.LIZ, strLIZIZ, (Class) cls);
            Set<String> setKeySet = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "widgetStatusMap.keys");
            for (String it : setKeySet) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Object obj = map.get(it);
                Intrinsics.checkNotNull(obj);
                map.put(it, Integer.valueOf(((Number) obj).intValue()));
            }
            C0I38.LIZ("AppWidgetMobUtil", Intrinsics.stringPlus("getLocalWidgetStatus() returned: widgetStatusMap = ", map));
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.w.tem.AppWidgetMobUtil", "getLocalWidgetStatus", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get local widget status failed, the exception is ");
                sb.append((Object) thM1869exceptionOrNullimpl.getMessage());
                sb.append('.');
                StringBuilderCache.release(sb);
            }
            return null;
        }
    }

    public static void LJ(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            jSONObject2.put((String) entry.getKey(), ((Number) entry.getValue()).intValue());
        }
        jSONObject.put("status_map", jSONObject2);
        C0I38.LIZIZ(jSONObject, "ug_widget_status");
    }

    public final synchronized void LJIIIZ(Map<String, Integer> map) {
        Object objCreateFailure;
        C0I38.LIZ("AppWidgetMobUtil", Intrinsics.stringPlus("updateLocalWidgetStatus() called with: map = ", map));
        try {
            C0I3M c0i3mLIZ = AppWidgetKevaHelper.LIZ();
            if (C0I3Y.LIZ == null) {
                C0I3Y.LIZ = new Gson();
            }
            String json = GsonProtectorUtils.toJson(C0I3Y.LIZ, map);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(map)");
            c0i3mLIZ.LIZLLL("status_map", json);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.w.tem.AppWidgetMobUtil", "updateLocalWidgetStatus", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public static boolean LIZLLL(AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZIZ = AppWidgetKevaHelper.LIZ().LIZIZ("ug_widget_guide_show_map", "");
        if (strLIZIZ.length() != 0) {
            try {
                Class<?> cls = new HashMap().getClass();
                if (C0I3Y.LIZ == null) {
                    C0I3Y.LIZ = new Gson();
                }
                HashMap map = (HashMap) GsonProtectorUtils.fromJson(C0I3Y.LIZ, strLIZIZ, (Class) cls);
                if (map.containsKey(key.getValue())) {
                    Object obj = map.get(key.getValue());
                    Intrinsics.checkNotNull(obj);
                    if (System.currentTimeMillis() - ((Number) obj).longValue() < 600000) {
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.w.tem.AppWidgetMobUtil", "isInWidgetGuideShowTime", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get local widget status failed, the exception is ");
                    sb.append((Object) thM1869exceptionOrNullimpl.getMessage());
                    sb.append('.');
                    StringBuilderCache.release(sb);
                }
            }
        }
        return false;
    }

    public static void LIZ(C0I3U c0i3u, Bundle bundle) {
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                if (obj instanceof String) {
                    c0i3u.LIZ(str, (String) obj);
                } else if (obj instanceof Integer) {
                    c0i3u.LIZ(str, String.valueOf(((Integer) obj).intValue()));
                } else if (obj instanceof Long) {
                    c0i3u.LIZ(str, String.valueOf(((Long) obj).longValue()));
                } else {
                    if (C0I3Y.LIZ == null) {
                        C0I3Y.LIZ = new Gson();
                    }
                    c0i3u.LIZ(str, GsonProtectorUtils.toJson(C0I3Y.LIZ, obj));
                }
            }
        }
    }

    public static void LIZIZ(Map map, Map map2) throws JSONException {
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("diffWidgetStatusAndMob() called with: curWidgetStatus = ");
        sb.append(map);
        sb.append(", localWidgetStatus = ");
        sb.append(map2);
        sb.append(", triggerType = ");
        sb.append("refresh");
        C0I38.LIZ("AppWidgetMobUtil", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(map, map2)) {
            return;
        }
        HashMap map3 = (HashMap) map;
        for (String str : map3.keySet()) {
            AppWidgetKey appWidgetKeyLIZ = C0I3T.LIZ(str);
            if (appWidgetKeyLIZ != null) {
                AppWidgetUtils.LIZIZ.getValue().getClass();
                AppWidgetUtils.LIZIZ().getClass();
                C0I3A.LIZ(appWidgetKeyLIZ);
            }
            Integer num = (Integer) map3.get(str);
            if (num != null) {
                int iIntValue2 = num.intValue();
                Integer num2 = (Integer) map2.get(str);
                if (num2 == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = num2.intValue();
                }
                int i = iIntValue2 - iIntValue;
                if (i != 0) {
                    C0I3R c0i3r = LIZ;
                    if (i > 0) {
                        int i2 = 1;
                        while (true) {
                            int i3 = i2 + 1;
                            AppWidgetKey appWidgetKeyLIZ2 = C0I3T.LIZ(str);
                            if (appWidgetKeyLIZ2 != null) {
                                Intrinsics.stringPlus("supply mob widget install Event, widget key is ", appWidgetKeyLIZ2.getValue());
                                LJIIIIZZ(c0i3r, appWidgetKeyLIZ2, null, null, 1, "refresh", 6);
                            }
                            if (i2 != i) {
                                i2 = i3;
                            }
                        }
                    } else {
                        do {
                            i++;
                            AppWidgetKey appWidgetKeyLIZ3 = C0I3T.LIZ(str);
                            if (appWidgetKeyLIZ3 != null) {
                                Intrinsics.stringPlus("supply mob widget delete Event, widget key is ", appWidgetKeyLIZ3.getValue());
                                LJI(c0i3r, appWidgetKeyLIZ3, null, null, 1, "refresh", 6);
                            }
                        } while (i < 0);
                    }
                }
            }
        }
    }

    public final void LJFF(AppWidgetKey key, String widgetSource, Bundle extra) {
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
        C0I38.LIZ("AppWidgetMobUtil", StringBuilderCache.release(sb));
        LJI(this, key, widgetSource, extra, 0, null, 24);
        if (!C0I28.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AppWidgetMobUtil$notifyWidgetStatusChanged$1(this, "remove", key, null), 2, null);
        }
        AppWidgetUtils.LIZ().getClass();
        LJ(C0I36.LIZJ());
    }

    public final void LJII(AppWidgetKey key, String widgetSource, Bundle extra) throws JSONException {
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
        C0I38.LIZ("AppWidgetMobUtil", StringBuilderCache.release(sb));
        LJIIIIZZ(this, key, widgetSource, extra, 0, null, 24);
        if (!C0I28.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AppWidgetMobUtil$notifyWidgetStatusChanged$1(this, "show", key, null), 2, null);
        }
        AppWidgetUtils.LIZ().getClass();
        LJ(C0I36.LIZJ());
    }

    public static void LJI(C0I3R c0i3r, AppWidgetKey appWidgetKey, String str, Bundle bundle, int i, String str2, int i2) throws JSONException {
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
        c0i3r.getClass();
        C0I3U c0i3u = new C0I3U();
        c0i3u.LIZ("widget_type", appWidgetKey.getValue());
        c0i3u.LIZ("widget_source", str);
        c0i3u.LIZ("event_type", "remove");
        c0i3u.LIZ("is_fallback", String.valueOf(i));
        c0i3u.LIZ("trigger_type", str2);
        if (!Intrinsics.areEqual(str2, "cold_launch")) {
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        } else {
            jCurrentTimeMillis = 0;
        }
        c0i3u.LIZ("update_time", String.valueOf(jCurrentTimeMillis));
        LIZ(c0i3u, bundle);
        Map<String, String> map = c0i3u.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C0I38.LIZIZ(map, "ug_widget");
    }

    public static void LJIIIIZZ(C0I3R c0i3r, AppWidgetKey appWidgetKey, String str, Bundle bundle, int i, String str2, int i2) throws JSONException {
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
        c0i3r.getClass();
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
        C0I38.LIZIZ(jSONObject, "ug_widget");
    }
}
