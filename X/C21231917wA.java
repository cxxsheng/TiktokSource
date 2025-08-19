package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21231917wA {
    public final List<C21232417wF> LIZ;
    public final List<C21232417wF> LIZIZ;
    public final List<Long> LIZJ;
    public final List<Long> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21231917wA) {
            return CheckNpe.checkEqual(((C21231917wA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UgcGiftData:%s,%s,%s,%s", LIZ());
    }

    public C21231917wA(List<C21232417wF> saleList, List<C21232417wF> poolList, List<Long> topList, List<Long> dislikeList) {
        Intrinsics.checkNotNullParameter(saleList, "saleList");
        Intrinsics.checkNotNullParameter(poolList, "poolList");
        Intrinsics.checkNotNullParameter(topList, "topList");
        Intrinsics.checkNotNullParameter(dislikeList, "dislikeList");
        this.LIZ = saleList;
        this.LIZIZ = poolList;
        this.LIZJ = topList;
        this.LIZLLL = dislikeList;
    }
}
