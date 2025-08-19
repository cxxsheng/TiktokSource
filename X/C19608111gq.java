package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.11gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19608111gq extends C19605011gL<C19721311z6> {
    public final String LIZIZ() {
        String str;
        Map<String, String> map = this.LIZ;
        if (map == null || (str = map.get("enter_method")) == null) {
            return "";
        }
        return str;
    }

    public final String LIZJ() {
        Object objCreateFailure;
        String str;
        Object obj = "";
        try {
            Map<String, String> map = this.LIZ;
            if (map == null || (str = map.get("traffic_extra")) == null) {
                str = "";
            }
            objCreateFailure = new JSONObject(str).optString("is_other_channel");
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.fi.tra29", "gisotcha2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
