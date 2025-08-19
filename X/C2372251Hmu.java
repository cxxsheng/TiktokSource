package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372251Hmu {
    public final ConcurrentHashMap<String, C2372261Hmv> LIZ = new ConcurrentHashMap<>();
    public final C2372261Hmv LIZIZ = new C2372261Hmv();

    public final JSONObject LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C2372271Hmw> entry : C2372271Hmw.LJFF.entrySet()) {
            C2372271Hmw value = entry.getValue();
            C2372261Hmv c2372261Hmv = this.LIZ.get(entry.getKey());
            if (c2372261Hmv == null) {
                c2372261Hmv = new C2372261Hmv();
                this.LIZ.put(entry.getKey(), c2372261Hmv);
            }
            value.LIZLLL(this.LIZIZ);
            try {
                jSONObject.put(entry.getKey(), LIZ(c2372261Hmv));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.v.ViewSubTypeReporter", "oend", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public final JSONObject LIZ(C2372261Hmv c2372261Hmv) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("created", this.LIZIZ.LIZ);
        jSONObject.put("attached", this.LIZIZ.LIZIZ);
        jSONObject.put("detached", this.LIZIZ.LIZJ);
        jSONObject.put("destoryed", this.LIZIZ.LIZLLL);
        jSONObject.put("created_main", this.LIZIZ.LJ);
        jSONObject.put("created_diff", this.LIZIZ.LIZ - c2372261Hmv.LIZ);
        jSONObject.put("attached_diff", this.LIZIZ.LIZIZ - c2372261Hmv.LIZIZ);
        jSONObject.put("detached_diff", this.LIZIZ.LIZJ - c2372261Hmv.LIZJ);
        jSONObject.put("destoryed_diff", this.LIZIZ.LIZLLL - c2372261Hmv.LIZLLL);
        jSONObject.put("created_main_diff", this.LIZIZ.LJ - c2372261Hmv.LJ);
        return jSONObject;
    }
}
