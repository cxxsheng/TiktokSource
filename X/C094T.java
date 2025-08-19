package X;

import kotlin.coroutines.CoroutineContext;

/* renamed from: X.094T, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C094T<T> implements C094S<T>, AnonymousClass0974<T> {
    public final CoroutineContext a;
    public final /* synthetic */ AnonymousClass0974<T> b;

    @Override // X.AnonymousClass0974, X.C0EV9
    public final T getValue() {
        return this.b.getValue();
    }

    @Override // X.AnonymousClass0974
    public final void setValue(T t2) {
        this.b.setValue(t2);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    public C094T(AnonymousClass0974<T> anonymousClass0974, CoroutineContext coroutineContext) {
        this.a = coroutineContext;
        this.b = anonymousClass0974;
    }
}
