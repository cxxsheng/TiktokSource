package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1503705ns implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;

    public RunnableC1503705ns(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Keva.getRepo("OFFLINE_ACTIVE_DOWNLOAD").storeInt("recall_toast_num", this.a);
    }
}
