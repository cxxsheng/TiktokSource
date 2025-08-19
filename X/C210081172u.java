package X;

import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210081172u {
    public final IRivalRankRecommendResponse LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C210081172u) {
            return CheckNpe.checkEqual(((C210081172u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendPreloadData:%s,%s,%s,%s", LIZ());
    }

    public C210081172u(IRivalRankRecommendResponse resp, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.LIZ = resp;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
