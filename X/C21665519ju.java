package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.common.utility.NetworkUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21665519ju extends AbstractC21665319js {
    public String A;
    public String x;
    public boolean y;
    public String z;

    @Override // X.AbstractC21665319js
    public String LJIILL() {
        return "eventv3";
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIIZZ() {
        return this.x;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        return this.z;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return this.z;
    }

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        List<String> listLJII = super.LJII();
        ArrayList arrayList = new ArrayList(listLJII.size());
        arrayList.addAll(listLJII);
        arrayList.addAll(Arrays.asList("event", "varchar", "params", "varchar", "is_bav", "integer", "disable_personalization", "varchar", "page_info", "varchar"));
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
        jSONObject.put("event", this.z);
        if (this.y) {
            jSONObject.put("is_bav", 1);
        }
        if (!TextUtils.isEmpty(this.x)) {
            jSONObject.put("params", new JSONObject(this.x));
        }
        if (this.i != NetworkUtils.NetworkType.UNKNOWN.getValue()) {
            jSONObject.put("nt", this.i);
        }
        jSONObject.put("datetime", this.n);
        if (!TextUtils.isEmpty(this.h)) {
            jSONObject.put("ab_sdk_version", this.h);
        }
        if (!TextUtils.isEmpty(this.A)) {
            jSONObject.put("disable_personalization", Integer.valueOf(this.A));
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
        C21674819lP c21674819lP = this.u;
        if (c21674819lP != null) {
            c21674819lP.LIZ(jSONObject);
        }
        return jSONObject;
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) throws JSONException {
        super.LJJI(jSONObject);
        jSONObject.put("event", this.z);
        jSONObject.put("params", this.x);
        jSONObject.put("is_bav", this.y);
        jSONObject.put("disable_personalization", this.A);
    }

    @Override // X.AbstractC21665319js
    public final void LJIIZILJ(Cursor cursor) {
        C21674819lP c21674819lPLIZ;
        super.LJIIZILJ(cursor);
        this.z = cursor.getString(18);
        this.x = cursor.getString(19);
        boolean z = true;
        if (cursor.getInt(20) != 1) {
            z = false;
        }
        this.y = z;
        this.A = cursor.getString(21);
        String string = cursor.getString(22);
        if (TextUtils.isEmpty(string)) {
            c21674819lPLIZ = null;
        } else {
            c21674819lPLIZ = C21674719lO.LIZ(string);
        }
        this.u = c21674819lPLIZ;
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        super.LJIJJ(jSONObject);
        this.z = jSONObject.optString("event", null);
        this.x = jSONObject.optString("params", null);
        this.y = jSONObject.optBoolean("is_bav", false);
        this.A = jSONObject.optString("disable_personalization", null);
        return this;
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        String strLIZJ;
        super.LJJ(contentValues);
        contentValues.put("event", this.z);
        if (C21657419ib.LIZ) {
            contentValues.put("params", C21658519im.LIZIZ(this.f4545m, StageEventType.V3_EVENT, this.z, this.x));
        } else {
            contentValues.put("params", this.x);
        }
        contentValues.put("is_bav", Integer.valueOf(this.y ? 1 : 0));
        contentValues.put("disable_personalization", this.A);
        C21674819lP c21674819lP = this.u;
        if (c21674819lP != null) {
            strLIZJ = c21674819lP.LIZJ();
        } else {
            strLIZJ = null;
        }
        contentValues.put("page_info", strLIZJ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0152, code lost:
    
        r5 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIIJ(X.C21667219kB r11) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21665519ju.LJJIIJ(X.19kB):void");
    }

    public C21665519ju(String str, String str2) {
        this.f4545m = str;
        this.z = str2;
    }

    public C21665519ju(String str, String str2, String str3) {
        this.f4545m = str;
        this.z = str2;
        this.y = false;
        this.x = str3;
        C21664919jo c21664919joLIZ = C21663019jV.LIZ(str);
        if (c21664919joLIZ != null && c21664919joLIZ.LJJJJLL != null) {
            this.A = String.valueOf(c21664919joLIZ.LJJJJLL);
        }
    }
}
