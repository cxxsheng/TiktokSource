package X;

import O.O;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20473214x5 extends EmptyLifecycleCallback {
    public static long a;
    public static boolean b;
    public static final C20473214x5 c;

    static {
        C20473214x5 c20473214x5 = new C20473214x5();
        c = c20473214x5;
        b = true;
        LifecycleSDK.registerAppLifecycleCallback(c20473214x5);
    }

    public static void LJJ() {
        String pref = SharePrefHelper.getInstance().getPref("general_silent_time_token", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doSilentTimerRequest，request failed and read from cache ");
        pref.toString();
        sb.append(pref);
        LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
        if (pref.length() > 0) {
            for (String str : StringsKt__StringsKt.split$default((CharSequence) pref, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                InterfaceC20473014x3 interfaceC20473014x3 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
                if (interfaceC20473014x3 != null) {
                    interfaceC20473014x3.LIZIZ("silent", str, null, null);
                }
            }
        }
    }

    public final synchronized void LJIJ(String str) {
        try {
            LuckyDogLogger.i("LuckyTimerNetworkManager", O.C("clearCacheIncTime, taskKey = ", str, ", jsonKey = cache_count_interval"));
            String str2 = SharePrefHelper.getInstance().getPref(O.C("lucky_cache_count_", str), "");
            Intrinsics.checkExpressionValueIsNotNull(str2, "str");
            if (str2.length() > 0) {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.length() != 0) {
                    jSONObject.remove("cache_count_interval");
                    SharePrefHelper.getInstance().setPref(O.C("lucky_cache_count_", str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } else {
                LuckyDogLogger.i("LuckyTimerNetworkManager", "clearCacheIncTime str is Empty");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager", "clearCacheInfo", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyTimerNetworkManager", e.getMessage());
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        super.onEnterForeground(activity);
        if (b) {
            b = false;
            a = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - a;
        a = jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterForeground, intervalHot = ");
        sb.append(j);
        LuckyDogLogger.d("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
        if (j <= SharePrefHelper.getInstance().getPref("silent_timing_request_interval_ts", 3600) * 1000 || !C20475814xV.LIZ()) {
            return;
        }
        LuckyDogApiConfigManager.INSTANCE.execute(RunnableC20472914x2.a);
    }

    public static JSONArray LJIJJ(String str, String str2) {
        boolean z;
        JSONArray jSONArrayOptJSONArray = null;
        try {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "getCacheIncTime, taskKey = " + str + ", jsonKey = " + str2);
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
            StringBuilder sb = new StringBuilder("lucky_cache_count_");
            sb.append(str);
            String str3 = sharePrefHelper.getPref(sb.toString(), "");
            Intrinsics.checkExpressionValueIsNotNull(str3, "str");
            if (str3.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str3);
            if (jSONObject.length() == 0) {
                return null;
            }
            jSONArrayOptJSONArray = jSONObject.optJSONArray(str2);
            return jSONArrayOptJSONArray;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager", "gcai", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyTimerNetworkManager", "getCacheIncTime error: " + e);
            return jSONArrayOptJSONArray;
        }
    }

    public final synchronized void LJJIIJ(String str, JSONArray jSONArray, String str2) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCacheIncTime, taskKey = ");
            sb.append(str);
            sb.append(", countInfo = ");
            sb.append(jSONArray);
            sb.append(", jsonKey = ");
            sb.append(str2);
            LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lucky_cache_count_");
            sb2.append(str);
            String str3 = sharePrefHelper.getPref(StringBuilderCache.release(sb2), "");
            Intrinsics.checkExpressionValueIsNotNull(str3, "str");
            if (str3.length() > 0) {
                JSONObject jSONObject = new JSONObject(str3);
                if (jSONObject.length() != 0) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str2);
                    JSONArray jSONArray2 = new JSONArray();
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            jSONArray2.put(jSONArrayOptJSONArray.get(i));
                        }
                    }
                    if (jSONArray != null) {
                        int length2 = jSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            Object countElement = jSONArray.get(i2);
                            Intrinsics.checkExpressionValueIsNotNull(countElement, "countElement");
                            int length3 = jSONArray2.length();
                            int i3 = 0;
                            while (true) {
                                if (i3 < length3) {
                                    if (!Intrinsics.areEqual(countElement, jSONArray2.get(i3))) {
                                        i3++;
                                    }
                                } else {
                                    jSONArray2.put(countElement);
                                    break;
                                }
                            }
                        }
                    }
                    jSONObject.put(str2, jSONArray2);
                    SharePrefHelper sharePrefHelper2 = SharePrefHelper.getInstance();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("lucky_cache_count_");
                    sb3.append(str);
                    sharePrefHelper2.setPref(StringBuilderCache.release(sb3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } else {
                LuckyDogLogger.i("LuckyTimerNetworkManager", "setCacheIncTime str is Empty");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager", "setCacheInfo", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyTimerNetworkManager", e.getMessage());
        }
    }

    public static void LJIL(final InterfaceC20473614x9 interfaceC20473614x9, final String str, final String str2, final boolean z) {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isForbidden()) {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "getTimerConfig, isForbidden");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTimerConfig, token = ");
        sb.append(str2);
        sb.append(", isRetry = ");
        sb.append(z);
        LuckyDogLogger.d("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
        luckyDogApiConfigManager.execute(new Runnable() { // from class: X.14x6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strRelease;
                int i;
                String strBody;
                int iLIZ;
                int iLJI;
                try {
                    strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/general_get_timer_task_conf/", new JSONObject().put("token", str2), true).body();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager$getTimerConfig$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw: ");
                    sb2.append(th.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                    i = 99;
                }
                if (!TextUtils.isEmpty(strBody)) {
                    JSONObject jSONObject = new JSONObject(strBody);
                    if (NetUtil.isApiSuccess(jSONObject)) {
                        Gson gson = C20473714xA.LIZ;
                        String strOptString = jSONObject.optString("data");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "res.optString(\"data\")");
                        try {
                            C20473814xB c20473814xB = (C20473814xB) GsonProtectorUtils.fromJson(C20473714xA.LIZ, strOptString, C20473814xB.class);
                            if (c20473814xB != null) {
                                if (c20473814xB.LIZ()) {
                                    C20473214x5 c20473214x5 = C20473214x5.c;
                                    String str3 = str;
                                    String str4 = str2;
                                    InterfaceC20473614x9 interfaceC20473614x92 = interfaceC20473614x9;
                                    c20473214x5.getClass();
                                    C20473214x5.LJJII(true, str3, str4, 5, "param_error_expire", interfaceC20473614x92);
                                    return;
                                }
                                C1139700fef c1139700fefLJ = c20473814xB.LJ();
                                if (c1139700fefLJ == null || c1139700fefLJ.LJI() != -1) {
                                    C1139700fef c1139700fefLJ2 = c20473814xB.LJ();
                                    if (c1139700fefLJ2 != null) {
                                        iLIZ = c1139700fefLJ2.LIZ();
                                    } else {
                                        iLIZ = 0;
                                    }
                                    C1139700fef c1139700fefLJ3 = c20473814xB.LJ();
                                    if (c1139700fefLJ3 != null) {
                                        iLJI = c1139700fefLJ3.LJI();
                                    } else {
                                        iLJI = 0;
                                    }
                                    if (iLIZ >= iLJI) {
                                        C20473214x5 c20473214x52 = C20473214x5.c;
                                        String str5 = str;
                                        String str6 = str2;
                                        InterfaceC20473614x9 interfaceC20473614x93 = interfaceC20473614x9;
                                        c20473214x52.getClass();
                                        C20473214x5.LJJII(true, str5, str6, 6, "param_error_compare", interfaceC20473614x93);
                                        return;
                                    }
                                }
                                String strLJFF = c20473814xB.LJFF();
                                if (strLJFF != null && strLJFF.length() != 0) {
                                    interfaceC20473614x9.LIZ(c20473814xB);
                                    return;
                                }
                                C20473214x5 c20473214x53 = C20473214x5.c;
                                String str7 = str;
                                String str8 = str2;
                                InterfaceC20473614x9 interfaceC20473614x94 = interfaceC20473614x9;
                                c20473214x53.getClass();
                                C20473214x5.LJJII(true, str7, str8, 9, "param_error_key", interfaceC20473614x94);
                                return;
                            }
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.LuckyTimerDataParseUtil", "parseDataForTime", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            LuckyDogLogger.e(e.getMessage());
                        }
                        C20473214x5 c20473214x54 = C20473214x5.c;
                        boolean z2 = z;
                        String str9 = str;
                        String str10 = str2;
                        InterfaceC20473614x9 interfaceC20473614x95 = interfaceC20473614x9;
                        c20473214x54.getClass();
                        C20473214x5.LJJII(z2, str9, str10, 3, "server_error", interfaceC20473614x95);
                        return;
                    }
                    int iOptInt = jSONObject.optInt("err_no", -1);
                    if (iOptInt == 19000) {
                        LuckyDogEventHelper.LJ("create_fail", "param_error_analysis", str2, "", str);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("STATUS_TYPE = create_fail, MSG = param_error_analysis, token = ");
                        sb3.append(str2);
                        sb3.append(", taskType = ");
                        sb3.append(str);
                        sb3.append(", code = ");
                        sb3.append(iOptInt);
                        LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb3));
                        LuckyDogLogger.i("LuckyTimerNetworkManager", "getTimerConfig callback");
                        interfaceC20473614x9.onFail(iOptInt, "param_error_analysis");
                        return;
                    }
                    C20473214x5 c20473214x55 = C20473214x5.c;
                    boolean z3 = z;
                    String str11 = str;
                    String str12 = str2;
                    InterfaceC20473614x9 interfaceC20473614x96 = interfaceC20473614x9;
                    c20473214x55.getClass();
                    C20473214x5.LJJII(z3, str11, str12, 3, "server_error", interfaceC20473614x96);
                    return;
                }
                strRelease = "response_is_empty";
                i = 98;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getTimerConfig callback errCode = ");
                sb4.append(i);
                sb4.append(", errMsg = ");
                sb4.append(strRelease);
                LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb4));
                interfaceC20473614x9.onFail(i, strRelease);
            }
        });
    }

    public static void LJIJJLI(final InterfaceC20473514x8 interfaceC20473514x8, final String str, final String str2, final String str3, final boolean z) {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isForbidden()) {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "getCountConfig, isForbidden");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCountConfig, token = ");
        sb.append(str3);
        sb.append(", isRetry = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
        luckyDogApiConfigManager.execute(new Runnable() { // from class: X.14x7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strRelease;
                int i;
                String strBody;
                try {
                    strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/general_get_count_conf/", new JSONObject().put("token", str3), true).body();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager$getCountConfig$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw: ");
                    sb2.append(th.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                    i = 99;
                }
                if (!TextUtils.isEmpty(strBody)) {
                    JSONObject jSONObject = new JSONObject(strBody);
                    if (NetUtil.isApiSuccess(jSONObject)) {
                        Gson gson = C20473714xA.LIZ;
                        String strOptString = jSONObject.optString("data");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "res.optString(\"data\")");
                        try {
                            C20473914xC c20473914xC = (C20473914xC) GsonProtectorUtils.fromJson(C20473714xA.LIZ, strOptString, C20473914xC.class);
                            if (c20473914xC != null) {
                                if (c20473914xC.LJFF()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("getCountConfig, expireState = true, reachTarget = ");
                                    sb3.append(c20473914xC.LJIIIIZZ());
                                    sb3.append(", targetCount = ");
                                    sb3.append(c20473914xC.LJIIIZ());
                                    sb3.append(", ackedCount = ");
                                    sb3.append(c20473914xC.LIZ());
                                    LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb3));
                                    C20473214x5 c20473214x5 = C20473214x5.c;
                                    String str4 = str2;
                                    String str5 = str;
                                    String str6 = str3;
                                    InterfaceC20473514x8 interfaceC20473514x82 = interfaceC20473514x8;
                                    c20473214x5.getClass();
                                    C20473214x5.LJJIII(true, str4, str5, str6, 5, "param_error_expire", interfaceC20473514x82);
                                    return;
                                }
                                if (!c20473914xC.LJIIIIZZ() && c20473914xC.LJIIIZ() > c20473914xC.LIZ()) {
                                    String strLIZLLL = c20473914xC.LIZLLL();
                                    if (strLIZLLL != null && strLIZLLL.length() != 0) {
                                        interfaceC20473514x8.LIZ(c20473914xC);
                                        return;
                                    }
                                    C20473214x5 c20473214x52 = C20473214x5.c;
                                    String str7 = str2;
                                    String str8 = str;
                                    String str9 = str3;
                                    InterfaceC20473514x8 interfaceC20473514x83 = interfaceC20473514x8;
                                    c20473214x52.getClass();
                                    C20473214x5.LJJIII(true, str7, str8, str9, 9, "param_error_empty_unique_key", interfaceC20473514x83);
                                    return;
                                }
                                C20473214x5 c20473214x53 = C20473214x5.c;
                                String str10 = str2;
                                String str11 = str;
                                String str12 = str3;
                                InterfaceC20473514x8 interfaceC20473514x84 = interfaceC20473514x8;
                                c20473214x53.getClass();
                                C20473214x5.LJJIII(true, str10, str11, str12, 6, "param_error_complete", interfaceC20473514x84);
                                return;
                            }
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.LuckyTimerDataParseUtil", "parseDataForCount", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            LuckyDogLogger.e(e.getMessage());
                        }
                        C20473214x5 c20473214x54 = C20473214x5.c;
                        boolean z2 = z;
                        String str13 = str2;
                        String str14 = str;
                        String str15 = str3;
                        InterfaceC20473514x8 interfaceC20473514x85 = interfaceC20473514x8;
                        c20473214x54.getClass();
                        C20473214x5.LJJIII(z2, str13, str14, str15, 3, "server_error", interfaceC20473514x85);
                        return;
                    }
                    int iOptInt = jSONObject.optInt("err_no", -1);
                    if (iOptInt == 19000) {
                        LuckyDogEventHelper.LIZLLL("create_fail", "param_error_analysis", str3, "", str, str2);
                        interfaceC20473514x8.onFail(iOptInt, "param_error_analysis");
                        return;
                    }
                    C20473214x5 c20473214x55 = C20473214x5.c;
                    boolean z3 = z;
                    String str16 = str2;
                    String str17 = str;
                    String str18 = str3;
                    InterfaceC20473514x8 interfaceC20473514x86 = interfaceC20473514x8;
                    c20473214x55.getClass();
                    C20473214x5.LJJIII(z3, str16, str17, str18, 3, "server_error", interfaceC20473514x86);
                    return;
                }
                strRelease = "server_error";
                i = 3;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getCountConfig callback errCode = ");
                sb4.append(i);
                sb4.append(", errMsg = ");
                sb4.append(strRelease);
                LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb4));
                interfaceC20473514x8.onFail(i, strRelease);
            }
        });
    }

    public static void LJJIFFI(final String str, final long j, final int i, final InterfaceC20472614wz interfaceC20472614wz, final boolean z) {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isForbidden()) {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "reporterProgress, isForbidden");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reporterProgress, token = ");
        sb.append(str);
        sb.append(", uniqueId = ");
        sb.append(j);
        sb.append(", isRetry = ");
        sb.append(z);
        LuckyDogLogger.d("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
        luckyDogApiConfigManager.execute(new Runnable() { // from class: X.14wy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strRelease;
                int iOptInt;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("token", str);
                    jSONObject.put("unique_id", j);
                    jSONObject.put("incr_time", i);
                    String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/general_ack_time/", jSONObject, true).body();
                    if (!TextUtils.isEmpty(strBody)) {
                        JSONObject jSONObject2 = new JSONObject(strBody);
                        if (NetUtil.isApiSuccess(jSONObject2)) {
                            Object objOpt = new JSONObject(strBody).opt("data");
                            if (objOpt != null) {
                                InterfaceC20472614wz interfaceC20472614wz2 = interfaceC20472614wz;
                                Object objFromJson = new Gson().fromJson(objOpt.toString(), C14SZ.class);
                                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "Gson().fromJson(\n       …                        )");
                                interfaceC20472614wz2.LIZIZ((C14SZ) objFromJson);
                                return;
                            }
                            strRelease = "data_is_null";
                            iOptInt = 8;
                        } else {
                            iOptInt = jSONObject2.optInt("err_no", -1);
                            strRelease = "isApiFail";
                        }
                    } else {
                        strRelease = "response_is_empty";
                        iOptInt = 98;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager$reporterProgress$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw ");
                    sb2.append(th.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                    iOptInt = 99;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reporterProgress callback errCode = ");
                sb3.append(iOptInt);
                sb3.append(", errMsg = ");
                sb3.append(strRelease);
                LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb3));
                if (z) {
                    LuckyDogLogger.i("LuckyTimerNetworkManager", "reporterProgress callback");
                    interfaceC20472614wz.LIZ(iOptInt, i, strRelease);
                    return;
                }
                LuckyDogLogger.i("LuckyTimerNetworkManager", "retry reporterProgress");
                C20473214x5 c20473214x5 = C20473214x5.c;
                String str2 = str;
                long j2 = j;
                int i2 = i;
                InterfaceC20472614wz interfaceC20472614wz3 = interfaceC20472614wz;
                c20473214x5.getClass();
                C20473214x5.LJJIFFI(str2, j2, i2, interfaceC20472614wz3, true);
            }
        });
    }

    public static JSONObject LJIJI(String str, int i, long j, JSONArray jSONArray, String str2, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("unique_id", str);
        jSONObject2.put("add_count", i);
        jSONObject2.put("timestamp", j);
        if (z) {
            jSONArray2.put(jSONObject2);
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                Intrinsics.checkExpressionValueIsNotNull(jSONObject3, "this.getJSONObject(i)");
                jSONArray2.put(jSONObject3);
            }
        }
        jSONObject.put("ack_list", jSONArray2);
        jSONObject.put("token", str2);
        return jSONObject;
    }

    public static void LJJII(boolean z, String str, String str2, int i, String str3, InterfaceC20473614x9 interfaceC20473614x9) throws JSONException {
        if (z) {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "getTimerConfig callback");
            LuckyDogEventHelper.LJ("create_fail", str3, str2, "", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("STATUS_TYPE = create_fail, MSG = ");
            sb.append(str3);
            sb.append(", token = ");
            sb.append(str2);
            sb.append(", taskType = ");
            sb.append(str);
            sb.append(", code = ");
            sb.append(i);
            LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
            interfaceC20473614x9.onFail(i, str3);
            return;
        }
        LuckyDogLogger.i("LuckyTimerNetworkManager", "retry getTimerConfig");
        LJIL(interfaceC20473614x9, str, str2, true);
    }

    public static void LJJIII(boolean z, String str, String str2, String str3, int i, String str4, InterfaceC20473514x8 interfaceC20473514x8) throws JSONException {
        if (z) {
            LuckyDogEventHelper.LIZLLL("create_fail", str4, str3, "", str2, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("STATUS_TYPE = create_fail, MSG = ");
            sb.append(str4);
            sb.append(", token = ");
            sb.append(str3);
            sb.append(", taskType = ");
            sb.append(str2);
            sb.append(", code = ");
            sb.append(i);
            LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
            interfaceC20473514x8.onFail(i, str4);
            return;
        }
        LuckyDogLogger.i("LuckyTimerNetworkManager", "retry getTimerConfig");
        LJIJJLI(interfaceC20473514x8, str2, str, str3, true);
    }

    public static void LJJI(final int i, final long j, final InterfaceC20472814x1 interfaceC20472814x1, final String str, final String str2, final JSONArray jSONArray, final boolean z, final boolean z2) {
        Integer numValueOf;
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isForbidden()) {
            LuckyDogLogger.i("LuckyTimerNetworkManager", "reporterCounterInfo, isForbidden");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reporterCounterInfo, token = ");
        sb.append(str);
        sb.append(", uniqueId = ");
        sb.append(j);
        sb.append(", isRetry = ");
        sb.append(z2);
        sb.append(", addCount = ");
        sb.append(i);
        sb.append(", reData.size = ");
        if (jSONArray != null) {
            numValueOf = Integer.valueOf(jSONArray.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb));
        luckyDogApiConfigManager.execute(new Runnable() { // from class: X.14x0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strRelease;
                int i2;
                try {
                    C20473214x5 c20473214x5 = C20473214x5.c;
                    String strValueOf = String.valueOf(j);
                    int i3 = i;
                    long j2 = j;
                    JSONArray jSONArray2 = jSONArray;
                    String str3 = str;
                    boolean z3 = z;
                    c20473214x5.getClass();
                    String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/general_ack_count/", C20473214x5.LJIJI(strValueOf, i3, j2, jSONArray2, str3, z3), true).body();
                    if (!TextUtils.isEmpty(strBody)) {
                        JSONObject jSONObject = new JSONObject(strBody);
                        if (NetUtil.isApiSuccess(jSONObject)) {
                            Object objOpt = new JSONObject(strBody).opt("data");
                            if (objOpt != null) {
                                InterfaceC20472814x1 interfaceC20472814x12 = interfaceC20472814x1;
                                Object objFromJson = new Gson().fromJson(objOpt.toString(), C20309314Sa.class);
                                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "Gson().fromJson(data.toS…erReportData::class.java)");
                                interfaceC20472814x12.LIZIZ((C20309314Sa) objFromJson);
                                return;
                            }
                            strRelease = "data_is_null";
                            i2 = 8;
                        } else {
                            int iOptInt = jSONObject.optInt("err_no", -1);
                            if (iOptInt == 19000) {
                                LuckyDogLogger.i("LuckyTimerNetworkManager", "CODE_PARAM_ERROR_ANALYSIS = 19000");
                                interfaceC20472814x1.LIZ(iOptInt, str2, new JSONObject());
                                return;
                            } else {
                                strRelease = "server_error";
                                i2 = 3;
                            }
                        }
                    } else {
                        strRelease = "response_is_empty";
                        i2 = 98;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager$reporterCounterInfo$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("throw ");
                    sb2.append(th.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                    i2 = 99;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reporterCounterInfo callback errCode = ");
                sb3.append(i2);
                sb3.append(", errMsg = ");
                sb3.append(strRelease);
                LuckyDogLogger.i("LuckyTimerNetworkManager", StringBuilderCache.release(sb3));
                if (z2) {
                    LuckyDogLogger.i("LuckyTimerNetworkManager", "reporterCounterInfo callback");
                    C20473214x5 c20473214x52 = C20473214x5.c;
                    String strValueOf2 = String.valueOf(j);
                    int i4 = i;
                    long j3 = j;
                    c20473214x52.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("unique_id", strValueOf2);
                    jSONObject2.put("add_count", i4);
                    jSONObject2.put("timestamp", j3);
                    interfaceC20472814x1.LIZ(i2, str, jSONObject2);
                    return;
                }
                LuckyDogLogger.i("LuckyTimerNetworkManager", "cache info and try retry");
                C20473214x5 c20473214x53 = C20473214x5.c;
                String str4 = str;
                String str5 = str2;
                boolean z4 = z;
                long j4 = j;
                int i5 = i;
                JSONArray jSONArray3 = jSONArray;
                InterfaceC20472814x1 interfaceC20472814x13 = interfaceC20472814x1;
                c20473214x53.getClass();
                C20473214x5.LJJI(i5, j4, interfaceC20472814x13, str4, str5, jSONArray3, z4, true);
            }
        });
    }
}
