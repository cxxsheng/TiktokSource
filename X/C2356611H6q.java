package X;

/* renamed from: X.1H6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356611H6q implements InterfaceC2271421Dof<Object> {
    public final /* synthetic */ InterfaceC1358280lLD LIZ;

    public C2356611H6q(InterfaceC1358280lLD interfaceC1358280lLD) {
        this.LIZ = interfaceC1358280lLD;
    }

    @Override // X.InterfaceC2271421Dof
    public final Object call(Object... objArr) {
        if (objArr.length == 2) {
            return this.LIZ.call(objArr[0], objArr[1]);
        }
        throw new IllegalArgumentException("Func2 expecting 2 arguments.");
    }
}
