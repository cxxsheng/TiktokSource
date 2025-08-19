package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968800bD1 {

    @SerializedName("uid")
    public String LIZ;

    @SerializedName("sec_uid")
    public String LIZIZ;

    @SerializedName("nick_name")
    public String LIZJ;

    @SerializedName("group_nickname")
    public String LIZLLL;

    @SerializedName("remark_name")
    public String LJ;

    @SerializedName("follow_status")
    public int LJFF;

    @SerializedName("avatar_thumb")
    public String LJI;

    @SerializedName("gender")
    public int LJII;

    @SerializedName("role_ids")
    public List<Long> LJIIIIZZ;

    @SerializedName("is_b_account")
    public final boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968800bD1)) {
            return false;
        }
        C968800bD1 c968800bD1 = (C968800bD1) obj;
        return Intrinsics.areEqual(this.LIZ, c968800bD1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968800bD1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968800bD1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968800bD1.LIZLLL) && Intrinsics.areEqual(this.LJ, c968800bD1.LJ) && this.LJFF == c968800bD1.LJFF && Intrinsics.areEqual(this.LJI, c968800bD1.LJI) && this.LJII == c968800bD1.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c968800bD1.LJIIIIZZ) && this.LJIIIZ == c968800bD1.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJFF) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJII) * 31;
        List<Long> list = this.LJIIIIZZ;
        return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMHunterUser(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", nickName=");
        sb.append(this.LIZJ);
        sb.append(", groupNickName=");
        sb.append(this.LIZLLL);
        sb.append(", remarkName=");
        sb.append(this.LJ);
        sb.append(", followStatus=");
        sb.append(this.LJFF);
        sb.append(", avatarThumb=");
        sb.append(this.LJI);
        sb.append(", gender=");
        sb.append(this.LJII);
        sb.append(", roleIds=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isBAccount=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968800bD1() {
        this(null, null, null, null, null, 0, null, -1, null, false);
    }

    public C968800bD1(String str, String str2, String str3, String str4, String str5, int i, String str6, int i2, List<Long> list, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = i;
        this.LJI = str6;
        this.LJII = i2;
        this.LJIIIIZZ = list;
        this.LJIIIZ = z;
    }
}
