package X;

import com.bytedance.keva.Keva;

/* renamed from: X.1BLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207641BLr extends AbstractC2207651BLs {
    public static final C2207641BLr LIZIZ = new C2207641BLr();
    public static final String LIZJ = "c2_did_stay_time";

    @Override // X.AbstractC2207651BLs
    public final String LIZIZ() {
        return LIZJ;
    }

    @Override // X.AbstractC2207651BLs
    public final Object LJ() {
        Keva keva = this.LIZ;
        long j = 0;
        if (keva != null) {
            j = keva.getLong(LIZJ, 0L);
        }
        return Long.valueOf(j);
    }

    @Override // X.AbstractC2207651BLs
    public final boolean LIZJ() {
        Keva keva = this.LIZ;
        long j = 0;
        if (keva != null) {
            j = keva.getLong(LIZJ, 0L);
        }
        if (Long.valueOf(j).longValue() >= AbstractC2207651BLs.LIZ().LJ() * 1000) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2207651BLs
    public final void LIZLLL(Object obj) {
        if (!(obj instanceof Long)) {
            return;
        }
        Keva keva = this.LIZ;
        long j = 0;
        if (keva != null) {
            j = keva.getLong(LIZJ, 0L);
        }
        Keva keva2 = this.LIZ;
        if (keva2 != null) {
            keva2.storeLong(LIZJ, j + ((Number) obj).longValue());
        }
    }
}
