package X;

import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.195P, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C195P implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Aweme a;

    public C195P(Aweme aweme) {
        this.a = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdCardTraceLogger.LIZ.LJFF(this.a, new C215237195c(2, 1001, "cancel load card"));
    }
}
