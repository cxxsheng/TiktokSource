package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104520ejv {

    @SerializedName("teen_mode")
    public final boolean LIZ;

    @SerializedName("basic_mode")
    public final boolean LIZIZ;

    @SerializedName("dylite")
    public final Boolean LIZJ;

    @SerializedName("hongkong_macao_tai_version")
    public final boolean LIZLLL;

    @SerializedName("pad")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104520ejv)) {
            return false;
        }
        C1104520ejv c1104520ejv = (C1104520ejv) obj;
        return this.LIZ == c1104520ejv.LIZ && this.LIZIZ == c1104520ejv.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1104520ejv.LIZJ) && this.LIZLLL == c1104520ejv.LIZLLL && Intrinsics.areEqual(this.LJ, c1104520ejv.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode = (((i + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvadeHostInfo(teedMode=");
        sb.append(this.LIZ);
        sb.append(", basicMode=");
        sb.append(this.LIZIZ);
        sb.append(", dylite=");
        sb.append(this.LIZJ);
        sb.append(", hongkongMacaoTaiVersion=");
        sb.append(this.LIZLLL);
        sb.append(", pad=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public C1104520ejv() {
        this(true, true, null, true, null);
    }

    public C1104520ejv(boolean z, boolean z2, Boolean bool, boolean z3, Boolean bool2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = bool;
        this.LIZLLL = z3;
        this.LJ = bool2;
    }
}
