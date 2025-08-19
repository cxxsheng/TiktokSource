package X;

import X.C1GQ0;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GQW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GQW<T extends C1GQ0> implements InterfaceC2336181GQb<T> {
    public final InterfaceC2336181GQb<T> LIZ;

    public C1GQW(InterfaceC2336181GQb<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }

    @Override // X.InterfaceC2336181GQb
    public final void LIZ(final T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.1GQZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZ(task);
            }
        });
    }

    @Override // X.InterfaceC2336181GQb
    public final void LIZIZ(final T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.1GQX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZIZ(task);
            }
        });
    }

    @Override // X.InterfaceC2336181GQb
    public final void LIZJ(final T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.1GQY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZJ(task);
            }
        });
    }

    @Override // X.InterfaceC2336181GQb
    public final void LIZLLL(final T task) {
        Intrinsics.checkNotNullParameter(task, "task");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.1GQa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZLLL(task);
            }
        });
    }
}
