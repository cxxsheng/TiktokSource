package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337961GWx {
    public static final Method LIZ;

    static {
        try {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.lib.AppLogNewUtils").getMethod("onEventV3", String.class, JSONObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.dou25", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public static void LIZ(String bid) throws JSONException {
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (TextUtils.isEmpty("custom") || !ConvertUtil.isSampleForTea(bid)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "event_name", "custom");
        JsonUtils.safePut(jSONObject, "bid", bid);
        LJ("hybridmonitor_report_all", jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"extra\":{\"client_category\":{\"bid\":\"");
        sb.append(bid);
        sb.append("\",\"event_type\":\"");
        sb.append("custom");
        sb.append("\"},\"client_extra\":{\"event_name\":\"hybridmonitor_report_all\"},\"ev_type\":\"custom\"}}");
        ApmAgent.monitorEvent("bd_hybrid_monitor_service_all_in_one", null, null, new JSONObject(StringBuilderCache.release(sb)));
    }

    public static void LIZLLL(String eventName, String bid) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (TextUtils.isEmpty(eventName) || !ConvertUtil.isSampleForTea(bid)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "event_name", eventName);
        JsonUtils.safePut(jSONObject, "bid", bid);
        LJ("hybridmonitor_report_sample", jSONObject);
    }

    public static void LJ(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Method method = LIZ;
        if (method != null) {
            try {
                method.invoke(null, eventName, params);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.che.dou25", "rtea1", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
    }

    public static void LIZIZ(CommonEvent event, String bid) throws JSONException {
        String strOptString;
        JSONObject jsonObject;
        JSONObject jsonObject2;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (HybridMultiMonitor.getInstance().getHybridSettingManager().getSwitch().isEnableTeaReport() && event.LJII != null && Intrinsics.areEqual("jsbPv", event.getEventType())) {
            JSONObject jsonObject3 = event.getNativeBase().toJsonObject();
            String strSafeOptStr = JsonUtils.safeOptStr(jsonObject3, "container_type");
            if (Intrinsics.areEqual(strSafeOptStr, "lynx")) {
                strOptString = jsonObject3.optString("lynx_version", null);
            } else if (Intrinsics.areEqual(strSafeOptStr, "web")) {
                strOptString = jsonObject3.optString("web_version", null);
            } else {
                strOptString = null;
            }
            ContainerBase containerBase = event.LJII;
            if (containerBase != null) {
                jsonObject = containerBase.toJsonObject();
            } else {
                jsonObject = null;
            }
            BaseNativeInfo nativeInfo = event.getNativeInfo();
            if (nativeInfo != null) {
                jsonObject2 = nativeInfo.toJsonObject();
            } else {
                jsonObject2 = null;
            }
            HybridSettingInitConfig initConfig = HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig();
            if (initConfig == null) {
                aid = "";
            } else {
                aid = initConfig.getAid();
            }
            String strSafeOptStr2 = JsonUtils.safeOptStr(jsonObject3, "url", "");
            String strSafeOptStr3 = JsonUtils.safeOptStr(jsonObject, "container_name", "other");
            String strSafeOptStr4 = JsonUtils.safeOptStr(jsonObject, "schema", null);
            String strSafeOptStr5 = JsonUtils.safeOptStr(jsonObject, "container_version", null);
            JSONObject params = JsonUtils.merge(null, jsonObject2);
            JsonUtils.putIfNotNull(params, "url", strSafeOptStr2);
            JsonUtils.putIfNotNull(params, "engine_version", strOptString);
            JsonUtils.putIfNotNull(params, "engine_type", strSafeOptStr);
            JsonUtils.putIfNotNull(params, "schema", strSafeOptStr4);
            JsonUtils.putIfNotNull(params, "container_version", strSafeOptStr5);
            JsonUtils.putIfNotNull(params, "container_name", strSafeOptStr3);
            JsonUtils.putIfNotNull(params, "bid", bid);
            JsonUtils.putIfNotNull(params, "origin_appid", aid);
            Intrinsics.checkNotNullExpressionValue(params, "params");
            LJ("bd_hybrid_monitor_jsb_pv", params);
            event.LJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.monitorV2.event.CommonEvent r6, java.lang.String r7, boolean r8) throws org.json.JSONException {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = "bid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            com.bytedance.android.monitorV2.HybridMultiMonitor r0 = com.bytedance.android.monitorV2.HybridMultiMonitor.getInstance()
            com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager r0 = r0.getHybridSettingManager()
            com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig r0 = r0.getSwitch()
            boolean r0 = r0.isEnableTeaReport()
            if (r0 != 0) goto L1d
            return
        L1d:
            java.lang.String r1 = r6.getEventType()
            java.lang.String r0 = "navigationStart"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lcf
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            com.bytedance.android.monitorV2.entity.NativeCommon r0 = r6.getNativeBase()
            if (r0 == 0) goto Lcf
            com.bytedance.android.monitorV2.entity.ContainerBase r0 = r6.LJII
            if (r0 == 0) goto Lcf
            com.bytedance.android.monitorV2.entity.NativeCommon r0 = r6.getNativeBase()
            org.json.JSONObject r3 = r0.toJsonObject()
            r5 = 0
            if (r3 == 0) goto L80
            java.lang.String r1 = "url"
            java.lang.String r0 = com.bytedance.android.monitorV2.util.JsonUtils.safeOptStr(r3, r1)
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r1, r0)
            java.lang.String r0 = "container_type"
            java.lang.String r1 = com.bytedance.android.monitorV2.util.JsonUtils.safeOptStr(r3, r0)
            java.lang.String r0 = "engine_type"
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r0, r1)
            java.lang.String r0 = "lynx"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Ld3
            java.lang.String r0 = "lynx_version"
            java.lang.String r1 = r3.optString(r0, r5)
        L65:
            if (r1 == 0) goto L6c
            java.lang.String r0 = "engine_version"
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r0, r1)
        L6c:
            java.lang.String r1 = "native_page"
            java.lang.String r0 = r3.optString(r1, r5)
            if (r0 == 0) goto L77
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r1, r0)
        L77:
            java.lang.String r1 = "sdk_version"
            java.lang.String r0 = com.bytedance.android.monitorV2.util.JsonUtils.safeOptStr(r3, r1)
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r1, r0)
        L80:
            com.bytedance.android.monitorV2.entity.ContainerBase r0 = r6.LJII
            if (r0 == 0) goto Lab
            org.json.JSONObject r3 = r0.toJsonObject()
            if (r3 == 0) goto Lab
            java.lang.String r1 = "schema"
            java.lang.String r0 = r3.optString(r1, r5)
            if (r0 == 0) goto L95
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r1, r0)
        L95:
            java.lang.String r1 = "container_name"
            java.lang.String r0 = "other"
            java.lang.String r0 = r3.optString(r1, r0)
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r1, r0)
            java.lang.String r1 = "container_version"
            java.lang.String r0 = r3.optString(r1, r5)
            if (r0 == 0) goto Lab
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r1, r0)
        Lab:
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r4, r7)
            java.lang.String r0 = "is_hybrid_sample"
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r0, r8)
            com.bytedance.android.monitorV2.HybridMultiMonitor r0 = com.bytedance.android.monitorV2.HybridMultiMonitor.getInstance()
            com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager r0 = r0.getHybridSettingManager()
            com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig r0 = r0.getInitConfig()
            if (r0 == 0) goto Ld0
            java.lang.String r1 = r0.getAid()
        Lc5:
            java.lang.String r0 = "origin_appid"
            com.bytedance.android.monitorV2.util.JsonUtils.safePut(r2, r0, r1)
            java.lang.String r0 = "bd_hybrid_monitor_pv"
            LJ(r0, r2)
        Lcf:
            return
        Ld0:
            java.lang.String r1 = ""
            goto Lc5
        Ld3:
            java.lang.String r0 = "web"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6c
            java.lang.String r0 = "web_version"
            java.lang.String r1 = r3.optString(r0, r5)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2337961GWx.LIZJ(com.bytedance.android.monitorV2.event.CommonEvent, java.lang.String, boolean):void");
    }
}
