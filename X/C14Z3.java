package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.net.NetTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Z3, reason: invalid class name */
/* loaded from: classes37.dex */
public class C14Z3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C14Z5 a;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(this.a.e).LIZIZ();
        C20332614aP.LIZJ("[SendMsgV4] start send msg to server....");
        while (true) {
            C14Z7 c14z7Poll = this.a.b.poll();
            if (c14z7Poll == null) {
                break;
            }
            if (!c14z7Poll.LIZJ && c14z7Poll.LIZLLL == null) {
                c14z7Poll.LIZLLL = new NetTrace() { // from class: X.14a2
                    @Override // com.bytedance.sync.v4.net.NetTrace
                    public final void LIZ() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        C1756960viF.LIZ(this.LIZ, "send_method", jSONObject);
                        C1756960viF.LIZ(this.LIZIZ, "send_result", jSONObject);
                        C1756960viF.LIZ(this.LIZJ, "send_msg_type", jSONObject);
                        C1756960viF.LIZ(this.LIZLLL, "ws_connect", jSONObject);
                        C20331914aI.LIZ("sync_sdk_socket_percentage", jSONObject, null, null);
                    }
                };
            }
            if (interfaceC20329814ZxLIZIZ.LIZJ() && !c14z7Poll.LIZJ) {
                try {
                    this.a.d.LJIILJJIL(c14z7Poll);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sy.v4.ne.MsgSenderV4$SendMsgTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C20332614aP.LIZIZ("ws sender send err: " + th);
                }
            } else {
                this.a.c.LJIILJJIL(c14z7Poll);
            }
        }
        synchronized (this.a) {
            boolean zIsEmpty = this.a.b.isEmpty();
            AtomicBoolean atomicBoolean = this.a.a;
            if (!zIsEmpty) {
                z = true;
            } else {
                z = false;
            }
            atomicBoolean.set(z);
            if (!zIsEmpty) {
                try {
                    C14Z2.LIZ.LIZIZ(new Object[0]).submit(new C14Z3(this.a));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sy.v4.ne.NetThreadPool", "submit", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        C20332614aP.LIZJ("[SendMsgV4] send msg to server finish");
    }

    public C14Z3(C14Z5 c14z5) {
        this.a = c14z5;
    }
}
