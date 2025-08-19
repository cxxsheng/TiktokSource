package X;

import com.bytedance.bdinstall.oaid.Oaid;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ICZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Oaid a;

    @Override // java.lang.Runnable
    public final void run() {
        Oaid oaid = this.a;
        if (C466460IAv.LIZ(oaid.LIZLLL, oaid.LJIIIZ).getBoolean("_install_started_v2", false)) {
            C0IBH c0ibh = this.a.LJIIIIZZ;
            if (c0ibh != null) {
                c0ibh.LIZ(new Object() { // from class: X.0IDp
                });
            }
            this.a.LJFF = null;
        }
    }

    public C0ICZ(Oaid oaid) {
        this.a = oaid;
    }
}
