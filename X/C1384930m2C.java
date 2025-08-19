package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0m2C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384930m2C {
    public static final void LIZ(InterfaceC720000S5z interfaceC720000S5z, C1384940m2D c1384940m2D) throws JSONException {
        Intrinsics.checkNotNullParameter(interfaceC720000S5z, "<this>");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", c1384940m2D.LIZLLL());
            jSONObject.put("type", c1384940m2D.LJFF());
            jSONObject.put("id", c1384940m2D.LIZIZ());
            jSONObject.put("status", c1384940m2D.LJ());
            jSONObject.put("keyword", c1384940m2D.LIZJ());
            jSONObject.put(MiPushMessage.KEY_EXTRA, c1384940m2D.LIZ());
            String strLJI = c1384940m2D.LJI();
            if (strLJI != null) {
                jSONObject.put("sec_uid", strLJI);
            }
            interfaceC720000S5z.z90("editor.onMentionResponse", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.tex.con4.tex63", "omencho", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
