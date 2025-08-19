package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21539619Bf {
    public final Long LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21539619Bf)) {
            return false;
        }
        C21539619Bf c21539619Bf = (C21539619Bf) obj;
        return Intrinsics.areEqual(this.LIZ, c21539619Bf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21539619Bf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21539619Bf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21539619Bf.LIZLLL) && Intrinsics.areEqual(this.LJ, c21539619Bf.LJ) && Intrinsics.areEqual(this.LJFF, c21539619Bf.LJFF) && this.LJI == c21539619Bf.LJI;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(creativeId=");
        sb.append(this.LIZ);
        sb.append(", dislikeId=");
        sb.append(this.LIZIZ);
        sb.append(", dislikeName=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", dislikeType=");
        sb.append(this.LJFF);
        sb.append(", isPositive=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21539619Bf(int i, Long l, String str, String str2, String enterMethod, String dislikeType, List dislikeId) {
        Intrinsics.checkNotNullParameter(dislikeId, "dislikeId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(dislikeType, "dislikeType");
        this.LIZ = l;
        this.LIZIZ = dislikeId;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = enterMethod;
        this.LJFF = dislikeType;
        this.LJI = i;
    }
}
