package X;

import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.ISCXGameProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.12Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19795112Qg implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ISCXGameProxy a;
    public final /* synthetic */ String b;
    public final /* synthetic */ SCXError c;
    public final /* synthetic */ JSONObject d;

    public RunnableC19795112Qg(ISCXGameProxy iSCXGameProxy, String str, SCXError sCXError, JSONObject jSONObject) {
        this.a = iSCXGameProxy;
        this.b = str;
        this.c = sCXError;
        this.d = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC19795812Qn interfaceC19795812Qn = this.a.LIZJ;
        if (interfaceC19795812Qn != null) {
            interfaceC19795812Qn.LIZ(this.b, this.c, this.d);
        }
    }
}
