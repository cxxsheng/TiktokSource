package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21666419k3 extends AbstractC21665319js {
    public int A;
    public String B;
    public String C;
    public long x;
    public String y;
    public String z;

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return "";
    }

    @Override // X.AbstractC21665319js
    public final String LJIILL() {
        return "page";
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.z);
        sb.append(", ");
        sb.append(this.x);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        List<String> listLJII = super.LJII();
        ArrayList arrayList = new ArrayList(listLJII.size());
        arrayList.addAll(listLJII);
        arrayList.addAll(Arrays.asList("page_key", "varchar", "refer_page_key", "varchar", "duration", "integer", "is_back", "integer", "last_session", "varchar", "flat_params", "varchar"));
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
        jSONObject.put("event", "bav2b_page");
        jSONObject.put("is_bav", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("page_key", this.z);
        jSONObject2.put("refer_page_key", this.y);
        jSONObject2.put("is_back", this.A);
        jSONObject2.put("duration", this.x);
        jSONObject.put("params", jSONObject2);
        jSONObject.put("datetime", this.n);
        long j = this.q;
        if (j > 0) {
            jSONObject.put("event_id", j);
        }
        return jSONObject;
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) throws JSONException {
        super.LJJI(jSONObject);
        jSONObject.put("page_key", this.z);
        jSONObject.put("refer_page_key", this.y);
        jSONObject.put("duration", this.x);
        jSONObject.put("is_back", this.A);
    }

    @Override // X.AbstractC21665319js
    public final void LJIIZILJ(Cursor cursor) {
        super.LJIIZILJ(cursor);
        this.z = cursor.getString(18);
        this.y = cursor.getString(19);
        this.x = cursor.getLong(20);
        this.A = cursor.getInt(21);
        this.B = cursor.getString(22);
        this.C = cursor.getString(23);
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        super.LJIJJ(jSONObject);
        this.z = jSONObject.optString("page_key", null);
        this.y = jSONObject.optString("refer_page_key", null);
        this.x = jSONObject.optLong("duration", 0L);
        this.A = jSONObject.optInt("is_back", 0);
        return this;
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        super.LJJ(contentValues);
        contentValues.put("page_key", this.z);
        contentValues.put("refer_page_key", this.y);
        contentValues.put("duration", Long.valueOf(this.x));
        contentValues.put("is_back", Integer.valueOf(this.A));
        contentValues.put("last_session", this.B);
        contentValues.put("flat_params", this.C);
    }
}
