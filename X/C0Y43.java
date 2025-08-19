package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y43, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y43 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0Y43) {
            return CheckNpe.checkEqual(((C0Y43) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PaidCover$SpuAndEpisodeInfo:%s,%s,%s,%s", LIZ());
    }

    public C0Y43(String spuId, String episodeRank, String episodeId, String spuType) {
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(episodeRank, "episodeRank");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(spuType, "spuType");
        this.LIZ = spuId;
        this.LIZIZ = episodeRank;
        this.LIZJ = episodeId;
        this.LIZLLL = spuType;
    }
}
