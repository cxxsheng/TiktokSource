package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113050exg {

    @SerializedName("card")
    public final C1113160exr LIZ;

    @SerializedName("icon")
    public final C1113060exh LIZIZ;

    @SerializedName("type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113050exg)) {
            return false;
        }
        C1113050exg c1113050exg = (C1113050exg) obj;
        return Intrinsics.areEqual(this.LIZ, c1113050exg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113050exg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113050exg.LIZJ);
    }

    public final int hashCode() {
        C1113160exr c1113160exr = this.LIZ;
        int iHashCode = (c1113160exr == null ? 0 : c1113160exr.hashCode()) * 31;
        C1113060exh c1113060exh = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1113060exh == null ? 0 : c1113060exh.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Slot(card=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1113160exr LIZ() {
        return this.LIZ;
    }

    public final C1113060exh LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C1113050exg() {
        this(null, null, null);
    }

    public C1113050exg(C1113160exr c1113160exr, C1113060exh c1113060exh, Integer num) {
        this.LIZ = c1113160exr;
        this.LIZIZ = c1113060exh;
        this.LIZJ = num;
    }
}
