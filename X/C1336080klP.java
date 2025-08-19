package X;

import com.ss.android.ugc.aweme.trends.collect.TrendsCollectEnhanceResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336080klP extends AbstractC1335980klF {
    public final C1336050klM LIZ;
    public final C1338920kpz LIZIZ;
    public final TrendsCollectEnhanceResponse LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1336080klP) {
            return CheckNpe.checkEqual(((C1336080klP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsCollectResultEnhance:%s,%s,%s", LIZ());
    }

    public C1336080klP(C1336050klM paramsMaterial, C1338920kpz request, TrendsCollectEnhanceResponse response) {
        Intrinsics.checkNotNullParameter(paramsMaterial, "paramsMaterial");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = paramsMaterial;
        this.LIZIZ = request;
        this.LIZJ = response;
    }
}
