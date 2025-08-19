package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0Hkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C454320Hkx {
    public long LIZ;
    public int LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageObj{id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", obj='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", from=");
        sb.append(this.LIZLLL);
        sb.append(", extra='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.LIZ = jSONObject.optLong("id");
            this.LIZIZ = jSONObject.optInt("type");
            this.LIZJ = jSONObject.optString("obj");
            this.LIZLLL = jSONObject.optInt("from");
            this.LJ = jSONObject.optString(MiPushMessage.KEY_EXTRA);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus.wi.opp.PopWindowMessageCache$MessageObj", "paj", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
