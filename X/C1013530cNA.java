package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013530cNA {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("width")
    public int LIZIZ;

    @SerializedName("height")
    public int LIZJ;

    @SerializedName("left")
    public int LIZLLL;

    @SerializedName("top")
    public int LJ;

    @SerializedName("right")
    public int LJFF;

    @SerializedName("bottom")
    public int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013530cNA)) {
            return false;
        }
        C1013530cNA c1013530cNA = (C1013530cNA) obj;
        return Intrinsics.areEqual(this.LIZ, c1013530cNA.LIZ) && this.LIZIZ == c1013530cNA.LIZIZ && this.LIZJ == c1013530cNA.LIZJ && this.LIZLLL == c1013530cNA.LIZLLL && this.LJ == c1013530cNA.LJ && this.LJFF == c1013530cNA.LJFF && this.LJI == c1013530cNA.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiViewRect(id=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", left=");
        sb.append(this.LIZLLL);
        sb.append(", top=");
        sb.append(this.LJ);
        sb.append(", right=");
        sb.append(this.LJFF);
        sb.append(", bottom=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1013530cNA() {
        this("", 0, 0, 0, 0, 0, 0);
    }

    public C1013530cNA(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
    }
}
