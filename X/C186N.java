package X;

/* renamed from: X.186N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186N<T> extends C186L<T> {
    public static final C186N e = new C186N(new Object[0]);
    public final T[] c;
    public final int d;

    @Override // X.C186L
    public final T LIZ(int i) {
        return this.c[this.d + i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C186N(Object[] objArr) {
        super(0, 0);
        this.c = objArr;
        this.d = 0;
    }
}
