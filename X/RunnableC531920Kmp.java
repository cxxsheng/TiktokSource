package X;

import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Kmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC531920Kmp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InfiniBaseNLECompiler a;

    public RunnableC531920Kmp(C0TYY c0tyy) {
        this.a = c0tyy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.destroy();
    }
}
