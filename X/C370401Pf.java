package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370401Pf {

    @SerializedName("left_gap")
    public final Integer LIZ;

    @SerializedName("bottom_gap")
    public final Integer LIZIZ;

    @SerializedName("width")
    public final Integer LIZJ;

    @SerializedName("height")
    public final Integer LIZLLL;

    @SerializedName("tempo_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370401Pf)) {
            return false;
        }
        C370401Pf c370401Pf = (C370401Pf) obj;
        return Intrinsics.areEqual(this.LIZ, c370401Pf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370401Pf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c370401Pf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c370401Pf.LIZLLL) && Intrinsics.areEqual(this.LJ, c370401Pf.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorCardConfig(leftGap=");
        sb.append(this.LIZ);
        sb.append(", bottomGap=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", height=");
        sb.append(this.LIZLLL);
        sb.append(", tempoUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C370401Pf() {
        this(0, 0, 0, 0, null);
    }

    public C370401Pf(Integer num, Integer num2, Integer num3, Integer num4, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = str;
    }
}
