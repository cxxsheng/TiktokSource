package X;

import com.bytedance.android.ec.opt.session.model.StageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592120N4d {
    public final String LIZ;
    public final String LIZIZ;
    public StageType LIZJ;
    public final Map<String, Object> LIZLLL;

    public final Map<String, Object> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZLLL);
        linkedHashMap.put("stage", this.LIZ);
        String strName = this.LIZJ.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        linkedHashMap.put("stage_type", lowerCase);
        linkedHashMap.put("timestamp", this.LIZIZ);
        return linkedHashMap;
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            C494901pY.LIZ(jSONObject, C599602Fj.LIZIZ(this.LIZLLL));
            jSONObject.putOpt("stage", this.LIZ);
            String strName = this.LIZJ.name();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            jSONObject.putOpt("stage_type", lowerCase);
            Result.m1866constructorimpl(jSONObject.putOpt("timestamp", this.LIZIZ));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.mo.ECPerfStageData", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public final void LIZJ(Map d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.LIZLLL.putAll(d);
    }

    public C592120N4d(String stage, String timestamp) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.LIZ = stage;
        this.LIZIZ = timestamp;
        this.LIZJ = StageType.NORMAL;
        this.LIZLLL = new LinkedHashMap();
    }
}
