package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968040bBn {

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName("bundle")
    public final String LIZIZ;

    @SerializedName("count")
    public final int LIZJ;

    @SerializedName("card_type")
    public final Integer LIZLLL;

    @SerializedName("support_tab_id")
    public final List<String> LJ;

    @SerializedName("is_force")
    public final boolean LJFF;

    @SerializedName("fallback_url")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968040bBn)) {
            return false;
        }
        C968040bBn c968040bBn = (C968040bBn) obj;
        return Intrinsics.areEqual(this.LIZ, c968040bBn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968040bBn.LIZIZ) && this.LIZJ == c968040bBn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c968040bBn.LIZLLL) && Intrinsics.areEqual(this.LJ, c968040bBn.LJ) && this.LJFF == c968040bBn.LJFF && Intrinsics.areEqual(this.LJI, c968040bBn.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str3 = this.LJI;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfigV2(channel=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", cardType=");
        sb.append(this.LIZLLL);
        sb.append(", supportTabIds=");
        sb.append(this.LJ);
        sb.append(", isForce=");
        sb.append(this.LJFF);
        sb.append(", fallbackUrl=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C968040bBn() {
        this(null, null, 0, null, null, false, null);
    }

    public C968040bBn(String str, String str2, int i, Integer num, List<String> list, boolean z, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = num;
        this.LJ = list;
        this.LJFF = z;
        this.LJI = str3;
    }
}
