package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20461814vF {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("notice_id")
    public String LIZJ;

    @SerializedName("action_status")
    public int LIZLLL;

    @SerializedName("action_res")
    public final C0X2C LJ;

    @SerializedName("item_disable")
    public final Boolean LJFF;

    @SerializedName("notice_disable")
    public final Boolean LJI;

    @SerializedName("fail_groups")
    public final List<Integer> LJII;

    @SerializedName("disable_keys")
    public final List<String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20461814vF)) {
            return false;
        }
        C20461814vF c20461814vF = (C20461814vF) obj;
        return this.LIZ == c20461814vF.LIZ && Intrinsics.areEqual(this.LIZIZ, c20461814vF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20461814vF.LIZJ) && this.LIZLLL == c20461814vF.LIZLLL && Intrinsics.areEqual(this.LJ, c20461814vF.LJ) && Intrinsics.areEqual(this.LJFF, c20461814vF.LJFF) && Intrinsics.areEqual(this.LJI, c20461814vF.LJI) && Intrinsics.areEqual(this.LJII, c20461814vF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20461814vF.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        C0X2C c0x2c = this.LJ;
        int iHashCode3 = (iHashCode2 + (c0x2c == null ? 0 : c0x2c.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Integer> list = this.LJII;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJIIIIZZ;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeActionDispatchResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", nid=");
        sb.append(this.LIZJ);
        sb.append(", actionStatus=");
        sb.append(this.LIZLLL);
        sb.append(", actionRsp=");
        sb.append(this.LJ);
        sb.append(", itemDisable=");
        sb.append(this.LJFF);
        sb.append(", noticeDisable=");
        sb.append(this.LJI);
        sb.append(", foldFailGroups=");
        sb.append(this.LJII);
        sb.append(", disableKeys=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0X2C LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final List<Integer> LJ() {
        return this.LJII;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final Boolean LJII() {
        return this.LJI;
    }

    public C20461814vF() {
        this(0, "", "", 1, null, Boolean.FALSE, Boolean.FALSE, null, null);
    }

    public C20461814vF(int i, String str, String str2, int i2, C0X2C c0x2c, Boolean bool, Boolean bool2, List<Integer> list, List<String> list2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = c0x2c;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = list;
        this.LJIIIIZZ = list2;
    }
}
