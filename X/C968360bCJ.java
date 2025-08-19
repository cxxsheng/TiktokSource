package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968360bCJ {

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final C2198608cf LIZ;

    @SerializedName("explain")
    public final C1064003z9 LIZIZ;

    @SerializedName("selected_info")
    public final C968310bCE LIZJ;

    @SerializedName("marquee")
    public final List<C958580awX> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968360bCJ)) {
            return false;
        }
        C968360bCJ c968360bCJ = (C968360bCJ) obj;
        return Intrinsics.areEqual(this.LIZ, c968360bCJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968360bCJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968360bCJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968360bCJ.LIZLLL);
    }

    public final int hashCode() {
        C2198608cf c2198608cf = this.LIZ;
        int iHashCode = (c2198608cf == null ? 0 : c2198608cf.hashCode()) * 31;
        C1064003z9 c1064003z9 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1064003z9 == null ? 0 : c1064003z9.hashCode())) * 31;
        C968310bCE c968310bCE = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c968310bCE == null ? 0 : c968310bCE.hashCode())) * 31;
        List<C958580awX> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SinglePointData(buyerSHowVO=");
        sb.append(this.LIZ);
        sb.append(", recDishVO=");
        sb.append(this.LIZIZ);
        sb.append(", superDiscountVO=");
        sb.append(this.LIZJ);
        sb.append(", marqueeVO=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2198608cf LIZ() {
        return this.LIZ;
    }

    public final List<C958580awX> LIZIZ() {
        return this.LIZLLL;
    }

    public final C1064003z9 LIZJ() {
        return this.LIZIZ;
    }

    public final C968310bCE LIZLLL() {
        return this.LIZJ;
    }

    public C968360bCJ() {
        this(null, null, null, null);
    }

    public C968360bCJ(C2198608cf c2198608cf, C1064003z9 c1064003z9, C968310bCE c968310bCE, List<C958580awX> list) {
        this.LIZ = c2198608cf;
        this.LIZIZ = c1064003z9;
        this.LIZJ = c968310bCE;
        this.LIZLLL = list;
    }
}
