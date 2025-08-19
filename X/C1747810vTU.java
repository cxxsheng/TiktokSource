package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747810vTU {

    @SerializedName("stage")
    public final String LIZ;

    @SerializedName("color")
    public String LIZIZ;

    @SerializedName("expire")
    public final String LIZJ;

    @SerializedName("is_max")
    public final boolean LIZLLL;

    @SerializedName("pet_id")
    public final String LJ;

    @SerializedName("card_info")
    public final Map<String, C1747750vTO> LJFF;

    @SerializedName("version")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1747810vTU)) {
            return false;
        }
        C1747810vTU c1747810vTU = (C1747810vTU) obj;
        return Intrinsics.areEqual(this.LIZ, c1747810vTU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1747810vTU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1747810vTU.LIZJ) && this.LIZLLL == c1747810vTU.LIZLLL && Intrinsics.areEqual(this.LJ, c1747810vTU.LJ) && Intrinsics.areEqual(this.LJFF, c1747810vTU.LJFF) && Intrinsics.areEqual(this.LJI, c1747810vTU.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, C1747750vTO> map = this.LJFF;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetElfConversationParenting(stage=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", expire=");
        sb.append(this.LIZJ);
        sb.append(", isMax=");
        sb.append(this.LIZLLL);
        sb.append(", petId=");
        sb.append(this.LJ);
        sb.append(", cardInfo=");
        sb.append(this.LJFF);
        sb.append(", version=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C1747750vTO> LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C1747810vTU() {
        this(null, null, null, false, null, null, null);
    }

    public C1747810vTU(String str, String str2, String str3, boolean z, String str4, Map<String, C1747750vTO> map, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = str4;
        this.LJFF = map;
        this.LJI = str5;
    }
}
