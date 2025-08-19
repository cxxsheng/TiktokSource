package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19691911uM {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("avatar_uri")
    public final String LIZIZ;

    @SerializedName("notice")
    public final String LIZJ;

    @SerializedName("member_count")
    public final Long LIZLLL;

    @SerializedName("group_id")
    public final String LJ;

    @SerializedName("apply_status")
    public final Integer LJFF;

    @SerializedName("entry_limit")
    public final List<C2511709m4> LJI;

    @SerializedName("owner_uid")
    public final Long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19691911uM)) {
            return false;
        }
        C19691911uM c19691911uM = (C19691911uM) obj;
        return Intrinsics.areEqual(this.LIZ, c19691911uM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19691911uM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19691911uM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19691911uM.LIZLLL) && Intrinsics.areEqual(this.LJ, c19691911uM.LJ) && Intrinsics.areEqual(this.LJFF, c19691911uM.LJFF) && Intrinsics.areEqual(this.LJI, c19691911uM.LJI) && Intrinsics.areEqual(this.LJII, c19691911uM.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        List<C2511709m4> list = this.LJI;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.LJII;
        return iHashCode7 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameFansGroupData(name=");
        sb.append(this.LIZ);
        sb.append(", avartarUrl=");
        sb.append(this.LIZIZ);
        sb.append(", notice=");
        sb.append(this.LIZJ);
        sb.append(", memberCount=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", applyStatus=");
        sb.append(this.LJFF);
        sb.append(", entryLimit=");
        sb.append(this.LJI);
        sb.append(", ownerUid=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C2511709m4> LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Long LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final Long LJII() {
        return this.LJII;
    }

    public C19691911uM() {
        this(null, null, null, null, null, null, null, null);
    }

    public C19691911uM(String str, String str2, String str3, Long l, String str4, Integer num, List<C2511709m4> list, Long l2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = str4;
        this.LJFF = num;
        this.LJI = list;
        this.LJII = l2;
    }
}
