package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681711si {

    @SerializedName("reserved_total_by_game")
    public final Long LIZ;

    @SerializedName("show_reserved_total")
    public final Boolean LIZIZ;

    @SerializedName("support_platforms")
    public final Long LIZJ;

    @SerializedName("notice_list")
    public final List<C19684911tE> LIZLLL;

    @SerializedName("official_account_info")
    public final C19682411sp LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19681711si)) {
            return false;
        }
        C19681711si c19681711si = (C19681711si) obj;
        return Intrinsics.areEqual(this.LIZ, c19681711si.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19681711si.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19681711si.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19681711si.LIZLLL) && Intrinsics.areEqual(this.LJ, c19681711si.LJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<C19684911tE> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        C19682411sp c19682411sp = this.LJ;
        return iHashCode4 + (c19682411sp != null ? c19682411sp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameOrderBasicInfoDataV3(totalReservedNum=");
        sb.append(this.LIZ);
        sb.append(", showReservedTotal=");
        sb.append(this.LIZIZ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZJ);
        sb.append(", reserveNoticeList=");
        sb.append(this.LIZLLL);
        sb.append(", officialAccountInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19682411sp LIZ() {
        return this.LJ;
    }

    public final List<C19684911tE> LIZIZ() {
        return this.LIZLLL;
    }

    public C19681711si() {
        this(null, Boolean.FALSE, 0L, null, null);
    }

    public C19681711si(Long l, Boolean bool, Long l2, List<C19684911tE> list, C19682411sp c19682411sp) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = l2;
        this.LIZLLL = list;
        this.LJ = c19682411sp;
    }
}
