package X;

import java.util.List;

/* renamed from: X.1Gim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344211Gim implements InterfaceC2344291Giu<C0OTH> {
    public final List<InterfaceC2344221Gin> LIZ;
    public final C0OTH LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC2344291Giu
    public final C0OTH getMessage() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2344291Giu
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final boolean LIZ(C0OTH c0oth) {
        if (this.LIZJ >= this.LIZ.size()) {
            return false;
        }
        List<InterfaceC2344221Gin> list = this.LIZ;
        int i = this.LIZJ;
        return list.get(i).LIZ(new C2344211Gim(list, i + 1, c0oth));
    }

    public C2344211Gim(List<InterfaceC2344221Gin> list, int i, C0OTH c0oth) {
        this.LIZ = list;
        this.LIZJ = i;
        this.LIZIZ = c0oth;
    }
}
