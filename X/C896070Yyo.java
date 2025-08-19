package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896070Yyo {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Set<String> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C896070Yyo() {
        boolean z = false;
        this(z, z, (Set) null, z, z, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C896070Yyo) {
            return CheckNpe.checkEqual(((C896070Yyo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchIntermediatePerformanceOption:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C896070Yyo(boolean z, boolean z2, Set<String> basicAbilityBlackList, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(basicAbilityBlackList, "basicAbilityBlackList");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = basicAbilityBlackList;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
    }

    public /* synthetic */ C896070Yyo(boolean z, boolean z2, Set set, boolean z3, boolean z4, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (Set<String>) ((i & 4) != 0 ? new LinkedHashSet() : set), (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, false);
    }
}
