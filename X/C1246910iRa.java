package X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.0iRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246910iRa<T> {
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final InterfaceC1247010iRk LIZLLL;
    public final InterfaceC1247000iRj LJ;
    public final Function1<T, String> LJFF;
    public final InterfaceC1246960iRf<T> LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;

    public final boolean LIZ(C1246920iRb c1246920iRb) {
        InterfaceC1246960iRf<T> interfaceC1246960iRf = this.LJI;
        if (interfaceC1246960iRf != null && !interfaceC1246960iRf.LIZ(c1246920iRb)) {
            return true;
        }
        boolean zLIZ = this.LIZLLL.LIZ(this.LJ, this.LJFF.invoke(c1246920iRb));
        if (!zLIZ) {
            this.LIZJ++;
        }
        return zLIZ;
    }

    public final void LIZIZ(C1246920iRb c1246920iRb, Object obj) {
        InterfaceC1246960iRf<T> interfaceC1246960iRf = this.LJI;
        if (interfaceC1246960iRf != null && !interfaceC1246960iRf.LIZ(c1246920iRb)) {
            return;
        }
        this.LJ.put(this.LJFF.invoke(c1246920iRb), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1246910iRa(InterfaceC1247010iRk interfaceC1247010iRk, InterfaceC1247000iRj interfaceC1247000iRj, Function1<? super T, String> function1, InterfaceC1246960iRf<T> interfaceC1246960iRf, boolean z, String str) {
        this.LIZLLL = interfaceC1247010iRk;
        this.LJ = interfaceC1247000iRj;
        this.LJFF = function1;
        this.LJI = interfaceC1246960iRf;
        this.LJII = z;
        this.LJIIIIZZ = str;
    }
}
