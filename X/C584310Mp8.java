package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584310Mp8 {

    @SerializedName("homepage_count")
    public final Integer LIZ;

    @SerializedName("homepage_preload")
    public final Integer LIZIZ;

    @SerializedName("feed_count")
    public final Integer LIZJ;

    @SerializedName("feed_preload")
    public final Integer LIZLLL;

    @SerializedName("allow_auto_load_from_new_data")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584310Mp8)) {
            return false;
        }
        C584310Mp8 c584310Mp8 = (C584310Mp8) obj;
        return Intrinsics.areEqual(this.LIZ, c584310Mp8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584310Mp8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584310Mp8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c584310Mp8.LIZLLL) && Intrinsics.areEqual(this.LJ, c584310Mp8.LJ);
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
        Integer num5 = this.LJ;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCountAndPreloadCount(homepageCount=");
        sb.append(this.LIZ);
        sb.append(", homepagePreload=");
        sb.append(this.LIZIZ);
        sb.append(", feedCount=");
        sb.append(this.LIZJ);
        sb.append(", feedPreload=");
        sb.append(this.LIZLLL);
        sb.append(", allowAutoLoadCount=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C584310Mp8() {
        this(null, null, null, null, null);
    }

    public C584310Mp8(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
