package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960270azG {
    public final long LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960270azG) {
            return CheckNpe.checkEqual(((C960270azG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyC2FeedPerfMob$LynxCellStartInfo:%s,%s,%s", LIZ());
    }

    public C960270azG(long j, int i, boolean z) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
