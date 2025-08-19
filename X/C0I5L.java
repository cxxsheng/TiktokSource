package X;

import android.util.Log;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I5L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5L extends C0I4R {
    public int LIZIZ;
    public WorkerStatusEnum LIZJ;
    public String LIZLLL;
    public long LJ;
    public Exception LJFF;
    public Exception LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;

    @Override // X.C0I4R
    public final String LIZ() {
        return "kite_worker";
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        String stackTraceString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", Boolean.valueOf(this.LJII));
        Exception exc = this.LJFF;
        String stackTraceString2 = "";
        if (exc == null) {
            stackTraceString = "";
        } else {
            stackTraceString = Log.getStackTraceString(exc);
        }
        jSONObject.putOpt("error", stackTraceString);
        Exception exc2 = this.LJI;
        if (exc2 != null) {
            stackTraceString2 = Log.getStackTraceString(exc2);
        }
        jSONObject.putOpt("net_error", stackTraceString2);
        jSONObject.putOpt("retry_count", Integer.valueOf(this.LIZIZ));
        jSONObject.putOpt("worker_status", this.LIZJ);
        jSONObject.putOpt("url", this.LJIIIIZZ);
        jSONObject.putOpt("duration", Long.valueOf(this.LJIIJ.longValue() - this.LJIIIZ.longValue()));
        jSONObject.putOpt("next_polling_time", Long.valueOf(this.LJ));
        jSONObject.putOpt("worker_name", this.LIZLLL);
        return jSONObject;
    }
}
