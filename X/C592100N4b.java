package X;

import com.bytedance.android.ec.opt.session.model.StageType;
import com.bytedance.android.ec.opt.session.settings.ECPerfSettings;
import com.bytedance.android.ec.opt.session.settings.ParamsExtractRule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0N4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592100N4b {
    public final C592110N4c LIZ;
    public String LIZIZ;

    public final synchronized C592110N4c LIZ() {
        return this.LIZ.LIZ(null);
    }

    public final void LIZIZ() {
        C592110N4c c592110N4cLIZ = LIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : ((LinkedHashMap) c592110N4cLIZ.LIZIZ).entrySet()) {
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : ((LinkedHashMap) c592110N4cLIZ.LIZ).entrySet()) {
                jSONObject.putOpt((String) entry2.getKey(), entry2.getValue());
            }
            jSONObject.putOpt("type", "PERFORMANCE_LOG");
            Result.m1866constructorimpl(jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.mo.ECPerfSessionData", "toReportJSON", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_perf_secondary_page", jSONObject, "com.bytedance.android.ec.opt.session.ECPerfSession", "com.bytedance.android.ec.opt.session.ECPerfSession", "report", "()V", "0");
    }

    public C592100N4b(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C592110N4c c592110N4c = new C592110N4c();
        this.LIZ = c592110N4c;
        this.LIZIZ = "0";
        c592110N4c.LIZ.put("session_id", id);
        c592110N4c.LIZ.put("stage", "Unknown");
        c592110N4c.LIZ.put("has_leave", this.LIZIZ);
    }

    public final void LIZJ(String str, C592120N4d c592120N4d) {
        Object objLIZJ;
        String strReplace$default;
        try {
            List<ParamsExtractRule> list = (List) ((Map) ECPerfSettings.LIZJ.getValue()).get(str);
            Unit unit = null;
            if (list != null) {
                for (ParamsExtractRule paramsExtractRule : list) {
                    String redirectName = paramsExtractRule.getRedirectName();
                    if (redirectName == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append('_');
                        String keyPath = paramsExtractRule.getKeyPath();
                        if (keyPath != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(keyPath, ".", "_", false, 4, (Object) null);
                        } else {
                            strReplace$default = null;
                        }
                        sb.append(strReplace$default);
                        redirectName = StringBuilderCache.release(sb);
                    }
                    Object objLIZ = AnonymousClass0297.LIZ(paramsExtractRule, c592120N4d.LIZIZ());
                    if (objLIZ != null && (objLIZJ = AnonymousClass0297.LIZJ(paramsExtractRule, objLIZ)) != null) {
                        this.LIZ.LIZIZ.put(redirectName, objLIZJ);
                        Integer addCommonParams = paramsExtractRule.getAddCommonParams();
                        if (addCommonParams != null && addCommonParams.intValue() == 1) {
                            this.LIZ.LIZ.put(redirectName, objLIZJ);
                        }
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.ECPerfSession", "updateCommon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LIZ.LIZ.put("stage", str);
        this.LIZ.LIZ.put("has_leave", this.LIZIZ);
        this.LIZ.LIZ.put("P_" + str + "_timestamp", c592120N4d.LIZIZ);
        if (c592120N4d.LIZJ != StageType.VIRTUAL && !this.LIZ.LIZ.containsKey("start_time")) {
            this.LIZ.LIZ.put("start_time", c592120N4d.LIZIZ);
        }
    }
}
