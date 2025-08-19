package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790710wag {

    @SerializedName("enable_all")
    public final boolean LIZ;

    @SerializedName("enable_id_list")
    public final Set<String> LIZIZ;

    @SerializedName("enable_type_list")
    public final Set<String> LIZJ;

    @SerializedName("enable_domain_list")
    public final Set<String> LIZLLL;

    @SerializedName("disable_id_list")
    public final Set<String> LJ;

    @SerializedName("delay_time")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790710wag)) {
            return false;
        }
        C1790710wag c1790710wag = (C1790710wag) obj;
        return this.LIZ == c1790710wag.LIZ && Intrinsics.areEqual(this.LIZIZ, c1790710wag.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1790710wag.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1790710wag.LIZLLL) && Intrinsics.areEqual(this.LJ, c1790710wag.LJ) && this.LJFF == c1790710wag.LJFF;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Set<String> set = this.LIZIZ;
        int iHashCode = (i + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (set2 == null ? 0 : set2.hashCode())) * 31;
        Set<String> set3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (set3 == null ? 0 : set3.hashCode())) * 31;
        Set<String> set4 = this.LJ;
        return ((iHashCode3 + (set4 != null ? set4.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PizzaVerifyDelayConfig(enableAll=");
        sb.append(this.LIZ);
        sb.append(", enableIdList=");
        sb.append(this.LIZIZ);
        sb.append(", enableTypeList=");
        sb.append(this.LIZJ);
        sb.append(", enableDomainList=");
        sb.append(this.LIZLLL);
        sb.append(", disableIdList=");
        sb.append(this.LJ);
        sb.append(", delayTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final Set<String> LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final Set<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final Set<String> LJ() {
        return this.LIZIZ;
    }

    public final Set<String> LJFF() {
        return this.LIZJ;
    }

    public C1790710wag() {
        this(false, null, null, null, null, -1);
    }

    public C1790710wag(boolean z, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, int i) {
        this.LIZ = z;
        this.LIZIZ = set;
        this.LIZJ = set2;
        this.LIZLLL = set3;
        this.LJ = set4;
        this.LJFF = i;
    }
}
