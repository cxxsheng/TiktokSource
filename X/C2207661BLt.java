package X;

import com.bytedance.keva.Keva;

/* renamed from: X.1BLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207661BLt extends AbstractC2207651BLs {
    public static final C2207661BLt LIZIZ = new C2207661BLt();
    public static final String LIZJ = "c2_did_slide_times";

    @Override // X.AbstractC2207651BLs
    public final String LIZIZ() {
        return LIZJ;
    }

    @Override // X.AbstractC2207651BLs
    public final Object LJ() {
        Keva keva = this.LIZ;
        int i = 0;
        if (keva != null) {
            i = keva.getInt(LIZJ, 0);
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC2207651BLs
    public final boolean LIZJ() {
        int i;
        Keva keva = this.LIZ;
        if (keva != null) {
            i = keva.getInt(LIZJ, 0);
        } else {
            i = 0;
        }
        if (Integer.valueOf(i).intValue() < AbstractC2207651BLs.LIZ().LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2207651BLs
    public final void LIZLLL(Object obj) {
        Keva keva = this.LIZ;
        int i = 0;
        if (keva != null) {
            i = keva.getInt(LIZJ, 0);
        }
        Keva keva2 = this.LIZ;
        if (keva2 != null) {
            keva2.storeInt(LIZJ, i + 1);
        }
    }
}
