package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339981Gbx {

    @SerializedName("play_id")
    public final String LIZ;

    @SerializedName("play_start_time")
    public final Long LIZIZ;

    @SerializedName("play_end_time")
    public final Long LIZJ;

    @SerializedName("share_need_count")
    public final Long LIZLLL;

    @SerializedName("city_info")
    public final List<Object> LJ;

    @SerializedName("merchant_id")
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2339981Gbx)) {
            return false;
        }
        C2339981Gbx c2339981Gbx = (C2339981Gbx) obj;
        return Intrinsics.areEqual(this.LIZ, c2339981Gbx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2339981Gbx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2339981Gbx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2339981Gbx.LIZLLL) && Intrinsics.areEqual(this.LJ, c2339981Gbx.LJ) && Intrinsics.areEqual(this.LJFF, c2339981Gbx.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<Object> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Long l4 = this.LJFF;
        return iHashCode5 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayInfo(playId=");
        sb.append(this.LIZ);
        sb.append(", playStartTime=");
        sb.append(this.LIZIZ);
        sb.append(", playEndTime=");
        sb.append(this.LIZJ);
        sb.append(", shareNeedCount=");
        sb.append(this.LIZLLL);
        sb.append(", cityInfo=");
        sb.append(this.LJ);
        sb.append(", lifeAccountId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2339981Gbx() {
        this(null, 0L, 0L, 0L, null, 0L);
    }

    public C2339981Gbx(String str, Long l, Long l2, Long l3, List<Object> list, Long l4) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = list;
        this.LJFF = l4;
    }
}
