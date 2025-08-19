package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322240kP5 {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("day")
    public final C1322610kPg LIZIZ;

    @SerializedName("night")
    public final C1322610kPg LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1322240kP5)) {
            return false;
        }
        C1322240kP5 c1322240kP5 = (C1322240kP5) obj;
        return Intrinsics.areEqual(this.LIZ, c1322240kP5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1322240kP5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1322240kP5.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C1322610kPg c1322610kPg = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1322610kPg == null ? 0 : c1322610kPg.hashCode())) * 31;
        C1322610kPg c1322610kPg2 = this.LIZJ;
        return iHashCode2 + (c1322610kPg2 != null ? c1322610kPg2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfPopupStyleConfig(type=");
        sb.append(this.LIZ);
        sb.append(", dayHalfPopupStyle=");
        sb.append(this.LIZIZ);
        sb.append(", nightHalfPopupStyle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1322610kPg LIZ() {
        return this.LIZIZ;
    }

    public final C1322610kPg LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1322240kP5() {
        this(null, null, null);
    }

    public C1322240kP5(Integer num, C1322610kPg c1322610kPg, C1322610kPg c1322610kPg2) {
        this.LIZ = num;
        this.LIZIZ = c1322610kPg;
        this.LIZJ = c1322610kPg2;
    }
}
