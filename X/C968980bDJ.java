package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968980bDJ {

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
        if (!(obj instanceof C968980bDJ)) {
            return false;
        }
        C968980bDJ c968980bDJ = (C968980bDJ) obj;
        return Intrinsics.areEqual(this.LIZ, c968980bDJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968980bDJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968980bDJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968980bDJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c968980bDJ.LJ) && Intrinsics.areEqual(this.LJFF, c968980bDJ.LJFF);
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

    public final String LIZ() {
        return this.LJFF;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public C968980bDJ() {
        this(null, null, null, null, null, null);
    }

    public C968980bDJ(List<String> list, String str, Long l, String str2, Boolean bool, String str3) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = str2;
        this.LJ = bool;
        this.LJFF = str3;
    }
}
