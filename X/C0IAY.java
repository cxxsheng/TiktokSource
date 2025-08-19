package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAY extends C0IAU {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";

    @Override // X.C0IAU
    public final String LIZJ() {
        return "dr_did_monitor";
    }

    @Override // X.C0IAU
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("did_by_local_load_result", Boolean.valueOf(this.LIZ));
            jSONObject.putOpt("did_by_server_write_result", Boolean.valueOf(this.LIZIZ));
            jSONObject.putOpt("egdi_by_local_load_result", Boolean.valueOf(this.LIZJ));
            jSONObject.putOpt("egdi_by_server_write_result", Boolean.valueOf(this.LIZLLL));
            jSONObject.putOpt("did_error_msg_by_local", this.LJFF);
            jSONObject.putOpt("did_error_msg_by_server", this.LJI);
            jSONObject.putOpt("egdi_error_msg_by_local", this.LJII);
            jSONObject.putOpt("egdi_error_msg_by_server", this.LJIIIIZZ);
            jSONObject.putOpt("is_first", Boolean.valueOf(this.LJ));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.mon.im.DrDIDMonitor", "gp", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
