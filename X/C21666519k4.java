package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21666519k4 extends AbstractC21665319js {
    public Integer A;
    public String B;
    public String C;
    public Integer D;
    public String E;
    public long x;
    public long y;
    public String z;

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        return null;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return "terminate";
    }

    @Override // X.AbstractC21665319js
    public final String LJIILL() {
        return "terminate";
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        return String.valueOf(this.x);
    }

    @Override // X.AbstractC21665319js
    public final JSONObject LJJII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.b);
        jSONObject.put("tea_event_index", this.c);
        jSONObject.put("session_id", this.d);
        jSONObject.put("stop_timestamp", this.y / 1000);
        jSONObject.put("duration", this.x / 1000);
        jSONObject.put("datetime", this.n);
        LIZJ(jSONObject);
        if (!TextUtils.isEmpty(this.g)) {
            jSONObject.put("user_unique_id", this.g);
        }
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put("ab_sdk_version", this.h);
        }
        if (!TextUtils.isEmpty(this.z)) {
            jSONObject.put("uuid_changed", true);
            if (!TextUtils.equals(this.z, this.d)) {
                jSONObject.put("original_session_id", this.z);
            }
        }
        Integer num = this.A;
        if (num != null) {
            jSONObject.put("session_type", num);
        }
        if (!TextUtils.isEmpty(this.C)) {
            jSONObject.put("from_session", this.C);
        }
        if (!TextUtils.isEmpty(this.B)) {
            jSONObject.put("to_session", this.B);
        }
        Integer num2 = this.D;
        if (num2 != null) {
            jSONObject.put("bg_session", num2);
        }
        long j = this.q;
        if (j > 0) {
            jSONObject.put("event_id", j);
        }
        long j2 = this.r;
        if (j2 > 0) {
            jSONObject.put("monitor_id", String.valueOf(j2));
        }
        int i = this.s;
        if (i > 0) {
            jSONObject.put("event_stained", i);
        }
        if (!TextUtils.isEmpty(this.E)) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.E);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } else {
                        LJIILIIL().LJIIJ(4, this.f4546t, "Add flat params to terminate conflict: {} - {}", next, jSONObject2.opt(next));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.Terminate", "writePack", "java/lang/Throwable", ProfileManager.VERSION);
                LJIILIIL().LJIIIIZZ(4, this.f4546t, "Add params to terminate error", th, new Object[0]);
            }
        }
        return jSONObject;
    }

    @Override // X.AbstractC21665319js
    public final void LJIIZILJ(Cursor cursor) {
        LJIILIIL().LJII(4, this.f4546t, "read db not implemented", new Object[0]);
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        LJIILIIL().LJII(4, this.f4546t, "read ipc not implemented", new Object[0]);
        return this;
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        LJIILIIL().LJII(4, this.f4546t, "write db not implemented", new Object[0]);
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) {
        LJIILIIL().LJII(4, this.f4546t, "write ipc not implemented", new Object[0]);
    }
}
