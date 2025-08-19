package X;

import com.bytedance.bdlocation.api.ILocate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21763919zm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21761319zM a;

    @Override // java.lang.Runnable
    public final void run() {
        ILocate iLocate = this.a.LJFF;
        if (iLocate != null) {
            iLocate.stopLocation();
        }
    }

    public RunnableC21763919zm(C21761319zM c21761319zM) {
        this.a = c21761319zM;
    }
}
