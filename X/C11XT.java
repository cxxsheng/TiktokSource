package X;

import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11XT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC19560211Xx a;
    public final /* synthetic */ long b;
    public final /* synthetic */ C11XV c;

    @Override // java.lang.Runnable
    public final void run() {
        if (!AppStatusManager.getInstance().isAppFocus()) {
            this.a.onResult(true);
        } else if (System.currentTimeMillis() - this.c.a <= this.b) {
            this.a.onResult(true);
        } else {
            this.a.onResult(false);
        }
    }

    public C11XT(C11XV c11xv, InterfaceC19560211Xx interfaceC19560211Xx, long j) {
        this.c = c11xv;
        this.a = interfaceC19560211Xx;
        this.b = j;
    }
}
