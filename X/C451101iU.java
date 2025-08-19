package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.01iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C451101iU {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        Object objCreateFailure;
        String strOptString;
        if (str == null) {
            return "";
        }
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.uti.com135", "gtabty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null || (strOptString = jSONObject.optString("comment_tab_type")) == null) {
            return "0";
        }
        return strOptString;
    }
}
