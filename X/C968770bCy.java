package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968770bCy {

    @SerializedName("delay_time")
    public final long LIZ;

    @SerializedName("product_id_card")
    public final List<String> LIZIZ;

    @SerializedName("product_id_card_more")
    public final List<String> LIZJ;

    @SerializedName("poi_id")
    public final String LIZLLL;

    @SerializedName("need_preload")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968770bCy)) {
            return false;
        }
        C968770bCy c968770bCy = (C968770bCy) obj;
        return this.LIZ == c968770bCy.LIZ && Intrinsics.areEqual(this.LIZIZ, c968770bCy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968770bCy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968770bCy.LIZLLL) && this.LJ == c968770bCy.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LIZLLL;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiShelfPitayaResult(delayTime=");
        sb.append(this.LIZ);
        sb.append(", productCardList=");
        sb.append(this.LIZIZ);
        sb.append(", productCardMoreList=");
        sb.append(this.LIZJ);
        sb.append(", poiId=");
        sb.append(this.LIZLLL);
        sb.append(", needPreoload=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public C968770bCy() {
        this(0L, null, null, null, false);
    }

    public C968770bCy(long j, List<String> list, List<String> list2, String str, boolean z) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = str;
        this.LJ = z;
    }
}
