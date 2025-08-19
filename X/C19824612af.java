package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19824612af implements IECHostLogService {
    public static final C19824612af LIZ = new C19824612af();

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void monitorALog(Exception exc) {
        CrashlyticsWrapper.catchException(exc);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void setAbSDKVersion(String str) {
        IECHostLogService.DefaultImpls.setAbSDKVersion(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final String addCommonParams(String str, boolean z) {
        return IECHostLogService.DefaultImpls.addCommonParams(this, str, z);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void logV3(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, params, "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.log.ECLog", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.log.ECLog", "logV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
        C1271630j5S.monitorCommonLog(str, str2, jSONObject);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void uploadExceptionInfo(long j, long j2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ALog.sConfig != null && !TextUtils.isEmpty(ALog.sConfig.getLogDirPath())) {
            long j3 = 1000;
            ApmAgent.activeUploadAlog(ALog.sConfig.getLogDirPath(), j / j3, j2 / j3, scene, new IALogActiveUploadObserver() { // from class: X.02bm
                @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                public final void flushAlogDataToFile() throws InterruptedException {
                    try {
                        ALog.syncFlush();
                        Thread.sleep(1000L);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.log.ECLog$uploadExceptionInfo$1", "flushAlogDataToFile", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void logAdTrack(String trackLabel, List<String> list, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C12YV.LIZLLL(trackLabel, list, l, str);
    }

    @Override // com.bytedance.android.ec.host.api.log.IECHostLogService
    public final void logV1(Context context, String eventName, String labelName, String value, long j, JSONObject ext_json) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(ext_json, "ext_json");
        C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ(eventName, labelName, value, null, String.valueOf(j), null, Boolean.FALSE, null);
        c19818112ZcLIZJ.LJIIJ(ext_json);
        c19818112ZcLIZJ.LJIIIZ();
    }
}
