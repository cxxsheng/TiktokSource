package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GLU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLU {
    public final List<C0GLW> LIZ = new ArrayList();

    public final void LIZ(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("interface");
                    C1G59.LIZLLL(C418520GMl.LIZIZ, "EditEffectMessageHandler", O.C("onMessageReceived::interfaceName=", strOptString, ", json=", str));
                    for (C0GLW c0glw : this.LIZ) {
                        Intrinsics.checkNotNull(strOptString);
                        c0glw.LIZ(strOptString, jSONObject);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.mes.edi26", "h", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
