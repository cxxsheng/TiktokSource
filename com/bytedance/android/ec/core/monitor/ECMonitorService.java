package com.bytedance.android.ec.core.monitor;

import android.content.Context;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECMonitorService implements IECMonitorService {
    public static final Companion Companion = new Companion();
    public volatile boolean isInitialized;

    public final synchronized void initMonitor(Function0<Unit> function0) {
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        Context applicationContext = eCAppInfoService.getApplicationContext();
        if (!this.isInitialized && applicationContext != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("device_id", eCAppInfoService.getServerDeviceId());
            jSONObject.put("host_aid", eCAppInfoService.getAppId());
            jSONObject.put("sdk_version", 39600);
            jSONObject.put("channel", eCAppInfoService.getChannel());
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, eCAppInfoService.getAppVersion());
            jSONObject.put("app_version_name", eCAppInfoService.getAppVersionName());
            jSONObject.put("update_version_code", eCAppInfoService.getUpdateVersionCode());
            SDKMonitorUtils.initMonitor(applicationContext, "6688", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0D42
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final String getSessionId() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public final Map<String, String> getCommonParams() {
                    Pair[] pairArr = new Pair[1];
                    String appId = ECAppInfoService.INSTANCE.getAppId();
                    if (appId == null) {
                        appId = "";
                    }
                    pairArr[0] = new Pair("host_aid", appId);
                    return MapsKt__MapsKt.mutableMapOf(pairArr);
                }
            });
            Npth.registerSdk(6688, String.valueOf(39600));
            this.isInitialized = true;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void customErrorMonitor(String event, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        ECBusinessMonitor.INSTANCE.reportCustomMonitorEvent(event, params);
    }

    public final void mergeJSONObject(JSONObject jSONObject, List<? extends JSONObject> list) throws JSONException {
        Iterator<String> itKeys;
        for (JSONObject jSONObject2 : list) {
            if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject2.optString(next);
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        jSONObject.put(next, strOptString);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void lynxErrorMonitor(String url, String errorDesc, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        ECBusinessMonitor.INSTANCE.monitorLynxError(url, errorDesc, str, str2);
    }

    public final void realMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        SDKMonitorUtils.getInstance("6688").monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        postMonitorV3Event(str, jSONObject, jSONObject2, jSONObject3);
    }

    public static final class Companion {
        public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            Intrinsics.checkNotNullParameter(serviceName, "serviceName");
            IECMonitorService iECMonitorService = (IECMonitorService) ECServiceManager.INSTANCE.getService(IECMonitorService.class);
            if (iECMonitorService != null) {
                iECMonitorService.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
            }
        }
    }

    private final void postMonitorV3Event(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        Single.fromCallable(new Callable(this) { // from class: X.0D41
            public final /* synthetic */ ECMonitorService b;

            {
                this.b = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    ECEventService eCEventService = ECEventService.INSTANCE;
                    String str2 = str;
                    JSONObject jSONObject4 = new JSONObject();
                    this.b.mergeJSONObject(jSONObject4, CollectionsKt__CollectionsKt.listOf((Object[]) new JSONObject[]{jSONObject, jSONObject2, jSONObject3}));
                    jSONObject4.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    jSONObject4.put("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
                    eCEventService.logV3(str2, jSONObject4);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ECMonitorService$postMonitorV3Event$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("post event failed: ");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    return 0;
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void monitorEvent(final String serviceName, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Single.fromCallable(new Callable() { // from class: X.0CfW
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (this.a.isInitialized) {
                    this.a.realMonitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
                } else {
                    final ECMonitorService eCMonitorService = this.a;
                    final String str = serviceName;
                    final JSONObject jSONObject4 = jSONObject;
                    final JSONObject jSONObject5 = jSONObject2;
                    final JSONObject jSONObject6 = jSONObject3;
                    eCMonitorService.initMonitor(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.monitor.ECMonitorService$monitorEvent$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            eCMonitorService.realMonitorEvent(str, jSONObject4, jSONObject5, jSONObject6);
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void schemaMonitor(String str, String destPage, String schema, Map<String, String> checkParams) {
        Intrinsics.checkNotNullParameter(destPage, "destPage");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : checkParams.entrySet()) {
            arrayList.add(new ECSchemaCheckHelper.CheckParam(entry.getKey(), entry.getValue()));
        }
        ECSchemaCheckHelper.INSTANCE.checkSchemaParams(schema, str, destPage, arrayList);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void schemaMonitorExtra(String schema, String str, String str2, Map<String, String> checkParams, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(checkParams, "checkParams");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : checkParams.entrySet()) {
            arrayList.add(new ECSchemaCheckHelper.CheckParam(entry.getKey(), entry.getValue()));
        }
        ECSchemaCheckHelper.INSTANCE.checkSchemaParmasExtra(schema, str, str2, arrayList, map);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void apiResponseMonitor(String path, String logId, String errorKeyName, String checkRule, String str, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(errorKeyName, "errorKeyName");
        Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        ECBusinessMonitor.INSTANCE.monitorApiResponseWithWrongField(path, logId, errorKeyName, checkRule, str, map);
    }

    @Override // com.bytedance.android.ec.host.api.core.api.IECMonitorService
    public void paramsMonitor(String str, String str2, String errorKeyName, String checkRule, String str3, String str4) {
        Intrinsics.checkNotNullParameter(errorKeyName, "errorKeyName");
        Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        ECBusinessMonitor.INSTANCE.monitorParamsError(str, str2, errorKeyName, checkRule, str3, str4);
    }
}
