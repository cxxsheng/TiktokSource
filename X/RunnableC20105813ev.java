package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class RunnableC20105813ev implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20105713eu a;

    @Override // java.lang.Runnable
    public final void run() {
        String.format("PreRenderTask do pre render. aid:%s", this.a.c.getKey());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareNext: setSurface:");
        sb.append(this.a.b.getSurface());
        StringBuilderCache.release(sb);
        C20105713eu c20105713eu = this.a;
        c20105713eu.a.prepareNext(C13ZU.LIZ(c20105713eu.c, c20105713eu.b.getSurface()));
    }

    public RunnableC20105813ev(C20105713eu c20105713eu) {
        this.a = c20105713eu;
    }
}
