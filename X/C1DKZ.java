package X;

import X.AnonymousClass1813;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DKZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DKZ<INPUT, OUTPUT, T extends AnonymousClass1813<INPUT, OUTPUT>> implements InterfaceC2258181DKb<OUTPUT, T> {
    public final InterfaceC2258181DKb<OUTPUT, T> LIZ;

    public C1DKZ(C1DKX delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.InterfaceC2258181DKb
    public final void LIZIZ(final T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DKd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZIZ(task);
            }
        });
    }

    @Override // X.InterfaceC2258181DKb
    public final void LIZJ(final T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DKe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZJ(task);
            }
        });
    }

    @Override // X.InterfaceC2258181DKb
    public final void LIZ(final T task, final AbstractC1607270roo<? extends OUTPUT, ? extends Throwable> result) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(result, "result");
        MainTaskScheduler.LIZ(new Runnable() { // from class: X.1DKc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZ(task, result);
            }
        });
    }
}
