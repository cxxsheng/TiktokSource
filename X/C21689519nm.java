package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.ss.android.common.applog.AppLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21689519nm {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final C21689519nm LIZ = new C21689519nm();
    public static final C21689419nl LIZLLL = new InterfaceC21655219iF() { // from class: X.19nl
        @Override // X.InterfaceC21655219iF
        public final void LIZ(long j, String str, JSONObject jSONObject) {
        }

        @Override // X.InterfaceC21655219iF
        public void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        }

        @Override // X.InterfaceC21655219iF
        public final void LIZIZ(long j) throws JSONException {
            String currentSessionId = AppLog.getCurrentSessionId();
            if (currentSessionId == null) {
                currentSessionId = "";
            }
            C21689519nm.LIZIZ(currentSessionId);
        }
    };
    public static final C21689619nn LJ = new InterfaceC21672819l5() { // from class: X.19nn
        @Override // X.InterfaceC21672819l5
        public final void LIZLLL(long j, String str, JSONObject jSONObject) {
        }

        @Override // X.InterfaceC21672819l5
        public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        }

        @Override // X.InterfaceC21672819l5
        public final void LJ(long j, String str) throws JSONException {
            C21689519nm.LIZIZ(str);
        }
    };

    public final String LIZ() {
        boolean z;
        synchronized (this) {
            if (!LIZIZ) {
                String currentSessionId = AppLog.getCurrentSessionId();
                if (currentSessionId == null) {
                    currentSessionId = "";
                }
                if (currentSessionId.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    LIZJ = false;
                    AppLog.addSessionHook(LIZLLL);
                } else {
                    LIZJ = true;
                    com.bytedance.applog.AppLog.addSessionHook(LJ);
                }
                LIZIZ = true;
            }
        }
        if (LIZJ) {
            String sessionId = com.bytedance.applog.AppLog.getSessionId();
            if (sessionId == null) {
                return "";
            }
            return sessionId;
        }
        String currentSessionId2 = AppLog.getCurrentSessionId();
        if (currentSessionId2 != null) {
            return currentSessionId2;
        }
        return "";
    }

    public static void LIZIZ(String str) throws JSONException {
        if (str == null || str.length() == 0 || AppMonitor.INSTANCE.isAppBackground()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", str);
        EventCenter.enqueueEvent(new Event("onEcomVirtualWordSessionIdRefresh", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
    }
}
