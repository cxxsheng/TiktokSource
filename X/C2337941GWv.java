package X;

import com.bytedance.android.monitorV2.event.EventInfo;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.listener.IBusinessEventListener;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import java.util.HashSet;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337941GWv implements IBusinessEventListener {
    public static boolean LIZIZ;
    public final HashSet<String> LIZ = SetsKt__SetsKt.hashSetOf("navigationStart", "performance", PerformerBox.TYPE);

    @Override // com.bytedance.android.monitorV2.listener.IBusinessEventListener
    public void onEventUpdated(EventInfo eventInfo) {
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
    }

    @Override // com.bytedance.android.monitorV2.listener.IBusinessEventListener
    public void onEventCreated(EventInfo eventInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        LIZ(eventInfo, "event_create");
    }

    @Override // com.bytedance.android.monitorV2.listener.IBusinessEventListener
    public void onEventSampled(EventInfo eventInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        LIZ(eventInfo, "event_unsampled");
    }

    @Override // com.bytedance.android.monitorV2.listener.IBusinessEventListener
    public void onEventTerminated(EventInfo eventInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        LIZ(eventInfo, "event_terminated");
    }

    @Override // com.bytedance.android.monitorV2.listener.IBusinessEventListener
    public void onEventUploaded(EventInfo eventInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        LIZ(eventInfo, "event_uploaded");
    }

    public final void LIZ(EventInfo eventInfo, String str) throws JSONException {
        String strSafeOptStr;
        if (this.LIZ.contains(eventInfo.getEventType())) {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.deepCopy(jSONObject, eventInfo.getInfo());
            C1103410ei8 c1103410ei8 = new C1103410ei8(jSONObject);
            JSONObject jSONObjectSafeOptJsonObj = JsonUtils.safeOptJsonObj(jSONObject, "nativeBase");
            JSONObject jSONObjectSafeOptJsonObj2 = JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "bid_info");
            JSONObject jSONObjectSafeOptJsonObj3 = JsonUtils.safeOptJsonObj(jSONObject, "containerBase");
            String strSafeOptStr2 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj2, "bid");
            String strSafeOptStr3 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj2, "setting_bid");
            String strSafeOptStr4 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj2, "config_bid");
            String strSafeOptStr5 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "container_name", null);
            String strSafeOptStr6 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "schema", null);
            String strSafeOptStr7 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "version", null);
            String strSafeOptStr8 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "view_type", null);
            String strSafeOptStr9 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "biz", null);
            String strSafeOptStr10 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "core_view_type", null);
            String strSafeOptStr11 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj3, "core_component", null);
            String eventType = eventInfo.getEventType();
            String fFullUrl = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "url");
            Pattern pattern = C025N.LIZ;
            Intrinsics.checkNotNullExpressionValue(fFullUrl, "fFullUrl");
            String strLIZ = C025N.LIZ(fFullUrl);
            String strSafeOptStr12 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "virtual_aid");
            String strSafeOptStr13 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "container_type");
            String strSafeOptStr14 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "sdk_version");
            String strSafeOptStr15 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "page_version");
            String strSafeOptStr16 = "";
            if (Intrinsics.areEqual(strSafeOptStr13, "web")) {
                strSafeOptStr = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "web_version");
            } else if (!Intrinsics.areEqual(strSafeOptStr13, "lynx")) {
                strSafeOptStr = "";
            } else {
                strSafeOptStr = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "lynx_version");
            }
            if (Intrinsics.areEqual(strSafeOptStr13, "web")) {
                strSafeOptStr16 = JsonUtils.safeOptStr(jSONObjectSafeOptJsonObj, "webview_type");
            }
            JSONObject jSONObject2 = new JSONObject();
            if (HybridEvent.EventPhase.EVENT_CREATE != eventInfo.LIZIZ.getEventPhase()) {
                JsonUtils.putIfNotBlank(jSONObject2, "bid", strSafeOptStr2);
                JsonUtils.putIfNotBlank(jSONObject2, "setting_bid", strSafeOptStr3);
                JsonUtils.putIfNotBlank(jSONObject2, "container_bid", strSafeOptStr4);
            }
            JsonUtils.putIfNotBlank(jSONObject2, "container_name", strSafeOptStr5);
            JsonUtils.putIfNotBlank(jSONObject2, "schema", strSafeOptStr6);
            JsonUtils.putIfNotBlank(jSONObject2, "version", strSafeOptStr7);
            JsonUtils.putIfNotBlank(jSONObject2, "view_type", strSafeOptStr8);
            JsonUtils.putIfNotBlank(jSONObject2, "biz", strSafeOptStr9);
            JsonUtils.putIfNotBlank(jSONObject2, "core_view_type", strSafeOptStr10);
            JsonUtils.putIfNotBlank(jSONObject2, "core_component", strSafeOptStr11);
            JsonUtils.putIfNotBlank(jSONObject2, "stage", str);
            JsonUtils.putIfNotBlank(jSONObject2, "event_type", eventType);
            JsonUtils.putIfNotBlank(jSONObject2, "full_url", fFullUrl);
            JsonUtils.putIfNotBlank(jSONObject2, "format_url", strLIZ);
            JsonUtils.putIfNotBlank(jSONObject2, "virtual_aid", strSafeOptStr12);
            JsonUtils.putIfNotBlank(jSONObject2, "engine_type", strSafeOptStr13);
            JsonUtils.putIfNotBlank(jSONObject2, "sdk_version", strSafeOptStr14);
            JsonUtils.putIfNotBlank(jSONObject2, "page_version", strSafeOptStr15);
            JsonUtils.putIfNotBlank(jSONObject2, "engine_version", strSafeOptStr);
            JsonUtils.putIfNotBlank(jSONObject2, "webview_type", strSafeOptStr16);
            Object objLIZIZ = c1103410ei8.LIZIZ("containerBase.context.annie_is_card");
            if (objLIZIZ != null) {
                try {
                    Result.m1866constructorimpl(jSONObject2.put("annie_is_card", objLIZIZ));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.ext14", "putAny", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            C2337961GWx.LJ("hybrid_monitor_sdk_trace", jSONObject2);
        }
    }
}
