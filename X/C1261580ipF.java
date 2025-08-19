package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ipF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261580ipF {
    public final long LIZ;
    public final long LIZIZ;
    public final AbstractC1261590ipG LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final Map<String, String> LJFF;

    public final Object LIZIZ() {
        AbstractC1261590ipG abstractC1261590ipG = this.LIZJ;
        if (abstractC1261590ipG != null) {
            return abstractC1261590ipG;
        }
        String str = this.LIZLLL;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = this.LJ;
        if (jSONObject != null) {
            return jSONObject;
        }
        return null;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tag", this.LIZ);
            jSONObject.put("time", this.LIZIZ);
            AbstractC1261590ipG abstractC1261590ipG = this.LIZJ;
            if (abstractC1261590ipG != null) {
                if (abstractC1261590ipG instanceof AbstractC1267670iz4) {
                    jSONObject.put("value", ((AbstractC1267670iz4) abstractC1261590ipG).LIZIZ);
                } else if (abstractC1261590ipG instanceof C1267860izN) {
                    jSONObject.put("value", ((C1267860izN) abstractC1261590ipG).LIZIZ);
                } else {
                    jSONObject.put("value", abstractC1261590ipG.LIZ());
                }
            }
            String str = this.LIZLLL;
            if (str != null) {
                jSONObject.put("value", str);
            }
            JSONObject jSONObject2 = this.LJ;
            if (jSONObject2 != null) {
                jSONObject.put("value", jSONObject2);
            }
            if (this.LJFF != null) {
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry<String, String> entry : this.LJFF.entrySet()) {
                    jSONObject3.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject3);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.sto1.Event", "enc", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public C1261580ipF(long j, long j2, String str, Map<String, String> map) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZLLL = str;
        this.LJFF = map;
    }

    public C1261580ipF(long j, long j2, AbstractC1261590ipG abstractC1261590ipG, Map<String, String> map) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = abstractC1261590ipG;
        this.LJFF = map;
    }

    public C1261580ipF(long j, long j2, JSONObject jSONObject, Map<String, String> map) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LJ = jSONObject;
        this.LJFF = map;
    }
}
