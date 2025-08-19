package X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1H9X, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9X implements InterfaceC2356081H4p {
    public static final C2357251H9c b = new C1H48() { // from class: X.1H9c
        @Override // X.C1H48
        public final void call() {
        }
    };
    public final AtomicReference<C1H48> a;

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        if (this.a.get() == b) {
            return true;
        }
        return false;
    }

    public C1H9X() {
        this.a = new AtomicReference<>();
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        C1H48 andSet;
        C1H48 c1h48 = this.a.get();
        C2357251H9c c2357251H9c = b;
        if (c1h48 != c2357251H9c && (andSet = this.a.getAndSet(c2357251H9c)) != null && andSet != c2357251H9c) {
            andSet.call();
        }
    }

    public C1H9X(C1H48 c1h48) {
        this.a = new AtomicReference<>(c1h48);
    }
}
