package X;

import com.bytedance.applog.util.BlockHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11LU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LU implements Runnable {
    public static final C11LU a = new C11LU();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end blockLog in mall ");
        sb.append(C11LZ.LIZIZ);
        ALog.i("OptimizerHelper", StringBuilderCache.release(sb));
        if (C11LZ.LIZIZ < 2) {
            BlockHelper.endBlock();
        }
        C11LZ.LIZIZ--;
    }
}
