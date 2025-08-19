package X;

/* renamed from: X.1H6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356631H6s implements InterfaceC2271421Dof<Object> {
    public final /* synthetic */ C1H7O LIZ;

    public C2356631H6s(C1H7O c1h7o) {
        this.LIZ = c1h7o;
    }

    @Override // X.InterfaceC2271421Dof
    public final Object call(Object... objArr) {
        if (objArr.length == 4) {
            return this.LIZ.LIZ(objArr[0], objArr[1], objArr[2], objArr[3]);
        }
        throw new IllegalArgumentException("Func4 expecting 4 arguments.");
    }
}
