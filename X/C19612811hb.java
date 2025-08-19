package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19612811hb {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final boolean LJ;

    public C19612811hb() {
        this(null, false, null, false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19612811hb) {
            return CheckNpe.checkEqual(((C19612811hb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderEvent:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public C19612811hb(String gameId, boolean z, String anchorId, boolean z2, int i) {
        ?? r1;
        gameId = (i & 1) != 0 ? "" : gameId;
        anchorId = (i & 2) != 0 ? "" : anchorId;
        z = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            r1 = z;
        } else {
            r1 = 0;
        }
        z2 = (i & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LIZ = gameId;
        this.LIZIZ = anchorId;
        this.LIZJ = z;
        this.LIZLLL = r1;
        this.LJ = z2;
    }
}
