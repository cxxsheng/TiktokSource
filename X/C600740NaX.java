package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600740NaX {

    @SerializedName("text_color")
    public final String LIZ;

    @SerializedName("frame_color")
    public final String LIZIZ;

    @SerializedName("bg_color")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C600740NaX)) {
            return false;
        }
        C600740NaX c600740NaX = (C600740NaX) obj;
        return Intrinsics.areEqual(this.LIZ, c600740NaX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c600740NaX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c600740NaX.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopSellingPointStyle(textColor=");
        sb.append(this.LIZ);
        sb.append(", frameColor=");
        sb.append(this.LIZIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C600740NaX() {
        this(null, null, null);
    }

    public C600740NaX(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
