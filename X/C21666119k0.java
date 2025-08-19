package X;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21666119k0 extends AbstractC21665319js {
    public String x;
    public String y;

    @Override // X.AbstractC21665319js
    public final String LJIILL() {
        return "event_misc";
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIIZZ() {
        return this.x;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIJJI() {
        return this.y;
    }

    @Override // X.AbstractC21665319js
    public final String LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param:");
        sb.append(this.x);
        sb.append(" logType:");
        sb.append(this.y);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21665319js
    public final List<String> LJII() {
        List<String> listLJII = super.LJII();
        ArrayList arrayList = new ArrayList(listLJII.size());
        arrayList.addAll(listLJII);
        arrayList.addAll(Arrays.asList("params", "varchar", "log_type", "varchar"));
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
        jSONObject.put("log_type", this.y);
        try {
            JSONObject jSONObject2 = new JSONObject(this.x);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    LJIILIIL().LJIIJ(4, this.f4546t, "misc event exists key already!", new Object[0]);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.sto.EventMisc", "writePack", "java/lang/Exception", ProfileManager.VERSION);
            LJIILIIL().LJI(4, "parse misc event params failed", e, new Object[0]);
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
    }

    @Override // X.AbstractC21665319js
    public final AbstractC21665319js LJIJJ(JSONObject jSONObject) {
        super.LJIJJ(jSONObject);
        this.x = jSONObject.optString("params", null);
        this.y = jSONObject.optString("log_type", null);
        return this;
    }

    @Override // X.AbstractC21665319js
    public final void LJJI(JSONObject jSONObject) throws JSONException {
        super.LJJI(jSONObject);
        jSONObject.put("params", this.x);
        jSONObject.put("log_type", this.y);
    }

    @Override // X.AbstractC21665319js
    public final void LJJ(ContentValues contentValues) {
        super.LJJ(contentValues);
        if (C21657419ib.LIZ) {
            contentValues.put("params", C21658519im.LIZIZ(this.f4545m, StageEventType.LOG_DATA, this.y, this.x));
        } else {
            contentValues.put("params", this.x);
        }
        contentValues.put("log_type", this.y);
    }

    public C21666119k0(String str, String str2, JSONObject jSONObject) {
        this.y = str2;
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        this.f4545m = str;
    }
}
