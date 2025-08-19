package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2337331GUm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RunnableC2337361GUp a;

    public RunnableC2337331GUm(RunnableC2337361GUp runnableC2337361GUp) {
        this.a = runnableC2337361GUp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler = this.a.a.a;
        if (transmitHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        }
        transmitHandler.postDelayed(new RunnableC2337341GUn(this), this.a.a.g.LJII);
    }
}
