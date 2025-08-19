package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.091h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23466091h {

    @SerializedName("delay_time")
    public final Long LIZ;

    @SerializedName("performance_get")
    public final String LIZIZ;

    @SerializedName("performance_post")
    public final String LIZJ;

    @SerializedName("get_size")
    public final Integer LIZLLL;

    @SerializedName("post_size")
    public final Integer LJ;

    @SerializedName("key_size")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23466091h)) {
            return false;
        }
        C23466091h c23466091h = (C23466091h) obj;
        return Intrinsics.areEqual(this.LIZ, c23466091h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c23466091h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c23466091h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c23466091h.LIZLLL) && Intrinsics.areEqual(this.LJ, c23466091h.LJ) && Intrinsics.areEqual(this.LJFF, c23466091h.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(delayTime=");
        sb.append(this.LIZ);
        sb.append(", performanceGet=");
        sb.append(this.LIZIZ);
        sb.append(", performancePost=");
        sb.append(this.LIZJ);
        sb.append(", getSize=");
        sb.append(this.LIZLLL);
        sb.append(", postSize=");
        sb.append(this.LJ);
        sb.append(", keySize=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public C23466091h() {
        this(null, null, null, null, null, null);
    }

    public C23466091h(Long l, String str, String str2, Integer num, Integer num2, Integer num3) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
    }
}
