package X;

import com.bytedance.android.gamecp.business.download.installstatus.InstallStatusMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19719311ym implements Runnable {
    public CallbackRunnable _d_p;
    public volatile boolean a;
    public final /* synthetic */ InstallStatusMonitor b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.l = null;
        if (this.a || this.b.h) {
            return;
        }
        ((C19719111yk) this.b.j.getValue()).LIZIZ(this.b.f);
    }

    public RunnableC19719311ym(InstallStatusMonitor installStatusMonitor) {
        this.b = installStatusMonitor;
    }
}
