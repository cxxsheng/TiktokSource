package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21665819jx extends AbstractC21665319js {
    public String A;
    public long B;
    public long C;
    public String x;
    public String y;
    public String z;

    @Override // X.AbstractC21665319js
    public final String LJIILL() {
        return "event";
    }

    public C21665819jx() {
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIIZZ() {
        return this.A;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return this.y;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this.y);
        sb.append(", ");
        sb.append(this.z);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        List<String> listLJII = super.LJII();
        ArrayList arrayList = new ArrayList(listLJII.size());
        arrayList.addAll(listLJII);
        arrayList.addAll(Arrays.asList("category", "varchar", "tag", "varchar", "value", "integer", "ext_value", "integer", "params", "varchar", "label", "varchar"));
        return arrayList;
    }

    @Override // X.AbstractC21665319js
    public final JSONObject LJJII() throws JSONException {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(this.A)) {
            jSONObject = new JSONObject(this.A);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("local_time_ms", this.b);
        jSONObject.put("tea_event_index", this.c);
        jSONObject.put("session_id", this.d);
        LIZJ(jSONObject);
        if (this.i != NetworkUtils.NetworkType.UNKNOWN.getValue()) {
            jSONObject.put("nt", this.i);
        }
        if (!TextUtils.isEmpty(this.g)) {
            jSONObject.put("user_unique_id", this.g);
        }
        jSONObject.put("category", this.x);
        jSONObject.put("tag", this.y);
        jSONObject.put("value", this.B);
        jSONObject.put("ext_value", this.C);
        jSONObject.put("label", this.z);
        jSONObject.put("datetime", this.n);
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put("ab_sdk_version", this.h);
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
        return jSONObject;
    }

    @Override // X.AbstractC21665319js
    public final void LJIIZILJ(Cursor cursor) {
        super.LJIIZILJ(cursor);
        this.x = cursor.getString(18);
        this.y = cursor.getString(19);
        this.B = cursor.getLong(20);
        this.C = cursor.getLong(21);
        this.A = cursor.getString(22);
        this.z = cursor.getString(23);
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        super.LJIJJ(jSONObject);
        this.c = jSONObject.optLong("tea_event_index", 0L);
        this.x = jSONObject.optString("category", null);
        this.y = jSONObject.optString("tag", null);
        this.B = jSONObject.optLong("value", 0L);
        this.C = jSONObject.optLong("ext_value", 0L);
        this.A = jSONObject.optString("params", null);
        this.z = jSONObject.optString("label", null);
        return this;
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) throws JSONException {
        super.LJJI(jSONObject);
        jSONObject.put("tea_event_index", this.c);
        jSONObject.put("category", this.x);
        jSONObject.put("tag", this.y);
        jSONObject.put("value", this.B);
        jSONObject.put("ext_value", this.C);
        jSONObject.put("params", this.A);
        jSONObject.put("label", this.z);
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        super.LJJ(contentValues);
        contentValues.put("category", this.x);
        contentValues.put("tag", this.y);
        contentValues.put("value", Long.valueOf(this.B));
        contentValues.put("ext_value", Long.valueOf(this.C));
        if (C21657419ib.LIZ) {
            contentValues.put("params", C21658519im.LIZIZ(this.f4545m, StageEventType.V1_EVENT, this.y, this.A));
        } else {
            contentValues.put("params", this.A);
        }
        contentValues.put("label", this.z);
    }

    public C21665819jx(String str, String str2, String str3) {
        LJIJJLI(0L);
        this.f4545m = str;
        this.x = str2;
        this.y = str3;
    }

    public C21665819jx(String str, long j, String str2, long j2, String str3, String str4, String str5) {
        LJIJJLI(0L);
        this.x = str2;
        this.y = str3;
        this.z = str4;
        this.B = j;
        this.C = j2;
        this.A = str5;
        this.f4545m = str;
    }
}
