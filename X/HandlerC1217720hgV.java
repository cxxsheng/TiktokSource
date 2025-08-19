package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0hgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class HandlerC1217720hgV extends TransmitHandler {
    public final Set<Runnable> r;
    public final RunnableC1217740hgX s;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hgX] */
    public HandlerC1217720hgV() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.r = new HashSet();
        this.s = new Runnable() { // from class: X.0hgX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((HashSet) this.a.r).clear();
            }
        };
    }
}
