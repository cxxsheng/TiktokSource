package com.bytedance.android.ec.core.hybrid.utils;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECMegaUrlDataUtils {
    public static final ECMegaUrlDataUtils INSTANCE = new ECMegaUrlDataUtils();
    public static final HashMap<String, JSONObject> LIZ = new HashMap<>();
    public static final String[] LIZIZ = {"meta_params", "entrance_info", "log_data", "cid", "creative_id", "log_extra", "cj_info"};

    public final JSONObject getMegaObjectById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return LIZ.get(id);
    }

    public final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ecm5", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
            return null;
        }
    }

    public static void LIZ(IOrderSchema schema) {
        String queryParam;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.hasMegaObject()) {
            IEntranceInfo iEntranceInfoEntranceInfoInMega = schema.entranceInfoInMega();
            IEntranceInfo iEntranceInfoEntranceInfoInUrl = schema.entranceInfoInUrl();
            if (iEntranceInfoEntranceInfoInMega != null) {
                iEntranceInfoEntranceInfoInMega.merge(iEntranceInfoEntranceInfoInUrl);
            }
            Object valueInMegaObject = schema.getValueInMegaObject("cj_info");
            if (valueInMegaObject instanceof String) {
                queryParam = (String) valueInMegaObject;
            } else {
                queryParam = null;
            }
            if (queryParam == null || queryParam.length() == 0) {
                queryParam = schema.getQueryParam("cj_info");
            }
            schema.putValueInMegaObject("cj_info", queryParam);
            JSONObject jSONObjectAdInfoInMega = schema.adInfoInMega();
            if (jSONObjectAdInfoInMega != null) {
                Iterator<String> itKeys = jSONObjectAdInfoInMega.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next);
                    schema.putValueInMegaObject(next, jSONObjectAdInfoInMega.opt(next));
                }
            }
            for (String str : LIZIZ) {
                schema.removeParam(str);
            }
            return;
        }
        schema.updateMegaObject(schema.LJIIJ());
        LIZ(schema);
    }

    public final void setMegaObjectById(String id, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (jSONObject != null) {
            LIZ.put(id, jSONObject);
        } else {
            LIZ.remove(id);
        }
    }

    public final String LIZLLL(String str, String str2) throws JSONException {
        JSONObject jSONObjectOrNull = toJSONObjectOrNull(str2);
        if (jSONObjectOrNull != null) {
            JSONObject jSONObjectOrNull2 = INSTANCE.toJSONObjectOrNull(str);
            if (jSONObjectOrNull2 != null) {
                Iterator<String> itKeys = jSONObjectOrNull.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectOrNull2.put(next, jSONObjectOrNull.get(next));
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        return str;
    }

    public static void LJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str2 != null && str2.length() != 0) {
            jSONObject.put(str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LIZIZ(String str, String str2, boolean z, boolean z2) throws JSONException {
        boolean z3;
        String str3;
        String str4;
        JSONObject jSONObjectOrNull;
        boolean z4;
        boolean z5;
        int i;
        Object value;
        boolean z6;
        boolean z7;
        Object value2;
        JSONObject jSONObjectOrNull2;
        boolean z8;
        boolean z9;
        boolean z10;
        String url = str;
        String passThroughMonitorId = str2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(passThroughMonitorId, "passThroughMonitorId");
        if (passThroughMonitorId.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
            passThroughMonitorId = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_JSON_DEAL_DURATION, null);
            commerceMonitorManager.setCategory(passThroughMonitorId, "type", "mega_object");
            commerceMonitorManager.setExtraLog(passThroughMonitorId, "url", url);
            commerceMonitorManager.startMetricDurationMonitor(passThroughMonitorId, MetricNames.DEAL_DURATION, null);
        }
        if (z) {
            str4 = "rifle_mega_object";
            str3 = "rifle_mega_object_id";
        } else {
            str3 = "mega_object_id";
            str4 = "mega_object";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) str4, false, 2, (Object) null)) {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter(str4);
            if (queryParameter != null && (jSONObjectOrNull = toJSONObjectOrNull(queryParameter)) != null) {
                JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull));
                String element = jSONObjectOrNull.optString("entrance_info");
                String queryParameter2 = uri.getQueryParameter("entrance_info");
                if (queryParameter2 != null) {
                    if (queryParameter2.length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        queryParameter2 = null;
                    }
                    if (queryParameter2 != null) {
                        ECMegaUrlDataUtils eCMegaUrlDataUtils = INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        element = eCMegaUrlDataUtils.LIZLLL(element, queryParameter2);
                    }
                }
                String strAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo((PageFinder) null, element);
                String element2 = jSONObjectOrNull.optString("log_data");
                String queryParameter3 = uri.getQueryParameter("log_data");
                if (queryParameter3 != null) {
                    if (queryParameter3.length() > 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        queryParameter3 = null;
                    }
                    if (queryParameter3 != null) {
                        ECMegaUrlDataUtils eCMegaUrlDataUtils2 = INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(element2, "element");
                        element2 = eCMegaUrlDataUtils2.LIZLLL(element2, queryParameter3);
                    }
                }
                Integer num = 1;
                Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_fix_log_data", num);
                if (liveSettingsValue != 0) {
                    num = liveSettingsValue;
                }
                if (num.intValue() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    if (element2 != null && element2.length() != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (!z8 && !z2) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(element2);
                            if (jSONObject2.has("entrance_info")) {
                                jSONObject2.remove("entrance_info");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.ecm5", "chhmegdwur", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    }
                }
                String strOptString = jSONObjectOrNull.optString("log_extra");
                String strOptString2 = jSONObjectOrNull.optString("cid");
                String strOptString3 = jSONObjectOrNull.optString("ad_extra_data");
                String strOptString4 = jSONObjectOrNull.optString("cj_info");
                if (strOptString4 != null && strOptString4.length() != 0) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    strOptString4 = uri.getQueryParameter("cj_info");
                }
                String strOptString5 = jSONObjectOrNull.optString("creative_id");
                String strOptString6 = jSONObjectOrNull.optString("ecom_live_lynx_log_data");
                String strOptString7 = jSONObjectOrNull.optString("ecom_live_lynx_data");
                LJ("entrance_info", strAppendEntranceInfo, jSONObject);
                LJ("log_extra", strOptString, jSONObject);
                LJ("cid", strOptString2, jSONObject);
                LJ("ad_extra_data", strOptString3, jSONObject);
                LJ("cj_info", strOptString4, jSONObject);
                LJ("creative_id", strOptString5, jSONObject);
                LJ("ecom_live_lynx_log_data", strOptString6, jSONObject);
                LJ("ecom_live_lynx_data", strOptString7, jSONObject);
                String strOptString8 = jSONObjectOrNull.optString("adinfojson");
                if (strOptString8 != null && (jSONObjectOrNull2 = toJSONObjectOrNull(strOptString8)) != null) {
                    Iterator<String> itKeys = jSONObjectOrNull2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObjectOrNull2.opt(next));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.e.co.hy.ut.ecm5", "chhmegdwur", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e2);
                        }
                    }
                }
                Intrinsics.checkNotNull(uri);
                String[] strArr = LIZIZ;
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str5 : queryParameterNames) {
                    if (!Intrinsics.areEqual(str5, str4) && !ArraysKt___ArraysKt.contains(strArr, str5)) {
                        builderClearQuery.appendQueryParameter(str5, uri.getQueryParameter(str5));
                    }
                }
                Uri uriBuild = builderClearQuery.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Uri.Builder builderBuildUpon = uriBuild.buildUpon();
                builderBuildUpon.appendQueryParameter(str3, string);
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_mega_object_inject", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_mega_object_inject", value2, hostSettings);
                    i = 1;
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    i = 1;
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_mega_object_inject", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == i) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    builderBuildUpon.appendQueryParameter("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                LIZ.put(string, jSONObject);
                url = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("url", url);
                jSONObject3.put(str3, string);
                ECMonitorService.Companion.monitorEvent("ec_rifle_mega_object", jSONObject3, null, null);
                if (passThroughMonitorId.length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    CommerceMonitorManager commerceMonitorManager2 = CommerceMonitorManager.INSTANCE;
                    commerceMonitorManager2.stopMetricDurationMonitor(passThroughMonitorId, MetricNames.DEAL_DURATION);
                    commerceMonitorManager2.reportAndRemoveDurationMonitor(passThroughMonitorId);
                    return url;
                }
            }
            return url;
        }
        JSONObject jSONObject4 = new JSONObject();
        Uri uri2 = Uri.parse(url);
        for (String str6 : LIZIZ) {
            String queryParameter4 = uri2.getQueryParameter(str6);
            if (queryParameter4 != null) {
                jSONObject4.put(str6, queryParameter4);
            }
        }
        Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
        Uri.Builder builderClearQuery2 = uri2.buildUpon().clearQuery();
        for (String str7 : queryParameterNames2) {
            if (!ArraysKt___ArraysKt.contains(LIZIZ, str7)) {
                builderClearQuery2.appendQueryParameter(str7, uri2.getQueryParameter(str7));
            }
        }
        builderClearQuery2.appendQueryParameter(str4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
        String string2 = builderClearQuery2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return LIZIZ(string2, passThroughMonitorId, z, z2);
    }
}
