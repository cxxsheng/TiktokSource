package X;

import com.bytedance.sync.v4.net.NetTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20327214Yx implements C14ZD {
    public final /* synthetic */ C14ZA a;
    public final /* synthetic */ C20311914Ta b;

    @Override // X.C14ZD
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C14ZD
    public final void LJIILJJIL(final C14Z7 c14z7) {
        C20311914Ta c20311914Ta = this.b;
        final boolean z = c20311914Ta.g;
        final InterfaceC20312114Tc interfaceC20312114Tc = c20311914Ta.f;
        c14z7.LIZLLL = new NetTrace(z, interfaceC20312114Tc) { // from class: X.14a1
            public final boolean LJ;
            public final int LJFF;

            @Override // com.bytedance.sync.v4.net.NetTrace
            public final void LIZ() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                C1756960viF.LIZ(this.LIZ, "send_method", jSONObject);
                C1756960viF.LIZ(this.LIZIZ, "send_result", jSONObject);
                C1756960viF.LIZLLL("is_foreground", jSONObject, this.LJ);
                C1756960viF.LIZ(this.LJFF, "strategy", jSONObject);
                C1756960viF.LIZ(this.LIZJ, "send_msg_type", jSONObject);
                C1756960viF.LIZ(this.LIZLLL, "ws_connect", jSONObject);
                C20331914aI.LIZ("sync_sdk_compensator_net_monitor", jSONObject, null, null);
            }

            {
                int iLIZ;
                this.LJ = z;
                if (interfaceC20312114Tc != null) {
                    iLIZ = interfaceC20312114Tc.LIZ();
                } else {
                    iLIZ = 0;
                }
                this.LJFF = iLIZ;
            }
        };
        c14z7.LJ = 2;
        C20327114Yw.LIZ.LIZIZ(new Object[0]).submit(new Runnable() { // from class: X.14Yy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.a.LJIILJJIL(c14z7);
            }
        });
    }

    public C20327214Yx(C20311914Ta c20311914Ta, C14ZA c14za) {
        this.b = c20311914Ta;
        this.a = c14za;
    }
}
