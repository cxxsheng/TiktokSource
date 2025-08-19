package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ys2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878350ys2 {

    @SerializedName("height")
    public final String LIZ;

    @SerializedName("width")
    public final String LIZIZ;

    @SerializedName("margin_left")
    public final String LIZJ;

    @SerializedName("margin_right")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1878350ys2)) {
            return false;
        }
        C1878350ys2 c1878350ys2 = (C1878350ys2) obj;
        return Intrinsics.areEqual(this.LIZ, c1878350ys2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1878350ys2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1878350ys2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1878350ys2.LIZLLL);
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
        sb.append("IconInfo(height=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", marginLeft=");
        sb.append(this.LIZJ);
        sb.append(", marginRight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1878350ys2(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
