package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970330bFU {

    @SerializedName("message_info")
    public final C970360bFX LIZ;

    @SerializedName("punish_id_list")
    public final List<Long> LIZIZ;

    @SerializedName("last_update")
    public final Long LIZJ;

    @SerializedName("is_punished")
    public final boolean LIZLLL;

    @SerializedName("disable_im_action")
    public final Boolean LJ;

    @SerializedName("disable_im_action_expire_time")
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970330bFU)) {
            return false;
        }
        C970330bFU c970330bFU = (C970330bFU) obj;
        return Intrinsics.areEqual(this.LIZ, c970330bFU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970330bFU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970330bFU.LIZJ) && this.LIZLLL == c970330bFU.LIZLLL && Intrinsics.areEqual(this.LJ, c970330bFU.LJ) && Intrinsics.areEqual(this.LJFF, c970330bFU.LJFF);
    }

    public final int hashCode() {
        C970360bFX c970360bFX = this.LIZ;
        int iHashCode = (c970360bFX == null ? 0 : c970360bFX.hashCode()) * 31;
        List<Long> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Boolean bool = this.LJ;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LJFF;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImBanInfo(info=");
        sb.append(this.LIZ);
        sb.append(", punishIdList=");
        sb.append(this.LIZIZ);
        sb.append(", lastUpdate=");
        sb.append(this.LIZJ);
        sb.append(", isPunished=");
        sb.append(this.LIZLLL);
        sb.append(", disableImAction=");
        sb.append(this.LJ);
        sb.append(", disableImActionExpireTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LJFF;
    }

    public final C970360bFX LIZJ() {
        return this.LIZ;
    }

    public final Long LIZLLL() {
        return this.LIZJ;
    }

    public final List<Long> LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C970330bFU() {
        this(null, null, null, false, Boolean.FALSE, null);
    }

    public C970330bFU(C970360bFX c970360bFX, List<Long> list, Long l, boolean z, Boolean bool, Long l2) {
        this.LIZ = c970360bFX;
        this.LIZIZ = list;
        this.LIZJ = l;
        this.LIZLLL = z;
        this.LJ = bool;
        this.LJFF = l2;
    }
}
