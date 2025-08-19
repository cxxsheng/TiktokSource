package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ZQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZQ {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16ZQ) {
            return CheckNpe.checkEqual(((C16ZQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditGoodsAnchorExtension$OriginalAnchorData:%s,%s,%s,%s,%s", LIZ());
    }

    public C16ZQ(int i, int i2, int i3, String poiId, String spuId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = poiId;
        this.LIZLLL = spuId;
        this.LJ = i3;
    }
}
