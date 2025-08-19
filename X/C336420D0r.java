package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336420D0r {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("update_params")
    public final Map<String, Object> LIZ;

    @SerializedName("update_pass_through")
    public final List<Map<String, Object>> LIZIZ;

    @SerializedName("btm_fields")
    public final C330710Cr4 LIZJ;

    @SerializedName("optimize_type")
    public final String LIZLLL;

    @SerializedName("update_ultimate_params")
    public final Map<String, String> LJ;

    @SerializedName("diff_schema")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C336420D0r)) {
            return false;
        }
        C336420D0r c336420D0r = (C336420D0r) obj;
        return Intrinsics.areEqual(this.LIZ, c336420D0r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c336420D0r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c336420D0r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c336420D0r.LIZLLL) && Intrinsics.areEqual(this.LJ, c336420D0r.LJ) && Intrinsics.areEqual(this.LJFF, c336420D0r.LJFF);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<Map<String, Object>> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C330710Cr4 c330710Cr4 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c330710Cr4 == null ? 0 : c330710Cr4.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaUniqueParams(updateSchemaParams=");
        sb.append(this.LIZ);
        sb.append(", updatePassThroughParams=");
        sb.append(this.LIZIZ);
        sb.append(", btmFields=");
        sb.append(this.LIZJ);
        sb.append(", optimizeType=");
        sb.append(this.LIZLLL);
        sb.append(", updateUltimateParams=");
        sb.append(this.LJ);
        sb.append(", diffSchema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C330710Cr4 LIZ() {
        return this.LIZJ;
    }

    public final List<Map<String, Object>> LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZJ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJ;
    }

    public C336420D0r() {
        this(null, null, null, null, null, null);
    }

    public final boolean LJ() {
        return Intrinsics.areEqual(this.LIZLLL, ProfileManager.VERSION);
    }

    public final boolean LJFF() {
        return Intrinsics.areEqual(this.LIZLLL, "2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C336420D0r(Map<String, ? extends Object> map, List<? extends Map<String, ? extends Object>> list, C330710Cr4 c330710Cr4, String str, Map<String, String> map2, String str2) {
        this.LIZ = map;
        this.LIZIZ = list;
        this.LIZJ = c330710Cr4;
        this.LIZLLL = str;
        this.LJ = map2;
        this.LJFF = str2;
    }
}
