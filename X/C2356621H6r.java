package X;

/* renamed from: X.1H6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356621H6r implements InterfaceC2271421Dof<Object> {
    public final /* synthetic */ C1H7R LIZ;

    public C2356621H6r(C1H7R c1h7r) {
        this.LIZ = c1h7r;
    }

    @Override // X.InterfaceC2271421Dof
    public final Object call(Object... objArr) {
        if (objArr.length == 3) {
            return this.LIZ.LIZ(objArr[0], objArr[1], objArr[2]);
        }
        throw new IllegalArgumentException("Func3 expecting 3 arguments.");
    }
}
