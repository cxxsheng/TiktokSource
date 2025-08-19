package com.bytedance.android.ec.sdk.helper;

import X.C350780DiL;
import X.InterfaceC351340DjF;
import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECEventService implements IECHostLogService {
    public static final ECEventService INSTANCE = new ECEventService();

    private final IECHostLogService getRealService() {
        return ECBaseHostService.INSTANCE.getIECHostLogService();
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    @Deprecated(message = "use ECLogService instead.")
    public void monitorALog(Exception exc) {
        getRealService().monitorALog(exc);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public void setAbSDKVersion(String abSDKVersion) {
        Intrinsics.checkNotNullParameter(abSDKVersion, "abSDKVersion");
        getRealService().setAbSDKVersion(abSDKVersion);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public String addCommonParams(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        return getRealService().addCommonParams(url, z);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public void logV3(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC351340DjF> it = C350780DiL.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(eventName, params);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.sd.h.ece10", "oinj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        getRealService().logV3(eventName, params);
        ECEventHook.INSTANCE.getClass();
        Iterator it2 = CollectionsKt___CollectionsKt.toMutableList((Collection) ECEventHook.LIZ).iterator();
        while (it2.hasNext()) {
            ((IECEventHookPlugin) it2.next()).onLogV3(eventName, params);
        }
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
        getRealService().monitorCommonLog(str, str2, jSONObject);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public void uploadExceptionInfo(long j, long j2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        getRealService().uploadExceptionInfo(j, j2, scene);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public void logAdTrack(String trackLabel, List<String> list, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        getRealService().logAdTrack(trackLabel, list, l, str);
    }

    public final void logV3(String eventName, JSONObject params, String btm, PageFinder pageFinder) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(btm, pageFinder).entrySet()) {
            params.putOpt(entry.getKey(), entry.getValue());
        }
        logV3(eventName, params);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public void logV1(Context context, String eventName, String labelName, String value, long j, JSONObject ext_json) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(ext_json, "ext_json");
        getRealService().logV1(context, eventName, labelName, value, j, ext_json);
    }
}
