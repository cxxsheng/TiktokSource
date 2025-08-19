package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249100iV7 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("need_check_permission")
    public final boolean LIZIZ;

    @SerializedName("need_stack")
    public final boolean LIZJ;

    @SerializedName("timon_out_time")
    public final long LIZLLL;

    @SerializedName("max_api_count")
    public final long LJ;

    @SerializedName("url_position_in_page")
    public final C1249140iVB[] LJFF;

    @SerializedName("permission_api_map")
    public final Map<Integer, C5730025d> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249100iV7)) {
            return false;
        }
        C1249100iV7 c1249100iV7 = (C1249100iV7) obj;
        return this.LIZ == c1249100iV7.LIZ && this.LIZIZ == c1249100iV7.LIZIZ && this.LIZJ == c1249100iV7.LIZJ && this.LIZLLL == c1249100iV7.LIZLLL && this.LJ == c1249100iV7.LJ && Intrinsics.areEqual(this.LJFF, c1249100iV7.LJFF) && Intrinsics.areEqual(this.LJI, c1249100iV7.LJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.LIZIZ;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (((i + i2) * 31) + (this.LIZJ ? 1 : 0)) * 31;
        long j = this.LIZLLL;
        int i4 = (i3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i5 = (i4 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C1249140iVB[] c1249140iVBArr = this.LJFF;
        int iHashCode = (i5 + (c1249140iVBArr != null ? Arrays.hashCode(c1249140iVBArr) : 0)) * 31;
        Map<Integer, C5730025d> map = this.LJI;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReasonablePermissionConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", needCheckPermission=");
        sb.append(this.LIZIZ);
        sb.append(", needStack=");
        sb.append(this.LIZJ);
        sb.append(", timeOutTime=");
        sb.append(this.LIZLLL);
        sb.append(", maxApiCount=");
        sb.append(this.LJ);
        sb.append(", urlPositionInPage=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", permissionApiMap=");
        sb.append(this.LJI);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final Map<Integer, C5730025d> LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final C1249140iVB[] LJFF() {
        return this.LJFF;
    }

    public C1249100iV7(boolean z, boolean z2, boolean z3, long j, long j2, C1249140iVB[] c1249140iVBArr, Map<Integer, C5730025d> map) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = c1249140iVBArr;
        this.LJI = map;
    }
}
