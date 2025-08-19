package X;

/* renamed from: X.0g9M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158730g9M implements InterfaceC1156120g59 {
    public final C1159010g9o LIZ;
    public final InterfaceC1158650g9E LIZIZ;

    public final C1158610g9A LIZ() {
        C1158790g9S c1158790g9S;
        InterfaceC1159910gBG interfaceC1159910gBG;
        C1159010g9o c1159010g9o = this.LIZ;
        if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null && (interfaceC1159910gBG = c1158790g9S.LIZIZ) != null) {
            return interfaceC1159910gBG.getExtraConfig();
        }
        return null;
    }

    public C1158730g9M(C1159010g9o c1159010g9o) {
        C1158880g9b c1158880g9b;
        this.LIZ = c1159010g9o;
        if (c1159010g9o != null && (c1158880g9b = c1159010g9o.LIZ) != null) {
            this.LIZIZ = c1158880g9b.LIZJ;
        }
    }
}
