package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.bdp.appbase.base.event.BdpAppEventReportRules;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: X.12ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19824712ag extends C19824812ah {
    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final void flush() {
        AppLog.flush();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final ArrayList<String> getCommonParamsList() {
        C19825012aj c19825012aj = C19824912ai.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C19825012aj c19825012aj2 = C19824912ai.LIZ;
        C19825012aj c19825012aj3 = (C19825012aj) settingsManager.getValueSafely("bdp_append_common_bdplog", C19825012aj.class, c19825012aj2);
        if (c19825012aj3 != null) {
            c19825012aj2 = c19825012aj3;
        }
        ArrayList<String> arrayListLIZ = c19825012aj2.LIZ();
        if (arrayListLIZ == null) {
            arrayListLIZ = new ArrayList<>();
        }
        ArrayList<String> arrayList = new ArrayList<>(arrayListLIZ);
        arrayList.add("mp_recommend");
        arrayList.add("click_position");
        arrayList.add("click_icon_type");
        arrayList.add("icon_link_type");
        arrayList.add("shelf_card_num");
        arrayList.add("coexist_module");
        arrayList.add("qrcode_type");
        arrayList.add("siderbar_card_type");
        arrayList.add("siderbar_card_position");
        return arrayList;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final void sendEventV3(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
            new StringBuilder();
            JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).getAsJsonObject();
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setPrettyPrinting();
            bdpLogService.i("tma_AppLogHandler", O.C(str, "=============================\n", GsonProtectorUtils.toJson(gsonBuilder.create(), (JsonElement) asJsonObject)));
        }
        if (BdpAppEventReportRules.check(str, jSONObject)) {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.miniapp_impl.bdp.service.event.BdpEventServiceImpl", "com.ss.android.ugc.aweme.miniapp_impl.bdp.service.event.BdpEventServiceImpl", "sendEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        } else {
            BdpLogger.i("Event", "#flush", "(2)", str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        bizPathTimeline(str, jSONObject);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final void activeUploadAlog(long j, long j2, String str) {
        ApmAgent.activeUploadAlog(ALog.sConfig.getLogDirPath(), j, j2, str, new IALogActiveUploadObserver() { // from class: X.12ak
            @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
            public final void flushAlogDataToFile() {
                ALog.asyncFlush();
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpEventService
    public final void sendEventV1(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append(str);
        sb.append(", tag: ");
        sb.append(str2);
        sb.append(", label: ");
        sb.append(str3);
        sb.append(", value: ");
        sb.append(j);
        sb.append(", ext_value: ");
        sb.append(j2);
        sb.append(", ext_json: ");
        sb.append(jSONObject);
        bdpLogService.i("tma_AppLogHandler", StringBuilderCache.release(sb));
        TeaAgent.onEvent((Context) null, str, str2, str3, j, j2, jSONObject);
    }
}
