package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LUX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0LUW a;
    public final /* synthetic */ Aweme b;

    public C0LUX(C0LUW c0luw, Aweme aweme) {
        this.a = c0luw;
        this.b = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJJ(this.b);
    }
}
