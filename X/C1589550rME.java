package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589550rME extends C1589560rMF {
    public final String LIZLLL;
    public final C1595890rWS LJ;
    public final InterfaceC1586960rI3 LJFF;
    public final boolean LJI;

    @Override // X.C1589560rMF
    public final InterfaceC1586960rI3 LIZ() {
        return this.LJFF;
    }

    @Override // X.C1589560rMF
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C1589560rMF
    public final C1595890rWS LIZJ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1589550rME(String payload, C1595890rWS c1595890rWS, InterfaceC1586960rI3 interfaceC1586960rI3, boolean z) {
        super(payload, c1595890rWS, interfaceC1586960rI3);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZLLL = payload;
        this.LJ = c1595890rWS;
        this.LJFF = interfaceC1586960rI3;
        this.LJI = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1589550rME(String str, C1595890rWS c1595890rWS, C1587950rJe c1587950rJe, int i) {
        boolean z;
        c1595890rWS = (i & 2) != 0 ? null : c1595890rWS;
        c1587950rJe = (i & 4) != 0 ? null : c1587950rJe;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(str, c1595890rWS, c1587950rJe, z);
    }
}
