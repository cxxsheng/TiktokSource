package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ys3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878360ys3 {

    @SerializedName("height")
    public final Integer LIZ;

    @SerializedName("width")
    public final Integer LIZIZ;

    @SerializedName("margin_left")
    public final Integer LIZJ;

    @SerializedName("margin_right")
    public final Integer LIZLLL;

    @SerializedName("image_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1878360ys3)) {
            return false;
        }
        C1878360ys3 c1878360ys3 = (C1878360ys3) obj;
        return Intrinsics.areEqual(this.LIZ, c1878360ys3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1878360ys3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1878360ys3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1878360ys3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1878360ys3.LJ);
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
        sb.append("SuffixImage(height=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", marginLeft=");
        sb.append(this.LIZJ);
        sb.append(", marginRight=");
        sb.append(this.LIZLLL);
        sb.append(", imageUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public C1878360ys3(Integer num, Integer num2, Integer num3, Integer num4, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = str;
    }
}
