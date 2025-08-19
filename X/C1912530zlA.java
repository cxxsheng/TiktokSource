package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912530zlA {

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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1912530zlA)) {
            return false;
        }
        C1912530zlA c1912530zlA = (C1912530zlA) obj;
        return this.LIZ == c1912530zlA.LIZ && this.LIZIZ == c1912530zlA.LIZIZ && this.LIZJ == c1912530zlA.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1912530zlA.LIZLLL) && this.LJ == c1912530zlA.LJ && Intrinsics.areEqual(this.LJFF, c1912530zlA.LJFF);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LJFF;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponConfig(viewStub=");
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
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1912530zlA() {
        this(false, false, false, null, false, null);
    }

    public C1912530zlA(boolean z, boolean z2, boolean z3, String str, boolean z4, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = str;
        this.LJ = z4;
        this.LJFF = bool;
    }
}
