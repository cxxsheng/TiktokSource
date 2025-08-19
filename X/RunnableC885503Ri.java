package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.03Ri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC885503Ri implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PacKTiming a;
    public final /* synthetic */ String b;

    public RunnableC885503Ri(PacKTiming pacKTiming, String str) {
        this.a = pacKTiming;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZLLL(this.b);
    }
}
