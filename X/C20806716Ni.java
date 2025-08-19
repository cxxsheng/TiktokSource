package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20806716Ni {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20806716Ni) {
            return CheckNpe.checkEqual(((C20806716Ni) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PendingCache:%s,%s,%s,%s,%s", LIZ());
    }

    public C20806716Ni(long j, String poiId, String spuId, String bizCode, String cacheData) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        this.LIZ = j;
        this.LIZIZ = poiId;
        this.LIZJ = spuId;
        this.LIZLLL = bizCode;
        this.LJ = cacheData;
    }
}
