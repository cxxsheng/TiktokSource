package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19840912dI implements Runnable {
    public CallbackRunnable _d_p;
    public final Aweme a;
    public final String b;

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass1980.LJJJJLI(AppContextManager.INSTANCE.getApplicationContext(), this.a, this.b, null);
    }

    public RunnableC19840912dI(Aweme aweme, String str) {
        this.a = aweme;
        this.b = str;
    }
}
