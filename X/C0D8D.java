package X;

import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D8D, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8D {
    public static void LIZ(ECBaseBridgeMethod.IReturn iReturn, String errMsg, JSONObject data) {
        Intrinsics.checkNotNullParameter(iReturn, "<this>");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("code", 0);
            jSONObject.putOpt("status", 2);
            jSONObject.putOpt("errorMessage", errMsg);
            Result.m1866constructorimpl(jSONObject.putOpt("data", data));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat26", "ofin1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
