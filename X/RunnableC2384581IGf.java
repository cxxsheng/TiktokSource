package X;

import com.ss.android.ugc.aweme.closefriends.runtime.ab.abtest.IMChangePicCameraPermissionSplitSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1IGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class RunnableC2384581IGf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2384591IGg a;

    public RunnableC2384581IGf(C2384591IGg c2384591IGg) {
        this.a = c2384591IGg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (IMChangePicCameraPermissionSplitSetting.LIZ() && !C1795780wir.LIZ().LJII().LJIILJJIL(this.a.I)) {
            InterfaceC2384631IGk interfaceC2384631IGk = this.a.T1;
            if (interfaceC2384631IGk != null) {
                interfaceC2384631IGk.onAudioPremissRejected();
                return;
            }
            return;
        }
        C2384591IGg c2384591IGg = this.a;
        InterfaceC2384631IGk interfaceC2384631IGk2 = c2384591IGg.T1;
        if (interfaceC2384631IGk2 != null) {
            int i = 0;
            c2384591IGg.x2 = false;
            interfaceC2384631IGk2.onRecordStart();
            C2384591IGg c2384591IGg2 = this.a;
            if (!c2384591IGg2.C) {
                c2384591IGg2.LJIIIIZZ(2);
                C2384591IGg c2384591IGg3 = this.a;
                if (c2384591IGg3.g == 1000) {
                    i = 1;
                }
                c2384591IGg3.LJII(i);
                this.a.invalidate();
            }
        }
    }
}
