package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAL {
    public String LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final JSONObject LJ = new JSONObject();
    public int LJFF;

    public final void LIZ() throws JSONException {
        try {
            this.LJ.putOpt("duration", Long.valueOf(this.LIZIZ));
            if (!"d_i0".equals(this.LIZ) && !"d_a0".equals(this.LIZ)) {
                this.LJ.putOpt("data", this.LIZJ);
            } else {
                this.LJ.putOpt("data", new JSONObject(this.LIZJ));
            }
            this.LJ.putOpt("errorMsg", this.LIZLLL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.mo.ExtraLoaderInfo", "tjson", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FingerInfo{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", data='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", error='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
