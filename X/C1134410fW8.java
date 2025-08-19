package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134410fW8 {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("text_color")
    public String LIZIZ;

    @SerializedName("need_bold")
    public boolean LIZJ;

    @SerializedName("font_name")
    public String LIZLLL;

    @SerializedName("text_size")
    public float LJ;

    @SerializedName("text_type")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134410fW8)) {
            return false;
        }
        C1134410fW8 c1134410fW8 = (C1134410fW8) obj;
        return Intrinsics.areEqual(this.LIZ, c1134410fW8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1134410fW8.LIZIZ) && this.LIZJ == c1134410fW8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1134410fW8.LIZLLL) && Float.compare(this.LJ, c1134410fW8.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c1134410fW8.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LJ;
    }

    public C1134410fW8() {
        this(null, null, false, null, 0.0f, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextAttr(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", needBold=");
        sb.append(this.LIZJ);
        sb.append(", fontName=");
        sb.append(this.LIZLLL);
        sb.append(", textSize=");
        sb.append(this.LJ);
        sb.append(", textType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1134410fW8(String str, String str2, boolean z, String str3, float f, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = f;
        this.LJFF = str4;
    }
}
