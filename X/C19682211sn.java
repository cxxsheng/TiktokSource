package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19682211sn {

    @SerializedName("reserved_total_by_game")
    public final Long LIZ;

    @SerializedName("show_reserved_total")
    public final Boolean LIZIZ;

    @SerializedName("support_platforms")
    public final Long LIZJ;

    @SerializedName("notice")
    public final C19684911tE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19682211sn)) {
            return false;
        }
        C19682211sn c19682211sn = (C19682211sn) obj;
        return Intrinsics.areEqual(this.LIZ, c19682211sn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19682211sn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19682211sn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19682211sn.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        C19684911tE c19684911tE = this.LIZLLL;
        return iHashCode3 + (c19684911tE != null ? c19684911tE.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameOrderBasicInfoData(totalReservedNum=");
        sb.append(this.LIZ);
        sb.append(", showReservedTotal=");
        sb.append(this.LIZIZ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZJ);
        sb.append(", reserveNotice=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19684911tE LIZ() {
        return this.LIZLLL;
    }

    public C19682211sn() {
        this(null, Boolean.FALSE, 0L, null);
    }

    public C19682211sn(Long l, Boolean bool, Long l2, C19684911tE c19684911tE) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = l2;
        this.LIZLLL = c19684911tE;
    }
}
