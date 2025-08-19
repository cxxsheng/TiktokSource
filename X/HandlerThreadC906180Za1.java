package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Za1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class HandlerThreadC906180Za1 extends TransmitHandlerThread {
    public static int d;
    public CallbackRunnable _d_p;
    public boolean b;
    public int c;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public final void start() {
    }

    @Override // android.os.HandlerThread
    public final boolean quit() {
        exit();
        return true;
    }

    @Override // android.os.HandlerThread
    public final boolean quitSafely() {
        exit();
        return true;
    }

    public final void exit() {
        if (this.c > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new Throwable("LivePlayerThreadPool.HandlerThread.exit"));
            return;
        }
        if (!this.b) {
            this.b = true;
        }
        super.quitSafely();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HandlerThreadC906180Za1(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append('_');
        sb.append(d);
        super(StringBuilderCache.release(sb), i);
        d++;
        super.start();
    }
}
