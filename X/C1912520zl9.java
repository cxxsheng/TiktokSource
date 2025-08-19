package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912520zl9 {

    @SerializedName("viewStub")
    public final boolean LIZ;

    @SerializedName("mergeDisable")
    public final boolean LIZIZ;

    @SerializedName("mergeOldDataWhenEmpty")
    public final boolean LIZJ;

    @SerializedName("loadStrategy")
    public String LIZLLL;

    @SerializedName("isScroll")
    public final boolean LJ;

    @SerializedName("enablePresetSizeCache")
    public Boolean LJFF;

    @SerializedName("isPreloadInBody")
    public Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1912520zl9)) {
            return false;
        }
        C1912520zl9 c1912520zl9 = (C1912520zl9) obj;
        return this.LIZ == c1912520zl9.LIZ && this.LIZIZ == c1912520zl9.LIZIZ && this.LIZJ == c1912520zl9.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1912520zl9.LIZLLL) && this.LJ == c1912520zl9.LJ && Intrinsics.areEqual(this.LJFF, c1912520zl9.LJFF) && Intrinsics.areEqual(this.LJI, c1912520zl9.LJI);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LJFF;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(viewStub=");
        sb.append(this.LIZ);
        sb.append(", mergeDisable=");
        sb.append(this.LIZIZ);
        sb.append(", mergeOldDataWhenEmpty=");
        sb.append(this.LIZJ);
        sb.append(", loadStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", isScroll=");
        sb.append(this.LJ);
        sb.append(", enablePresetSizeCache=");
        sb.append(this.LJFF);
        sb.append(", isPreloadInBody=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public C1912520zl9() {
        this(false, false, false, null, false, null, null);
    }

    public C1912520zl9(boolean z, boolean z2, boolean z3, String str, boolean z4, Boolean bool, Boolean bool2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = str;
        this.LJ = z4;
        this.LJFF = bool;
        this.LJI = bool2;
    }
}
