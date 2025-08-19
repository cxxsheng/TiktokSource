package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1510770pJA implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final long b;
    public final C2321491FnE c;
    public final Handler d;
    public boolean e;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.e) {
            this.c.onEvent(this.a, null);
            QmiHandler.removeCallbacks2(this.d, this);
            this.d.postDelayed(this, this.b);
        }
    }

    public RunnableC1510770pJA(String key, long j, C2321491FnE view, TransmitHandler handler) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = key;
        this.b = j;
        this.c = view;
        this.d = handler;
    }
}
