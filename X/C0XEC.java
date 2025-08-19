package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XEC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XEC {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("dot_type")
    public final int LIZJ;

    @SerializedName("dot_detail")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XEC)) {
            return false;
        }
        C0XEC c0xec = (C0XEC) obj;
        return Intrinsics.areEqual(this.LIZ, c0xec.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xec.LIZIZ) && this.LIZJ == c0xec.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0xec.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssetTipInfo(id=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", dotType=");
        sb.append(this.LIZJ);
        sb.append(", dotContent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0XEC() {
        this("", "", 0, "");
    }

    public C0XEC(String str, String str2, int i, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
    }
}
