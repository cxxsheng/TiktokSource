package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1284820jQj {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public C654402aB LJII;
    public String LJIIIIZZ;
    public StackTraceElement[] LJIIIZ;
    public StackTraceElement[] LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public C1285440jRj LJIILIIL;

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", C1276860jDt.LIZ(this.LJIIIIZZ));
            jSONObject.put("cpuDuration", this.LJI);
            jSONObject.put("duration", this.LJFF);
            jSONObject.put("type", this.LIZLLL);
            jSONObject.put("messageCount", this.LJ);
            jSONObject.put("lastDuration", this.LIZIZ - this.LIZJ);
            jSONObject.put("start", this.LIZ);
            jSONObject.put("end", this.LIZIZ);
            LIZ(jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperDispatchMonitor$ScheduleItem", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        boolean z;
        StackTraceElement[] stackTraceElementArr = this.LJIIIZ;
        if (stackTraceElementArr != null) {
            jSONObject.put("block_stack", C1276860jDt.LIZIZ(stackTraceElementArr));
        }
        jSONObject.put("block_uuid", this.LJIIL);
        StackTraceElement[] stackTraceElementArr2 = this.LJIIJ;
        if (stackTraceElementArr2 != null) {
            jSONObject.put("sblock_stack", C1276860jDt.LIZIZ(stackTraceElementArr2));
        }
        jSONObject.put("sblock_uuid", this.LJIIL);
        if (TextUtils.isEmpty(this.LJIIJJI)) {
            jSONObject.put("evil_msg", this.LJIIJJI);
        }
        if (this.LJIILIIL != null) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("belong_frame", z);
        C1285440jRj c1285440jRj = this.LJIILIIL;
        if (c1285440jRj != null) {
            jSONObject.put("vsyncDelayTime", this.LIZJ - (c1285440jRj.LIZ / 1000000));
            jSONObject.put("doFrameTime", (this.LJIILIIL.LIZIZ / 1000000) - this.LIZJ);
            C1285440jRj c1285440jRj2 = this.LJIILIIL;
            jSONObject.put("inputHandlingTime", (c1285440jRj2.LIZJ / 1000000) - (c1285440jRj2.LIZIZ / 1000000));
            C1285440jRj c1285440jRj3 = this.LJIILIIL;
            jSONObject.put("animationsTime", (c1285440jRj3.LIZLLL / 1000000) - (c1285440jRj3.LIZJ / 1000000));
            C1285440jRj c1285440jRj4 = this.LJIILIIL;
            jSONObject.put("performTraversalsTime", (c1285440jRj4.LJ / 1000000) - (c1285440jRj4.LIZLLL / 1000000));
            jSONObject.put("drawTime", this.LIZIZ - (this.LJIILIIL.LJ / 1000000));
        }
        C654402aB c654402aB = this.LJII;
        if (c654402aB != null) {
            jSONObject.put("service_name", c654402aB.LIZ);
            jSONObject.put("service_what", this.LJII.LIZIZ);
            jSONObject.put("service_time", this.LJII.LIZJ);
            jSONObject.put("service_thread", this.LJII.LJ);
            jSONObject.put("service_token", this.LJII.LIZLLL);
        }
    }
}
