package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0lLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1358590lLi<T> implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final T b;
    public long c;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrapper{");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RunnableC1358590lLi(Runnable runnable, T t2) {
        this.a = runnable;
        this.b = t2;
    }
}
