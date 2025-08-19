package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0iKN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242440iKN {
    public static JSONObject LIZ() {
        Object objCreateFailure;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authMap", C21733319uq.LIZ());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            C2401361Isl.LIZ(jSONObject2, jSONObject3);
            C2401381Isn.LIZ(jSONObject2, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("limitToCondition", jSONObject2);
            jSONObject4.put("conditions", jSONObject3);
            jSONObject.put("limit", jSONObject4);
            objCreateFailure = jSONObject.put("version", "1.0");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.sto.aut.cer10", "gceraut1i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        return jSONObject;
    }
}
