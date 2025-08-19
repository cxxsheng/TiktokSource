package X;

import X.InterfaceC1792606tN;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1791306tA<T extends InterfaceC1792606tN, R extends InterfaceC1792606tN> {
    public static final /* synthetic */ int LJFF = 0;
    public final C1791706tE<T> LIZ;
    public C1791206t9<T> LIZIZ;
    public final C1791206t9<R> LIZJ;
    public InterfaceC1792206tJ<R> LIZLLL;
    public final C1791806tF<T, R> LJ;

    public C1791306tA() {
        new AbstractC1792006tH<InterfaceC1791606tD<T>, T>() { // from class: X.06tE
        };
        this.LIZ = (C1791706tE<T>) new AbstractC1792006tH<InterfaceC1791606tD<T>, T>() { // from class: X.06tE
        };
        this.LIZIZ = new C1791206t9<>();
        this.LIZJ = new C1791206t9<>();
        this.LJ = new C1791806tF<>();
    }

    public final void LIZ(InterfaceC1791606tD<T> loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (loader.LIZIZ()) {
            loader.onLoad();
            this.LIZ.LIZ.add(loader);
        }
    }
}
