package X;

import android.os.Bundle;

/* renamed from: X.0Uzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC794750Uzm extends AbstractC794700Uzh implements C0VIV {
    public String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public final C0V0G LJFF = C798630VEk.LIZ();

    public AbstractC794750Uzm(String str) {
        this.LIZLLL = str;
    }

    @Override // X.C0VIV
    public final void LJ(C0V1C c0v1c) throws NumberFormatException {
        AbstractC794700Uzh.LJI(c0v1c);
        ((C794740Uzl) this).LIZJ(c0v1c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0Uzk] */
    @Override // X.C0VIV
    public final void LIZ(Bundle bundle) {
        this.LIZIZ = bundle.getString("access_token");
        this.LIZJ = bundle.getString("carrier_from");
        this.LJ = bundle.getString("carrier_app_id");
        this.LJFF.LJIIL(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LIZ, new AbstractC794410UzE() { // from class: X.0Uzk
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794220Uyv> c0v19) {
                ((C794740Uzl) this.c).LIZLLL(c0v19);
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794220Uyv> c0v19, int i) {
                ((C794740Uzl) this.c).LIZJ(AbstractC794700Uzh.LJFF(c0v19));
            }
        });
    }
}
