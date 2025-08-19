package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19247810Bt {

    @SerializedName("top_left_label")
    public final C19247710Bs LIZ;

    @SerializedName("top_right_label")
    public final C19247710Bs LIZIZ;

    @SerializedName("bottom_left_label")
    public final C19247710Bs LIZJ;

    @SerializedName("bottom_right_label")
    public final C19247710Bs LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19247810Bt)) {
            return false;
        }
        C19247810Bt c19247810Bt = (C19247810Bt) obj;
        return Intrinsics.areEqual(this.LIZ, c19247810Bt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19247810Bt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19247810Bt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19247810Bt.LIZLLL);
    }

    public final int hashCode() {
        C19247710Bs c19247710Bs = this.LIZ;
        int iHashCode = (c19247710Bs == null ? 0 : c19247710Bs.hashCode()) * 31;
        C19247710Bs c19247710Bs2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19247710Bs2 == null ? 0 : c19247710Bs2.hashCode())) * 31;
        C19247710Bs c19247710Bs3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19247710Bs3 == null ? 0 : c19247710Bs3.hashCode())) * 31;
        C19247710Bs c19247710Bs4 = this.LIZLLL;
        return iHashCode3 + (c19247710Bs4 != null ? c19247710Bs4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverLabelInfo(topLeftLabel=");
        sb.append(this.LIZ);
        sb.append(", topRightLabel=");
        sb.append(this.LIZIZ);
        sb.append(", bottomLeftLabel=");
        sb.append(this.LIZJ);
        sb.append(", bottomRightLabel=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19247710Bs LIZ() {
        return this.LIZLLL;
    }

    public final C19247710Bs LIZIZ() {
        return this.LIZ;
    }

    public final C19247710Bs LIZJ() {
        return this.LIZIZ;
    }

    public C19247810Bt() {
        this(null, null, null, null);
    }

    public C19247810Bt(C19247710Bs c19247710Bs, C19247710Bs c19247710Bs2, C19247710Bs c19247710Bs3, C19247710Bs c19247710Bs4) {
        this.LIZ = c19247710Bs;
        this.LIZIZ = c19247710Bs2;
        this.LIZJ = c19247710Bs3;
        this.LIZLLL = c19247710Bs4;
    }
}
