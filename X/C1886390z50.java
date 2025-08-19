package X;

import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;

/* renamed from: X.0z50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886390z50 implements InterfaceC1886640z5P {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final InterfaceC1886640z5P LIZLLL;

    @Override // X.InterfaceC1886480z59
    public final InterfaceC1884740z2L LIZ() {
        return this.LIZLLL.LIZ();
    }

    @Override // X.InterfaceC1886400z51
    public final int LIZIZ() {
        return this.LIZLLL.LIZIZ();
    }

    @Override // X.InterfaceC1886400z51
    public final int LIZJ() {
        return this.LIZLLL.LIZJ();
    }

    @Override // X.InterfaceC1886480z59
    public final Integer LIZLLL() {
        return this.LIZLLL.LIZLLL();
    }

    @Override // X.InterfaceC1886400z51
    public final String LJ() {
        return this.LIZLLL.LJ();
    }

    @Override // X.InterfaceC1886480z59
    public final String LJFF() {
        return this.LIZLLL.LJFF();
    }

    @Override // X.InterfaceC1886480z59
    public final InterfaceC1884740z2L LJI() {
        return this.LIZLLL.LJI();
    }

    @Override // X.InterfaceC1886400z51
    public final boolean LJII(String str, String str2) {
        return this.LIZLLL.LJII(str, str2);
    }

    @Override // X.InterfaceC1886640z5P
    public final String LJIIIIZZ() {
        return this.LIZLLL.LJIIIIZZ();
    }

    @Override // X.InterfaceC1886400z51
    public final boolean LJIIIZ() {
        return this.LIZLLL.LJIIIZ();
    }

    @Override // X.InterfaceC1886480z59
    public final boolean LJIIJ() {
        return this.LIZLLL.LJIIJ();
    }

    @Override // X.InterfaceC1886630z5O
    public final InterfaceC1886400z51 LJIIJJI() {
        return this.LIZLLL.LJIIJJI();
    }

    @Override // X.InterfaceC1886400z51
    public final String getFlag() {
        return this.LIZLLL.getFlag();
    }

    @Override // X.InterfaceC1886400z51
    public final String getFormat() {
        return this.LIZLLL.getFormat();
    }

    @Override // X.InterfaceC1886400z51
    public final String getImageUri() {
        return this.LIZLLL.getImageUri();
    }

    @Override // X.InterfaceC1886480z59
    public final InterfaceC1884740z2L getQuality() {
        return this.LIZLLL.getQuality();
    }

    @Override // X.InterfaceC1886630z5O
    public final InterfaceC1886670z5S getQuery() {
        return this.LIZLLL.getQuery();
    }

    @Override // X.InterfaceC1886400z51
    public final String getServiceId() {
        return this.LIZLLL.getServiceId();
    }

    public final String LJIIL() {
        return this.LIZLLL.LJIIIIZZ();
    }

    public final void LJIILIIL() {
        ECImageMultiSizeReuseOpt.InnerLruCache innerLruCacheLJ;
        ECImageMultiSizeReuseOpt eCImageMultiSizeReuseOpt = ECImageMultiSizeReuseOpt.LIZ;
        eCImageMultiSizeReuseOpt.getClass();
        String imageUri = getImageUri();
        if (imageUri != null && (innerLruCacheLJ = eCImageMultiSizeReuseOpt.LJ()) != null) {
            innerLruCacheLJ.removeCache(imageUri, this);
        }
    }

    public C1886390z50(String str, int i, int i2, InterfaceC1886640z5P interfaceC1886640z5P) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = interfaceC1886640z5P;
    }
}
