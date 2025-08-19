package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882270YcY {

    @SerializedName("word_max_line")
    public final Integer LIZ;

    @SerializedName("title_add_icon")
    public final Boolean LIZIZ;

    @SerializedName("rs_words_max_num")
    public final Integer LIZJ;

    @SerializedName("enable_enlarge_padding")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C882270YcY)) {
            return false;
        }
        C882270YcY c882270YcY = (C882270YcY) obj;
        return Intrinsics.areEqual(this.LIZ, c882270YcY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c882270YcY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c882270YcY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c882270YcY.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleColumnRSOptConfig(wordMaxLine=");
        sb.append(this.LIZ);
        sb.append(", titleAddIcon=");
        sb.append(this.LIZIZ);
        sb.append(", rsWordsMaxNum=");
        sb.append(this.LIZJ);
        sb.append(", enlargePadding=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C882270YcY() {
        this(null, null, null, null);
    }

    public C882270YcY(Integer num, Boolean bool, Integer num2, Boolean bool2) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = num2;
        this.LIZLLL = bool2;
    }
}
