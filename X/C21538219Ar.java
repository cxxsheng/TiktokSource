package X;

/* renamed from: X.19Ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21538219Ar implements InterfaceC21538819Ax {
    public boolean LIZJ(int i) {
        return true;
    }

    @Override // X.InterfaceC21538819Ax
    public boolean LIZ(int i, boolean z) {
        return LIZJ(i);
    }

    @Override // X.InterfaceC21538819Ax
    public boolean LIZIZ(float f, float f2) {
        if (Math.abs(f) > InterfaceC21538819Ax.LIZ && Math.abs(f) > Math.abs(f2)) {
            return true;
        }
        return false;
    }
}
