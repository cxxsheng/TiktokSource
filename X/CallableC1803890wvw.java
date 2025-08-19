package X;

import java.util.concurrent.Callable;

/* renamed from: X.0wvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class CallableC1803890wvw<V> implements Callable<V> {
    public final InterfaceC1793710wfW<V> a;

    @Override // java.util.concurrent.Callable
    public final V call() {
        return this.a.fun();
    }

    public CallableC1803890wvw(InterfaceC1793710wfW interfaceC1793710wfW) {
        this.a = interfaceC1793710wfW;
    }

    public CallableC1803890wvw(final Runnable runnable) {
        this.a = new InterfaceC1793710wfW<V>() { // from class: X.0wvy
            @Override // X.InterfaceC1793710wfW
            public final V fun() {
                runnable.run();
                return null;
            }
        };
    }
}
