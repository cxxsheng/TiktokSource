package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0bvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996240bvH implements InterfaceC1001690c44 {
    public long LIZIZ;
    public long LIZJ;
    public long LIZ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public final Map<String, String> LJI = new LinkedHashMap();

    @Override // X.InterfaceC1001690c44
    public final long LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1001690c44
    public final long LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1001690c44
    public final long LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1001690c44
    public final Map<String, String> getExtraParams() {
        return this.LJI;
    }

    @Override // X.InterfaceC1001690c44
    public final long LIZJ() {
        return this.LIZIZ - this.LIZ;
    }

    @Override // X.InterfaceC1001690c44
    public final long LJFF() {
        return this.LIZJ - this.LIZ;
    }

    @Override // X.InterfaceC1001690c44
    public final long LIZ() {
        return (((this.LIZIZ - this.LIZ) - this.LIZLLL) - this.LJ) - this.LJFF;
    }
}
