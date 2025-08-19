package X;

import android.location.Location;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iV2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249050iV2 {
    public final Location LIZ;
    public final Location LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249050iV2) {
            return CheckNpe.checkEqual(((C1249050iV2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivacySceneManager$LocationCacheData:%s,%s,%s,%s", LIZ());
    }

    public C1249050iV2(Location location, Location location2, long j, long j2) {
        this.LIZ = location;
        this.LIZIZ = location2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
