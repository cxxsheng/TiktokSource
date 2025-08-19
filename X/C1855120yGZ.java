package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855120yGZ {

    @SerializedName("cur_uid")
    public final String LIZ;

    @SerializedName("last_update_time")
    public final long LIZIZ;

    @SerializedName("expire_time")
    public final long LIZJ;

    @SerializedName("draw_quota")
    public final int LIZLLL;

    @SerializedName("used_draw_quota")
    public final int LJ;

    @SerializedName("ticket_detail_list")
    public final List<C403410Fl2> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855120yGZ)) {
            return false;
        }
        C1855120yGZ c1855120yGZ = (C1855120yGZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1855120yGZ.LIZ) && this.LIZIZ == c1855120yGZ.LIZIZ && this.LIZJ == c1855120yGZ.LIZJ && this.LIZLLL == c1855120yGZ.LIZLLL && this.LJ == c1855120yGZ.LJ && Intrinsics.areEqual(this.LJFF, c1855120yGZ.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        List<C403410Fl2> list = this.LJFF;
        return i2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrizeDrawData(curUid=");
        sb.append(this.LIZ);
        sb.append(", lastUpdateTime=");
        sb.append(this.LIZIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZJ);
        sb.append(", drawQuota=");
        sb.append(this.LIZLLL);
        sb.append(", usedDrawQuota=");
        sb.append(this.LJ);
        sb.append(", ticketDetailList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C403410Fl2> LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public C1855120yGZ() {
        this(null, 0L, 0L, 0, 0, null);
    }

    public C1855120yGZ(String str, long j, long j2, int i, int i2, List<C403410Fl2> list) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = list;
    }
}
