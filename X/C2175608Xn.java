package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2175608Xn {

    @SerializedName("has_more")
    public final boolean LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("folded")
    public final boolean LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2175608Xn)) {
            return false;
        }
        C2175608Xn c2175608Xn = (C2175608Xn) obj;
        return this.LIZ == c2175608Xn.LIZ && Intrinsics.areEqual(this.LIZIZ, c2175608Xn.LIZIZ) && this.LIZJ == c2175608Xn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2175608Xn.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcRateFoldedLoadMoreData(hasMore=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", folded=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C2175608Xn() {
        this(false, null, false, null);
    }

    public C2175608Xn(boolean z, String str, boolean z2, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = str2;
    }
}
