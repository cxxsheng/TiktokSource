package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class RunnableC20105213ep implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20105413er a;

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResumeCommand: setSurface:");
        sb.append(this.a.LIZIZ.getSurface());
        StringBuilderCache.release(sb);
        C20105413er c20105413er = this.a;
        c20105413er.LIZ.setSurface(c20105413er.LIZIZ.getSurface());
        this.a.LIZ.resume();
    }

    public RunnableC20105213ep(C20105413er c20105413er) {
        this.a = c20105413er;
    }
}
