package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IPW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPW {
    public final Map<Integer, C0IPX> LIZ = new HashMap();
    public final Map<Integer, C0IPX> LIZIZ = new HashMap();

    public final synchronized boolean LIZIZ() {
        return ((HashMap) this.LIZIZ).isEmpty();
    }

    public final synchronized void LIZJ() {
        ((HashMap) this.LIZ).clear();
        ((HashMap) this.LIZIZ).clear();
    }

    public final synchronized String LIZLLL(int i) {
        Iterator it;
        JSONArray jSONArray = new JSONArray();
        if (i == 0) {
            it = ((HashMap) this.LIZ).entrySet().iterator();
        } else if (i == 1) {
            it = ((HashMap) this.LIZIZ).entrySet().iterator();
        } else {
            it = null;
        }
        if (it == null) {
            return null;
        }
        while (it.hasNext()) {
            C0IPX c0ipx = (C0IPX) ((Map.Entry) it.next()).getValue();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c0ipx.LIZ);
                jSONObject.put("start", c0ipx.LIZIZ);
                jSONObject.put("duration", c0ipx.LIZJ);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.TEMonitorFilterMgr", "serializeMap", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONArray.toString();
    }

    public final synchronized void LIZ(int i, C0IPX c0ipx) {
        ((HashMap) this.LIZ).put(Integer.valueOf(i), c0ipx);
    }
}
