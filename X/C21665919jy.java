package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21665919jy extends AbstractC21665319js {
    public String A;
    public String B;
    public long x;
    public String y;
    public boolean z;

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return "launch";
    }

    @Override // X.AbstractC21665319js
    public final String LJIILL() {
        return "launch";
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        if (this.z) {
            return "bg";
        }
        return "fg";
    }

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        List<String> listLJII = super.LJII();
        ArrayList arrayList = new ArrayList(listLJII.size());
        arrayList.addAll(listLJII);
        arrayList.addAll(Arrays.asList("ver_name", "varchar", "ver_code", "integer", "last_session", "varchar", "is_background", "integer", "flat_params", "varchar"));
        return arrayList;
    }

    @Override // X.AbstractC21665319js
    public final JSONObject LJJII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.b);
        jSONObject.put("tea_event_index", this.c);
        jSONObject.put("session_id", this.d);
        LIZJ(jSONObject);
        if (!TextUtils.isEmpty(this.g)) {
            jSONObject.put("user_unique_id", this.g);
        }
        if (this.z) {
            jSONObject.put("is_background", true);
        }
        jSONObject.put("datetime", this.n);
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put("ab_sdk_version", this.h);
        }
        if (!TextUtils.isEmpty(this.A)) {
            jSONObject.put("uuid_changed", true);
            jSONObject.put("original_session_id", this.A);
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
        if (!TextUtils.isEmpty(this.B)) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.B);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject.has(next)) {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } else {
                        LJIILIIL().LJIIJ(4, this.f4546t, "Add params to launch conflict: {} - {}", next, jSONObject2.opt(next));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sto.Launch", "writePack", "java/lang/Throwable", ProfileManager.VERSION);
                LJIILIIL().LJIIIIZZ(4, this.f4546t, "Add flat params: {} to launch error", th, this.B);
            }
        }
        return jSONObject;
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) {
        LJIILIIL().LJII(4, this.f4546t, "write ipc not implemented", new Object[0]);
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        LJIILIIL().LJII(4, this.f4546t, "read ipc not implemented", new Object[0]);
        return null;
    }

    @Override // X.AbstractC21665319js
    public final void LJIIZILJ(Cursor cursor) {
        super.LJIIZILJ(cursor);
        this.y = cursor.getString(18);
        this.x = cursor.getLong(19);
        this.A = cursor.getString(20);
        boolean z = true;
        if (cursor.getInt(21) != 1) {
            z = false;
        }
        this.z = z;
        this.B = cursor.getString(22);
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        super.LJJ(contentValues);
        contentValues.put("ver_name", this.y);
        contentValues.put("ver_code", Long.valueOf(this.x));
        contentValues.put("last_session", this.A);
        contentValues.put("is_background", Integer.valueOf(this.z ? 1 : 0));
        contentValues.put("flat_params", this.B);
    }
}
