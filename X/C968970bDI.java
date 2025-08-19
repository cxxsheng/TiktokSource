package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968970bDI {

    @SerializedName("user_img")
    public final List<String> LIZ;

    @SerializedName("user_name")
    public final String LIZIZ;

    @SerializedName("user_id")
    public final Long LIZJ;

    @SerializedName("sec_user_id")
    public final String LIZLLL;

    @SerializedName("has_draw")
    public final Boolean LJ;

    @SerializedName("life_share_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968970bDI)) {
            return false;
        }
        C968970bDI c968970bDI = (C968970bDI) obj;
        return Intrinsics.areEqual(this.LIZ, c968970bDI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968970bDI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968970bDI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968970bDI.LIZLLL) && Intrinsics.areEqual(this.LJ, c968970bDI.LJ) && Intrinsics.areEqual(this.LJFF, c968970bDI.LJFF);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareUserInfo(userImg=");
        sb.append(this.LIZ);
        sb.append(", userName=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(", secUserId=");
        sb.append(this.LIZLLL);
        sb.append(", hasDraw=");
        sb.append(this.LJ);
        sb.append(", lifeShareId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968970bDI() {
        this(null, null, null, null, null, null);
    }

    public C968970bDI(List<String> list, String str, Long l, String str2, Boolean bool, String str3) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = str2;
        this.LJ = bool;
        this.LJFF = str3;
    }
}
