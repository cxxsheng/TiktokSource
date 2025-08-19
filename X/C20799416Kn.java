package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20799416Kn {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20799416Kn) {
            return CheckNpe.checkEqual(((C20799416Kn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiSpuRateListRequestParam:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20799416Kn(int i, int i2, String poiId, long j, String spuId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        this.LIZ = poiId;
        this.LIZIZ = spuId;
        this.LIZJ = j;
        this.LIZLLL = 20;
        this.LJ = i;
        this.LJFF = i2;
    }
}
