package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DGL, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGL extends BaseMonitor {
    public long LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public final long LJIIZILJ() {
        long jUptimeMillis;
        if (this.LIZ > 0) {
            jUptimeMillis = SystemClock.uptimeMillis() - this.LIZ;
        } else {
            jUptimeMillis = 0;
        }
        this.LIZ = 0L;
        this.LIZIZ = false;
        return jUptimeMillis;
    }

    public final void LJIJ(int i, String errorMessage, String str) throws JSONException {
        LJIIZILJ();
        int i2 = this.LIZLLL;
        String str2 = this.LIZJ;
        boolean z = this.LJ;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_msg", errorMessage);
        JSONObject jSONObject2 = new JSONObject();
        if (str2 != null) {
            jSONObject2.put("room_tag", str2);
        }
        jSONObject2.put("compress", str);
        jSONObject2.put("channel_id", i2);
        jSONObject2.put("use_private_protocol", z);
        C944720aaB c944720aaB = new C944720aaB("ttlive_msg_ws_connect_status_all", LiveTracingMonitor.EventModule.LIVE_MESSAGE);
        c944720aaB.LJIILIIL(i);
        c944720aaB.LJ = jSONObject;
        c944720aaB.LIZIZ(jSONObject2);
        c944720aaB.LJFF = false;
        c944720aaB.LIZ().LIZ();
    }
}
