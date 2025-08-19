package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0JJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC494170JJk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC494130JJg a;

    public RunnableC494170JJk(AbstractC494130JJg abstractC494130JJg) {
        this.a = abstractC494130JJg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f.clear();
        this.a.e.clear();
        AppBrandLogger.d(this.a.getClass().getName(), "clear");
    }
}
