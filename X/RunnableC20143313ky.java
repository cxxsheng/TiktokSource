package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.Preloader;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.13ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20143313ky implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Preloader a;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = ((ArrayList) this.a.LJI).iterator();
        while (it.hasNext()) {
            ((InterfaceC20143513l0) it.next()).LIZ();
        }
    }

    public RunnableC20143313ky(Preloader preloader) {
        this.a = preloader;
    }
}
