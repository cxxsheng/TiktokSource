package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338980DAn {

    @SerializedName("text_color")
    public String LIZ;

    @SerializedName("text_background_color")
    public String LIZIZ;

    @SerializedName("text_border_color")
    public String LIZJ;

    @SerializedName("weight")
    public Integer LIZLLL;

    @SerializedName("text_size")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C338980DAn)) {
            return false;
        }
        C338980DAn c338980DAn = (C338980DAn) obj;
        return Intrinsics.areEqual(this.LIZ, c338980DAn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c338980DAn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c338980DAn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c338980DAn.LIZLLL) && Intrinsics.areEqual(this.LJ, c338980DAn.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIConfig(textColor=");
        sb.append(this.LIZ);
        sb.append(", textBackgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(", textBorderColor=");
        sb.append(this.LIZJ);
        sb.append(", weight=");
        sb.append(this.LIZLLL);
        sb.append(", textSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public C338980DAn() {
        this(null, null, null, null, null);
    }

    public C338980DAn(String str, String str2, String str3, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
