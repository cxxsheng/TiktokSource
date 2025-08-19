package X;

import com.bytedance.common.jato.Jato;
import com.ss.android.ugc.aweme.ab.GcSuppressAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239570iFk implements Runnable {
    public static final RunnableC1239570iFk a = new RunnableC1239570iFk();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (((Boolean) GcSuppressAB.LIZJ.getValue()).booleanValue()) {
            Jato.requestBlockGc(2000L);
        }
    }
}
