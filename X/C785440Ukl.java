package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0Ukl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785440Ukl {
    public static JSONObject LIZ(String str) {
        Object objCreateFailure;
        if (str == null) {
            return new JSONObject();
        }
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.mar.cou30", "safpa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new JSONObject();
        }
        return (JSONObject) objCreateFailure;
    }
}
