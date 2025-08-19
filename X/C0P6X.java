package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6X, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6X implements InterfaceC643860P7d {
    public static final /* synthetic */ int b = 0;
    public final C641810Ozg a;

    @Override // X.InterfaceC643860P7d, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C641810Ozg LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC643860P7d
    public int getX() {
        return LIZ().LIZ;
    }

    @Override // X.InterfaceC643860P7d
    public int getY() {
        return LIZ().LIZIZ;
    }

    @Override // X.InterfaceC643860P7d
    public int getZ() {
        return LIZ().LIZJ;
    }

    @Override // X.InterfaceC643860P7d
    public void LJJIIZ(int i) {
        LIZ().LIZJ = i;
    }

    @Override // X.InterfaceC643860P7d
    public void setX(int i) {
        LIZ().LIZ = i;
    }

    @Override // X.InterfaceC643860P7d
    public void setY(int i) {
        LIZ().LIZIZ = i;
    }

    public C0P6X(C641810Ozg real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
