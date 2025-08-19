package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284040jPT implements InterfaceC1283950jPK {
    public final String LIZ;
    public final JSONObject LIZIZ;

    @Override // X.InterfaceC1283950jPK
    public final String getLogType() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1283950jPK
    public final boolean isValid() {
        return !TextUtils.isEmpty(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Apm5LegacyEvent{logType='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1283950jPK
    public final JSONObject toJsonObject() throws JSONException {
        InterfaceC1284330jPw interfaceC1284330jPw;
        try {
            JSONObject jSONObject = this.LIZIZ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("log_type", this.LIZ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.commonevent.mo.GeneralLegacyEvent", "tjob", "java/lang/Exception", ProfileManager.VERSION);
            if (C1284350jPy.LIZ() && (interfaceC1284330jPw = C1284320jPv.LIZ) != null) {
                interfaceC1284330jPw.w("APM-CommonEvent", "toJsonObject Error.", e);
                return null;
            }
            return null;
        }
    }

    public C1284040jPT(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
