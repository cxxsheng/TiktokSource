package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409960Fvb {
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
        if (obj instanceof C409960Fvb) {
            return CheckNpe.checkEqual(((C409960Fvb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletMusicPlayHelper$PlayingStatus:%s,%s,%s", LIZ());
    }

    public C409960Fvb(int i, long j, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
    }
}
