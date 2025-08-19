package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractRunnableC471230ITe implements Runnable {
    public CallbackRunnable _d_p;
    public Handler a;

    public abstract void LIZ();

    public abstract long LIZIZ();

    @Override // java.lang.Runnable
    public final void run() {
        LIZ();
        Handler handler = this.a;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        }
        handler.postDelayed(this, LIZIZ());
    }
}
