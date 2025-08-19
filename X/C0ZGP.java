package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZGP, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZGP {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZGP) {
            return CheckNpe.checkEqual(((C0ZGP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchMusicBulletPlayerHelper$PlayingStatus:%s,%s,%s", LIZ());
    }

    public C0ZGP(int i, long j, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
    }
}
