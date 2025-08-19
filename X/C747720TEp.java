package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747720TEp {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("client_keys")
    public final List<String> LIZJ;

    @SerializedName("old_version_field")
    public final Map<String, String> LIZLLL;

    @SerializedName("selected")
    public final boolean LJ;

    @SerializedName("tag_name")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C747720TEp)) {
            return false;
        }
        C747720TEp c747720TEp = (C747720TEp) obj;
        return Intrinsics.areEqual(this.LIZ, c747720TEp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c747720TEp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c747720TEp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c747720TEp.LIZLLL) && this.LJ == c747720TEp.LJ && Intrinsics.areEqual(this.LJFF, c747720TEp.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str3 = this.LJFF;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LimitAppGroup(name=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", clientKeys=");
        sb.append(this.LIZJ);
        sb.append(", oldVersionField=");
        sb.append(this.LIZLLL);
        sb.append(", selected=");
        sb.append(this.LJ);
        sb.append(", tagName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Map<String, String> LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public C747720TEp() {
        this(null, null, null, null, false, null);
    }

    public static C747720TEp LIZ(C747720TEp c747720TEp, boolean z) {
        String str = c747720TEp.LIZ;
        String str2 = c747720TEp.LIZIZ;
        List<String> list = c747720TEp.LIZJ;
        Map<String, String> map = c747720TEp.LIZLLL;
        String str3 = c747720TEp.LJFF;
        c747720TEp.getClass();
        return new C747720TEp(str, str2, list, map, z, str3);
    }

    public C747720TEp(String str, String str2, List<String> list, Map<String, String> map, boolean z, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = map;
        this.LJ = z;
        this.LJFF = str3;
    }
}
