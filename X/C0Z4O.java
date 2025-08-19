package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4O, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4O {

    @SerializedName("font_color")
    public final String LIZ;

    @SerializedName("selected_font_color")
    public final String LIZIZ;

    @SerializedName("background_color")
    public final String LIZJ;

    @SerializedName("color")
    public final String LIZLLL;

    @SerializedName("selected_color")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z4O)) {
            return false;
        }
        C0Z4O c0z4o = (C0Z4O) obj;
        return Intrinsics.areEqual(this.LIZ, c0z4o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z4o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0z4o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0z4o.LIZLLL) && Intrinsics.areEqual(this.LJ, c0z4o.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussColorConfig(fontColor=");
        sb.append(this.LIZ);
        sb.append(", selectedFontColor=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZJ);
        sb.append(", color=");
        sb.append(this.LIZLLL);
        sb.append(", selectedColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C0Z4O() {
        this(null, null, null, null, null);
    }

    public C0Z4O(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
