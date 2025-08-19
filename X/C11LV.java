package X;

import com.bytedance.applog.util.BlockHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11LV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LV implements Runnable {
    public static final C11LV a = new C11LV();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("blockLog in mall ");
        sb.append(C11LZ.LIZIZ);
        ALog.i("OptimizerHelper", StringBuilderCache.release(sb));
        BlockHelper.beginBlock();
        C11LZ.LIZIZ++;
    }
}
