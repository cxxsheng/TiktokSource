package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949920aiZ<T> implements InterfaceC949810aiO, InterfaceC949950aic {
    public T LIZ;
    public final C949900aiX LIZIZ = new C949900aiX();
    public int LIZJ;

    @Override // X.InterfaceC949950aic
    public final C949900aiX LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC949950aic
    public final int LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC949950aic
    public final void LIZ(int i) {
        this.LIZIZ.LIZJ(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C949920aiZ(Object obj) {
        this.LIZ = obj;
    }

    @Override // X.InterfaceC949950aic
    public final int LJ(InterfaceC949930aia sink, int i) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.LIZIZ.LIZ(sink, i);
    }
}
