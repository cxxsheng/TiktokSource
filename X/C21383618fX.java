package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21383618fX {
    public final InterfaceC21383918fa LIZ;
    public final InterfaceC21385618fr LIZIZ;
    public final InterfaceC279890ArI LIZJ;

    public final Map<String, Object> LIZ() {
        HashMap map = new HashMap();
        InterfaceC21385618fr interfaceC21385618fr = this.LIZIZ;
        if (interfaceC21385618fr != null) {
            map.put("lynx_url", interfaceC21385618fr.getLynxUrl());
            map.put("session_id", this.LIZIZ.getSessionId());
        }
        map.put("sdk_version", "7.2.4");
        return map;
    }

    public final void LIZLLL(JSONArray jSONArray) {
        if (this.LIZ != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("list", jSONArray);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.j.AdInnerActionDelegate", "setSafeArea", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZ.sendEvent("registerSafeArea", jSONObject);
        }
    }

    public final void LIZJ(String str, Map<String, Object> map) {
        InterfaceC279890ArI interfaceC279890ArI = this.LIZJ;
        if (interfaceC279890ArI != null) {
            interfaceC279890ArI.LIZ(str, "draw_ad", "innovation_ad", map);
        }
    }

    public C21383618fX(InterfaceC21385618fr interfaceC21385618fr, InterfaceC21383918fa interfaceC21383918fa, InterfaceC279890ArI interfaceC279890ArI) {
        this.LIZIZ = interfaceC21385618fr;
        this.LIZ = interfaceC21383918fa;
        this.LIZJ = interfaceC279890ArI;
    }

    public final void LIZIZ(int i, int i2, int i3, int i4, String str) throws JSONException {
        if (this.LIZ != null && !TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_name", str);
                jSONObject.put("left", i);
                jSONObject.put("top", i2);
                jSONObject.put("right", i3);
                jSONObject.put("bottom", i4);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.j.AdInnerActionDelegate", "sendAnchorChange", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZ.sendEvent("anchor_change_event", jSONObject);
        }
    }
}
