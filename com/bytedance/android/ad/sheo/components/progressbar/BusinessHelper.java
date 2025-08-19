package com.bytedance.android.ad.sheo.components.progressbar;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.JSBHandler;
import com.bytedance.android.ad.sheo.JSBResult;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.android.ad.sheo.components.progressbar.BusinessHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BusinessHelper {
    public JSONObject adInfo;
    public JSONObject androidDownloadData;
    public JSONObject appInfo;
    public JSONObject businessData;
    public final SHEngine engine;
    public boolean isAdInfoJSBDone;
    public boolean isAppInfoJSBDone;
    public boolean isSubscribed;
    public long startRenderTime;

    private final JSONObject getComponentData() {
        return this.engine.getComponentData$sheo_core_release();
    }

    private final JSONObject getAppData() {
        JSONObject componentData = getComponentData();
        if (componentData != null) {
            return componentData.optJSONObject("app_data");
        }
        return null;
    }

    private final int getTemplateType() {
        JSONObject componentData = getComponentData();
        if (componentData != null) {
            return componentData.optInt("template_type");
        }
        return 0;
    }

    private final JSONArray getTrackUrlList() {
        JSONObject jSONObject = this.adInfo;
        if (jSONObject != null) {
            return jSONObject.optJSONArray("track_url_list");
        }
        return null;
    }

    private final boolean isDownloadType() {
        return this.businessData.optBoolean("isDownload");
    }

    private final boolean useAtp() {
        return this.businessData.optBoolean("useAtp");
    }

    private final boolean isLiveType() {
        String strOptString;
        JSONObject componentData = getComponentData();
        if (componentData != null) {
            strOptString = componentData.optString("ad_type");
        } else {
            strOptString = null;
        }
        return Intrinsics.areEqual(strOptString, "live");
    }

    private final JSONObject buildLiveParams() throws JSONException {
        String strOptString;
        JSONObject componentData = getComponentData();
        if (componentData == null || (strOptString = componentData.optString("enter_room_type")) == null) {
            strOptString = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_room_type", strOptString);
        jSONObject.put("open_url", getProcessedOpenUrl());
        return jSONObject;
    }

    private final String getProcessedOpenUrl() {
        String strOptString;
        JSONObject componentData = getComponentData();
        String strOptString2 = null;
        if (componentData == null || (strOptString = componentData.optString("open_url")) == null) {
            strOptString = "";
        }
        if (strOptString.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            JSONObject jSONObject = this.appInfo;
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("aid");
            }
            sb.append(strOptString2);
            sb.append("%3A%2F%2Fadx");
            return StringsKt__StringsJVMKt.replace$default(strOptString, "__back_url__", StringBuilderCache.release(sb), false, 4, (Object) null);
        }
        return strOptString;
    }

    private final String getTypeString() {
        if (isDownloadType()) {
            return "app";
        }
        JSONObject componentData = getComponentData();
        if (componentData != null && componentData.optInt("component_type") == 1282 && getTemplateType() == 3) {
            return "live";
        }
        return "business";
    }

    public final void subscribeDownloader() {
        if (this.isSubscribed) {
            return;
        }
        this.isSubscribed = true;
        JSBHandler jSBHandler$sheo_core_release = this.engine.getJSBHandler$sheo_core_release();
        if (jSBHandler$sheo_core_release != null) {
            jSBHandler$sheo_core_release.handleJSB("mannor.getAppInfo", new JSONObject(), new JSBResult() { // from class: com.bytedance.android.ad.sheo.components.progressbar.BusinessHelper.subscribeDownloader.1
                @Override // com.bytedance.android.ad.sheo.JSBResult
                public void onResult(JSONObject jSONObject) throws JSONException {
                    String strOptString;
                    JSONObject jSONObject2;
                    BusinessHelper.this.appInfo = jSONObject;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("aid");
                    } else {
                        strOptString = null;
                    }
                    if ((strOptString == null || strOptString.length() == 0) && (jSONObject2 = BusinessHelper.this.appInfo) != null) {
                        jSONObject2.put("aid", "1128");
                    }
                    BusinessHelper businessHelper = BusinessHelper.this;
                    businessHelper.isAppInfoJSBDone = true;
                    businessHelper.tryToSubscribe();
                }
            });
        }
        JSBHandler jSBHandler$sheo_core_release2 = this.engine.getJSBHandler$sheo_core_release();
        if (jSBHandler$sheo_core_release2 != null) {
            jSBHandler$sheo_core_release2.handleJSB("mannor.getAdInfo", new JSONObject(), new JSBResult() { // from class: com.bytedance.android.ad.sheo.components.progressbar.BusinessHelper.subscribeDownloader.2
                @Override // com.bytedance.android.ad.sheo.JSBResult
                public void onResult(JSONObject jSONObject) throws JSONException {
                    BusinessHelper businessHelper = BusinessHelper.this;
                    businessHelper.adInfo = jSONObject;
                    businessHelper.isAdInfoJSBDone = true;
                    businessHelper.tryToSubscribe();
                }
            });
        }
        this.startRenderTime = System.currentTimeMillis();
    }

    private final JSONObject buildCommonParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "button");
        jSONObject.put("type", getTypeString());
        jSONObject.put("template_type", getTemplateType());
        jSONObject.put("click_type", "action");
        JSONObject jSONObjectOptJSONObject = this.businessData.optJSONObject("adExtraData");
        addTimeParams(jSONObjectOptJSONObject);
        jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progressBtn: buildCommonParams: ");
        sb.append(jSONObject);
        sHLogger.logI(StringBuilderCache.release(sb));
        return jSONObject;
    }

    private final JSONObject buildDownloadParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject appData = getAppData();
        if (appData != null) {
            Iterator<String> itKeys = appData.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, appData.opt(next));
            }
        }
        JSONArray trackUrlList = getTrackUrlList();
        if (trackUrlList == null) {
            trackUrlList = new JSONArray();
        }
        jSONObject2.put("open_url", getProcessedOpenUrl());
        jSONObject2.put("click_track_url_list", trackUrlList);
        jSONObject2.put("disable_show_compliance_dilog", true);
        jSONObject2.put("event_refer", "button");
        jSONObject2.put("download_scene", 0);
        JSONObject jSONObjectOptJSONObject = this.businessData.optJSONObject("adExtraData");
        addTimeParams(jSONObjectOptJSONObject);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject);
        jSONObject.put("data", jSONObject2);
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progressBtn: buildDownloadParams: ");
        sb.append(jSONObject2);
        sHLogger.logI(StringBuilderCache.release(sb));
        return jSONObject;
    }

    public final void tryToSubscribe() throws JSONException {
        if (isDownloadType() && this.isAdInfoJSBDone && this.isAppInfoJSBDone) {
            SHLogger sHLogger = SHLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("progressBtn: 命中下载类型，开始订阅下载器, templateType: ");
            sb.append(getTemplateType());
            sHLogger.logI(StringBuilderCache.release(sb));
            this.androidDownloadData.put("open_url", getProcessedOpenUrl());
            this.androidDownloadData.put("download_mode", 0);
            JSONArray trackUrlList = getTrackUrlList();
            if (trackUrlList == null) {
                trackUrlList = new JSONArray();
            }
            this.androidDownloadData.put("click_track_url_list", trackUrlList);
            JSONObject appData = getAppData();
            if (appData != null) {
                Iterator<String> itKeys = appData.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "appData.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.androidDownloadData.put(next, appData.opt(next));
                }
            }
            callJSB("mannor.subscribeAppAd", new JSONObject().put("data", this.androidDownloadData));
            SHLogger.INSTANCE.logI("progressBtn: subscribeAppAd success");
        }
    }

    public final void setBusinessData(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.businessData = data;
    }

    private final void sendClickAdLog(JSONObject jSONObject) {
        callJSB("mannor.sendAdLog", wrapAdLogParams(jSONObject));
    }

    public final void setClickListener(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.18mS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                BusinessHelper.setClickListener$lambda$2(this.a, view2);
            }
        });
    }

    public BusinessHelper(SHEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.engine = engine;
        this.businessData = new JSONObject();
        this.androidDownloadData = new JSONObject();
    }

    private final JSONObject addTimeParams(JSONObject jSONObject) throws JSONException {
        int iOptInt;
        final Ref.IntRef intRef = new Ref.IntRef();
        JSBHandler jSBHandler$sheo_core_release = this.engine.getJSBHandler$sheo_core_release();
        if (jSBHandler$sheo_core_release != null) {
            jSBHandler$sheo_core_release.handleJSB("mannor.getVideoShowTime", new JSONObject(), new JSBResult() { // from class: com.bytedance.android.ad.sheo.components.progressbar.BusinessHelper.addTimeParams.1
                @Override // com.bytedance.android.ad.sheo.JSBResult
                public void onResult(JSONObject jSONObject2) {
                    int iOptInt2;
                    JSONObject jSONObjectOptJSONObject;
                    Ref.IntRef intRef2 = intRef;
                    if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
                        iOptInt2 = jSONObjectOptJSONObject.optInt("show_time");
                    } else {
                        iOptInt2 = 0;
                    }
                    intRef2.element = iOptInt2;
                }
            });
        }
        if (jSONObject != null) {
            jSONObject.put("show_time", intRef.element);
        }
        JSONObject componentData = getComponentData();
        if (componentData != null) {
            iOptInt = componentData.optInt("show_seconds");
        } else {
            iOptInt = 0;
        }
        if (jSONObject != null) {
            jSONObject.put("click_time", (System.currentTimeMillis() - this.startRenderTime) - (iOptInt * 1000));
        }
        return jSONObject;
    }

    private final JSONObject wrapAdLogParams(JSONObject jSONObject) throws JSONException {
        String strOptString;
        JSONArray trackUrlList;
        String strOptString2;
        String strOptString3 = jSONObject.optString("label");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("has_ad_info", true);
        JSONObject jSONObject3 = this.adInfo;
        String strOptString4 = null;
        if (jSONObject3 != null) {
            strOptString4 = jSONObject3.optString("cid");
        }
        String str = "";
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        jSONObject2.put("creative_id", strOptString4);
        JSONObject jSONObject4 = this.adInfo;
        if (jSONObject4 == null || (strOptString = jSONObject4.optString("group_id")) == null) {
            strOptString = "";
        }
        jSONObject2.put("group_id", strOptString);
        JSONObject jSONObject5 = this.adInfo;
        if (jSONObject5 != null && (strOptString2 = jSONObject5.optString("log_extra")) != null) {
            str = strOptString2;
        }
        jSONObject2.put("log_extra", str);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "originParams.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.opt(next));
        }
        if (Intrinsics.areEqual(strOptString3, "click") && (trackUrlList = getTrackUrlList()) != null && trackUrlList.length() > 0) {
            jSONObject2.put("track_label", "click");
            jSONObject2.put("track_url_list", trackUrlList);
        }
        return jSONObject2;
    }

    private final void callJSB(final String str, JSONObject jSONObject) {
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progressBtn: callJSB, name: ");
        sb.append(str);
        sb.append(", params: ");
        sb.append(jSONObject);
        sHLogger.logI(StringBuilderCache.release(sb));
        JSBHandler jSBHandler$sheo_core_release = this.engine.getJSBHandler$sheo_core_release();
        if (jSBHandler$sheo_core_release != null) {
            jSBHandler$sheo_core_release.handleJSB(str, jSONObject, new JSBResult() { // from class: com.bytedance.android.ad.sheo.components.progressbar.BusinessHelper.callJSB.1
                @Override // com.bytedance.android.ad.sheo.JSBResult
                public void onResult(JSONObject jSONObject2) {
                    SHLogger sHLogger2 = SHLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("progressBtn: callJSBResult,name: ");
                    sb2.append(str);
                    sb2.append(", data: ");
                    sb2.append(jSONObject2);
                    sHLogger2.logI(StringBuilderCache.release(sb2));
                }
            });
        }
    }

    public static final void setClickListener$lambda$2(BusinessHelper this$0, View view) throws JSONException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDownloadType()) {
            SHLogger.INSTANCE.logI("progressBtn: OnClick Download");
            this$0.callJSB("mannor.downloadAppAd", this$0.buildDownloadParams());
            return;
        }
        if (this$0.isLiveType()) {
            SHLogger sHLogger = SHLogger.INSTANCE;
            sHLogger.logI("progressBtn: OnClick Live");
            this$0.callJSB("mannor.clickCard", this$0.buildLiveParams());
            if (this$0.useAtp()) {
                sHLogger.logI("progressBtn: live sendMannorEvent");
                this$0.sendMannorEvent("button", "click", this$0.buildCommonParams());
                return;
            }
            sHLogger.logI("progressBtn: click live sendClickAdLog");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("label", "click");
            jSONObject.put("tag", "draw_ad");
            jSONObject.put("extParam", this$0.buildCommonParams());
            this$0.sendClickAdLog(jSONObject);
            return;
        }
        SHLogger sHLogger2 = SHLogger.INSTANCE;
        sHLogger2.logI("progressBtn: OnClick Business");
        JSONObject jSONObjectBuildCommonParams = this$0.buildCommonParams();
        this$0.callJSB("mannor.feedLearnMoreButtonClick", jSONObjectBuildCommonParams);
        if (this$0.useAtp()) {
            sHLogger2.logI("progressBtn: click business sendMannorEvent");
            this$0.sendMannorEvent("button", "click", jSONObjectBuildCommonParams);
            return;
        }
        sHLogger2.logI("progressBtn: click business sendClickAdLog");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("label", "click");
        jSONObject2.put("tag", "draw_ad");
        jSONObject2.put("extParam", jSONObjectBuildCommonParams);
        this$0.sendClickAdLog(jSONObject2);
    }

    private final void sendMannorEvent(String str, String str2, JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectOptJSONObject.opt(next);
                if (!(objOpt instanceof JSONObject) && !(objOpt instanceof JSONArray)) {
                    jSONObject2.put(next, jSONObjectOptJSONObject);
                } else {
                    jSONObject2.put(next, objOpt.toString());
                }
            }
        }
        jSONObject.put("ad_extra_data", jSONObject2);
        SHLogger sHLogger = SHLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("progressBtn: sendMannorEvent: ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(jSONObject);
        sHLogger.logI(StringBuilderCache.release(sb));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("eventAreaKey", str);
        jSONObject3.put("eventNameKey", str2);
        jSONObject3.put("extraData", jSONObject);
        callJSB("mannor.sendMannorEvent", jSONObject3);
    }
}
