package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600100NYv {

    @SerializedName("border_color")
    public final String LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    @SerializedName("collapse_text_color")
    public final String LIZJ;

    @SerializedName("btn_bg_color")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C600100NYv)) {
            return false;
        }
        C600100NYv c600100NYv = (C600100NYv) obj;
        return Intrinsics.areEqual(this.LIZ, c600100NYv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c600100NYv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c600100NYv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c600100NYv.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBarConfig(strokeColor=");
        sb.append(this.LIZ);
        sb.append(", searchTextColor=");
        sb.append(this.LIZIZ);
        sb.append(", searchTextColorCollapse=");
        sb.append(this.LIZJ);
        sb.append(", searchBtnBgColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C600100NYv() {
        this(null, null, null, null);
    }

    public C600100NYv(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
