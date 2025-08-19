package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0emX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106140emX extends AbstractC1106090emS {
    public static final C1106140emX LIZ = new C1106140emX();

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        try {
            String.valueOf(jSONObject);
            jSONObject2.put("data", new JSONObject());
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.luc55", "dorea1pr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }
}
