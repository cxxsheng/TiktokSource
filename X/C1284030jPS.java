package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jPS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284030jPS implements InterfaceC1283950jPK {
    public final String LIZ;
    public final int LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public JSONObject LJFF;

    @Override // X.InterfaceC1283950jPK
    public final String getLogType() {
        return "service_monitor";
    }

    @Override // X.InterfaceC1283950jPK
    public final boolean isValid() {
        return !TextUtils.isEmpty(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonEvent{serviceName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        this.LIZJ = C1267400iyd.LJII(this.LIZJ);
        this.LIZLLL = C1267400iyd.LJII(this.LIZLLL);
        this.LJ = C1267400iyd.LJII(this.LJ);
        this.LJFF = C1267400iyd.LJII(this.LJFF);
    }

    @Override // X.InterfaceC1283950jPK
    public final JSONObject toJsonObject() throws JSONException {
        InterfaceC1284330jPw interfaceC1284330jPw;
        try {
            JSONObject jSONObject = this.LJFF;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("log_type", "service_monitor");
            jSONObject.put("service", this.LIZ);
            jSONObject.put("status", this.LIZIZ);
            JSONObject jSONObject2 = this.LIZJ;
            if (jSONObject2 != null) {
                jSONObject.put("value", jSONObject2);
            }
            JSONObject jSONObject3 = this.LIZLLL;
            if (jSONObject3 != null) {
                jSONObject.put("category", jSONObject3);
            }
            JSONObject jSONObject4 = this.LJ;
            if (jSONObject4 != null) {
                jSONObject.put("metric", jSONObject4);
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.commonevent.mo.CommonEvent", "tjob", "java/lang/Exception", ProfileManager.VERSION);
            if (C1284350jPy.LIZ() && (interfaceC1284330jPw = C1284320jPv.LIZ) != null) {
                interfaceC1284330jPw.w("APM-CommonEvent", "toJsonObject Error.", e);
                return null;
            }
            return null;
        }
    }

    public C1284030jPS(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
        this.LJ = jSONObject3;
        this.LJFF = jSONObject4;
    }
}
