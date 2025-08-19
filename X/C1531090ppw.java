package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ppw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531090ppw {
    public int LIZ;
    public C1530670ppG LIZIZ;

    public final int LIZIZ() {
        int i;
        synchronized (this) {
            i = this.LIZ;
        }
        return i;
    }

    public C1531090ppw(C1530670ppG c1530670ppG) {
        this.LIZIZ = c1530670ppG;
    }

    public final int LIZ(String str) {
        int i;
        synchronized (this) {
            i = this.LIZ - 1;
            this.LIZ = i;
            C1530670ppG c1530670ppG = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            sb.append(", decrement reference to:");
            sb.append(i);
            sb.append(", stack=");
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(Arrays.toString(threadCurrentThread.getStackTrace()));
            C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
        }
        return i;
    }
}
