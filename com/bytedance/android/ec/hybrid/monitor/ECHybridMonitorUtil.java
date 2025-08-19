package com.bytedance.android.ec.hybrid.monitor;

import X.C0N50;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECHybridMonitorUtil {
    public static final ECHybridMonitorUtil INSTANCE = new ECHybridMonitorUtil();
    public static volatile boolean LIZ;

    static {
        new ArrayList();
    }

    public static void LIZ(String errorType, String errorReason, String str) {
        C0N50 iHybridHostEventService;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorReason, "errorReason");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PushMessageHelper.ERROR_TYPE, errorType);
            jSONObject.put("error_reason", errorReason);
            if (str != null) {
                jSONObject.put("detail", str);
            }
            iHybridHostEventService.logV3("ec_hybrid_error", jSONObject);
        }
    }

    public static void LJ(Integer num, String schemaType, String str) throws JSONException {
        C0N50 iHybridHostEventService;
        Intrinsics.checkNotNullParameter(schemaType, "schemaType");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(PushMessageHelper.ERROR_TYPE, "create");
            jSONObject.putOpt("error_code", num);
            jSONObject.putOpt(PushMessageHelper.ERROR_MESSAGE, str);
            jSONObject.putOpt("schema_type", schemaType);
            iHybridHostEventService.logV3("ec_mall_lynx_card_preload_error", jSONObject);
        }
    }

    public static void LJFF(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        SDKMonitorUtils.getInstance("6688").monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        Single.fromCallable(new Callable() { // from class: X.0MxF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C0N50 iHybridHostEventService;
                Iterator<String> itKeys;
                try {
                    IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                    if (iHybridHostServiceObtainECHostService == null || (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) == null) {
                        return null;
                    }
                    String str2 = str;
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONObject;
                    JSONObject jSONObject6 = jSONObject2;
                    JSONObject jSONObject7 = jSONObject3;
                    ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
                    List<JSONObject> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new JSONObject[]{jSONObject5, jSONObject6, jSONObject7});
                    eCHybridMonitorUtil.getClass();
                    for (JSONObject jSONObject8 : listListOf) {
                        if (jSONObject8 != null && (itKeys = jSONObject8.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String strOptString = jSONObject8.optString(next);
                                Intrinsics.checkNotNull(strOptString);
                                if (strOptString.length() > 0) {
                                    jSONObject4.put(next, strOptString);
                                }
                            }
                        }
                    }
                    jSONObject4.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    jSONObject4.put("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
                    iHybridHostEventService.logV3(str2, jSONObject4);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.mon.ECHybridMonitorUtil$postMonitorV3Event$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    return Unit.INSTANCE;
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    public static void LIZIZ(int i, int i2, String eventType, String schemaType, String pageName) throws JSONException {
        C0N50 iHybridHostEventService;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(schemaType, "schemaType");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("event_type", eventType);
            jSONObject.putOpt("result", Integer.valueOf(i));
            jSONObject.putOpt("schema_type", schemaType);
            jSONObject.putOpt("failed_reason", Integer.valueOf(i2));
            jSONObject.putOpt("page_name", pageName);
            iHybridHostEventService.logV3("ec_mall_lynx_card_pre_view", jSONObject);
        }
    }

    public static void LIZJ(String eventType, String state, boolean z, String schemaType, boolean z2) throws JSONException {
        C0N50 iHybridHostEventService;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(schemaType, "schemaType");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("event_type", eventType);
            jSONObject.putOpt("state", state);
            jSONObject.putOpt("scene_type", "");
            jSONObject.putOpt("schema_type", schemaType);
            jSONObject.putOpt("isCache", Boolean.valueOf(z));
            jSONObject.putOpt("isScrolled", Boolean.valueOf(z2));
            iHybridHostEventService.logV3("ec_mall_lynx_card_preload", jSONObject);
        }
    }
}
