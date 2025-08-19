package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681611sh {

    @SerializedName("evaluation_info")
    public final C19684211t7 LIZ;

    @SerializedName("show_safe_tag")
    public final Boolean LIZIZ;

    @SerializedName("has_mini_game")
    public final Boolean LIZJ;

    @SerializedName("notice_list")
    public final List<C19684911tE> LIZLLL;

    @SerializedName("official_account_info")
    public final C19682411sp LJ;

    @SerializedName("pc_configs")
    public final List<C963220b41> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19681611sh)) {
            return false;
        }
        C19681611sh c19681611sh = (C19681611sh) obj;
        return Intrinsics.areEqual(this.LIZ, c19681611sh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19681611sh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19681611sh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19681611sh.LIZLLL) && Intrinsics.areEqual(this.LJ, c19681611sh.LJ) && Intrinsics.areEqual(this.LJFF, c19681611sh.LJFF);
    }

    public final int hashCode() {
        C19684211t7 c19684211t7 = this.LIZ;
        int iHashCode = (c19684211t7 == null ? 0 : c19684211t7.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C19684911tE> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        C19682411sp c19682411sp = this.LJ;
        int iHashCode5 = (iHashCode4 + (c19682411sp == null ? 0 : c19682411sp.hashCode())) * 31;
        List<C963220b41> list2 = this.LJFF;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameBasicInfoDataV3(evaluationInfo=");
        sb.append(this.LIZ);
        sb.append(", showSafeTag=");
        sb.append(this.LIZIZ);
        sb.append(", hasMiniGame=");
        sb.append(this.LIZJ);
        sb.append(", reserveNoticeList=");
        sb.append(this.LIZLLL);
        sb.append(", officialAccountInfo=");
        sb.append(this.LJ);
        sb.append(", pcConfigsInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19684211t7 LIZ() {
        return this.LIZ;
    }

    public final C19682411sp LIZIZ() {
        return this.LJ;
    }

    public final List<C963220b41> LIZJ() {
        return this.LJFF;
    }

    public final List<C19684911tE> LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public C19681611sh() {
        this(null, Boolean.FALSE, Boolean.FALSE, null, null, null);
    }

    public C19681611sh(C19684211t7 c19684211t7, Boolean bool, Boolean bool2, List<C19684911tE> list, C19682411sp c19682411sp, List<C963220b41> list2) {
        this.LIZ = c19684211t7;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = list;
        this.LJ = c19682411sp;
        this.LJFF = list2;
    }
}
