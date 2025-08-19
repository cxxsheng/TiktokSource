package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0ObW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C626830ObW {
    public Thread LIZ = ThreadMethodProxy.currentThread();

    public final void LIZ() {
        if (this.LIZ == null) {
            this.LIZ = ThreadMethodProxy.currentThread();
        }
        if (ThreadMethodProxy.currentThread() == this.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Wrong thread ");
        sb.append(this.LIZ.getName());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
