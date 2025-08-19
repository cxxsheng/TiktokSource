package X;

import bytekn.foundation.concurrent.executor.AsyncExecutor;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Fff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316801Fff {
    public InterfaceExecutorC20350214dF LIZ;
    public int LIZIZ = 5;
    public C708990Rkk LIZJ;

    public final C2316561FfH LIZ() {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[初始化][TaskManager][最大并发任务数:");
        sb.append(this.LIZIZ);
        sb.append(']');
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
        C708990Rkk c708990Rkk = this.LIZJ;
        if (c708990Rkk == null) {
            c708990Rkk = new C708990Rkk();
        }
        int i = this.LIZIZ;
        InterfaceExecutorC20350214dF asyncExecutor = this.LIZ;
        if (asyncExecutor == null) {
            asyncExecutor = new AsyncExecutor();
        }
        return new C2316561FfH(c708990Rkk, i, asyncExecutor);
    }
}
