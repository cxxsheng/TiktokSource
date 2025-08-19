package X;

/* renamed from: X.1H4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2355961H4d<T> implements InterfaceC2356081H4p {
    public final C2356071H4o a = new C2356071H4o();

    public abstract void LIZ(Throwable th);

    public abstract void LIZIZ(T t2);

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.a.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.a.unsubscribe();
    }
}
