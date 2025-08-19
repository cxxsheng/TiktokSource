package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1AXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class RunnableC2185161AXf implements Runnable {
    public static final RunnableC2185161AXf a = new RunnableC2185161AXf();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        String str = C1AYJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheduled task invoke time: ");
        sb.append(System.currentTimeMillis());
        sb.append(' ');
        C1AYJ.LIZ.getClass();
        sb.append(C1AYJ.LIZJ());
        C0MRZ.LIZJ(str, StringBuilderCache.release(sb));
        C1AYJ.LJI();
    }
}
