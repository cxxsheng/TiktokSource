package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665810tLE {

    @SerializedName("max_width")
    public Integer LIZ;

    @SerializedName("max_height")
    public Integer LIZIZ;

    @SerializedName("min_width")
    public Integer LIZJ;

    @SerializedName("min_height")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1665810tLE)) {
            return false;
        }
        C1665810tLE c1665810tLE = (C1665810tLE) obj;
        return Intrinsics.areEqual(this.LIZ, c1665810tLE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1665810tLE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1665810tLE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1665810tLE.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlidesDetailPhotoAspectRatio(maxWidth=");
        sb.append(this.LIZ);
        sb.append(", maxHeight=");
        sb.append(this.LIZIZ);
        sb.append(", minWidth=");
        sb.append(this.LIZJ);
        sb.append(", minHeight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C1665810tLE() {
        this(3, 4, 16, 9);
    }

    public C1665810tLE(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
