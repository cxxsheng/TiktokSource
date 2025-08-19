package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968350bCI {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("coupon")
    public final C968330bCG LIZIZ;

    @SerializedName("item")
    public final C964730b6S LIZJ;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final C418401dD LIZLLL;

    @SerializedName("hot_word")
    public final C409420Fuj LJ;

    @SerializedName("activity")
    public final C968090bBs LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968350bCI)) {
            return false;
        }
        C968350bCI c968350bCI = (C968350bCI) obj;
        return Intrinsics.areEqual(this.LIZ, c968350bCI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968350bCI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968350bCI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968350bCI.LIZLLL) && Intrinsics.areEqual(this.LJ, c968350bCI.LJ) && Intrinsics.areEqual(this.LJFF, c968350bCI.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C968330bCG c968330bCG = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c968330bCG == null ? 0 : c968330bCG.hashCode())) * 31;
        C964730b6S c964730b6S = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c964730b6S == null ? 0 : c964730b6S.hashCode())) * 31;
        C418401dD c418401dD = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c418401dD == null ? 0 : c418401dD.hashCode())) * 31;
        C409420Fuj c409420Fuj = this.LJ;
        int iHashCode5 = (iHashCode4 + (c409420Fuj == null ? 0 : c409420Fuj.hashCode())) * 31;
        C968090bBs c968090bBs = this.LJFF;
        return iHashCode5 + (c968090bBs != null ? c968090bBs.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Content(mediaType=");
        sb.append(this.LIZ);
        sb.append(", coupon=");
        sb.append(this.LIZIZ);
        sb.append(", item=");
        sb.append(this.LIZJ);
        sb.append(", comment=");
        sb.append(this.LIZLLL);
        sb.append(", hotWord=");
        sb.append(this.LJ);
        sb.append(", activity=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968090bBs LIZ() {
        return this.LJFF;
    }

    public final C968330bCG LIZIZ() {
        return this.LIZIZ;
    }

    public final C409420Fuj LIZJ() {
        return this.LJ;
    }

    public final C964730b6S LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public C968350bCI() {
        this(null, null, null, null, null, null);
    }

    public C968350bCI(Integer num, C968330bCG c968330bCG, C964730b6S c964730b6S, C418401dD c418401dD, C409420Fuj c409420Fuj, C968090bBs c968090bBs) {
        this.LIZ = num;
        this.LIZIZ = c968330bCG;
        this.LIZJ = c964730b6S;
        this.LIZLLL = c418401dD;
        this.LJ = c409420Fuj;
        this.LJFF = c968090bBs;
    }
}
