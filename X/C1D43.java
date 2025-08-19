package X;

import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1D43, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D43 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FTDHelper a;
    public final /* synthetic */ C1D3Z b;

    public C1D43(FTDHelper fTDHelper, C1D3Z c1d3z) {
        this.a = fTDHelper;
        this.b = c1d3z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIJ(this.b);
    }
}
