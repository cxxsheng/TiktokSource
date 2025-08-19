package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748610vUm {

    @SerializedName("day")
    public long LIZ;

    @SerializedName("pet_info")
    public String LIZIZ;

    @SerializedName("server_version")
    public String LIZJ;

    @SerializedName("client_continue_level")
    public String LIZLLL;

    @SerializedName("pet_global_version")
    public Integer LJ;

    @SerializedName("achieve_version")
    public String LJFF;

    @SerializedName("version_map")
    public Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748610vUm)) {
            return false;
        }
        C1748610vUm c1748610vUm = (C1748610vUm) obj;
        return this.LIZ == c1748610vUm.LIZ && Intrinsics.areEqual(this.LIZIZ, c1748610vUm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1748610vUm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1748610vUm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1748610vUm.LJ) && Intrinsics.areEqual(this.LJFF, c1748610vUm.LJFF) && Intrinsics.areEqual(this.LJI, c1748610vUm.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetElfAchieveVersion(day=");
        sb.append(this.LIZ);
        sb.append(", petInfo=");
        sb.append(this.LIZIZ);
        sb.append(", serverVersion=");
        sb.append(this.LIZJ);
        sb.append(", clientContinueLevel=");
        sb.append(this.LIZLLL);
        sb.append(", globalVersion=");
        sb.append(this.LJ);
        sb.append(", achieveVersion=");
        sb.append(this.LJFF);
        sb.append(", versionMap=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final Map<String, String> LJI() {
        return this.LJI;
    }

    public C1748610vUm() {
        this(0L, null, null, null, 0, null, null);
    }

    public final void LJII(String str) {
        this.LJFF = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIIZ(long j) {
        this.LIZ = j;
    }

    public final void LJIIJ(Integer num) {
        this.LJ = num;
    }

    public final void LJIIJJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIL(String str) {
        this.LIZJ = str;
    }

    public final void LJIILIIL(Map<String, String> map) {
        this.LJI = map;
    }

    public C1748610vUm(long j, String str, String str2, String str3, Integer num, String str4, Map<String, String> map) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = str4;
        this.LJI = map;
    }
}
