package X;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I56, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I56 extends C0I4R {
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public Exception LJ;

    @Override // X.C0I4R
    public final String LIZ() {
        return "kite_settings";
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZIZ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        String stackTraceString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("result", Boolean.valueOf(this.LIZIZ));
        jSONObject.putOpt("duration", Long.valueOf(this.LIZLLL - this.LIZJ));
        Exception exc = this.LJ;
        if (exc == null) {
            stackTraceString = "";
        } else {
            stackTraceString = Log.getStackTraceString(exc);
        }
        jSONObject.putOpt("error", stackTraceString);
        return jSONObject;
    }
}
