package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125840fIJ {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("font_name")
    public final String LIZIZ;

    @SerializedName("text_color")
    public final String LIZJ;

    @SerializedName("text_size")
    public final int LIZLLL;

    @SerializedName("has_arrow")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125840fIJ)) {
            return false;
        }
        C1125840fIJ c1125840fIJ = (C1125840fIJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1125840fIJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1125840fIJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125840fIJ.LIZJ) && this.LIZLLL == c1125840fIJ.LIZLLL && this.LJ == c1125840fIJ.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskBubbleText(text=");
        sb.append(this.LIZ);
        sb.append(", fontName=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", textSize=");
        sb.append(this.LIZLLL);
        sb.append(", hasArrow=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C1125840fIJ() {
        this(null, null, null, 0, false);
    }

    public C1125840fIJ(String str, String str2, String str3, int i, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = z;
    }
}
