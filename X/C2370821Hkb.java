package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/* renamed from: X.1Hkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370821Hkb extends C2371091Hl2 {
    public String LIZIZ = "";

    public String LIZJ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZLLL() {
        try {
            JsonElement jsonElement = new JsonParser().parse(LIZJ());
            if (jsonElement instanceof JsonObject) {
                return jsonElement.getAsJsonObject();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.tex70", "gjob", "java/lang/Exception", ProfileManager.VERSION);
            C2370841Hkd.LIZJ("getJsonObject failed", e);
            return null;
        }
    }

    public static C2371041Hkx LIZ(JsonObject jsonObject, long j) {
        C2371041Hkx c2371041Hkx = new C2371041Hkx();
        synchronized (c2371041Hkx) {
            c2371041Hkx.LIZJ = false;
            c2371041Hkx.LIZLLL = jsonObject;
        }
        c2371041Hkx.LIZ = j;
        return c2371041Hkx;
    }

    public static C2371051Hky LIZIZ(C681402eX c681402eX, long j) {
        C2371051Hky c2371051Hky = new C2371051Hky();
        synchronized (c2371051Hky) {
            c2371051Hky.LIZJ = false;
            c2371051Hky.LIZLLL = c681402eX;
        }
        c2371051Hky.LIZ = j;
        return c2371051Hky;
    }
}
