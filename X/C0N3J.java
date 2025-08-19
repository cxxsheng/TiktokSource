package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3J, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3J {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("color_dark")
    public final String LIZJ;

    @SerializedName("font_size")
    public final Float LIZLLL;

    @SerializedName("font_weight")
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0N3J)) {
            return false;
        }
        C0N3J c0n3j = (C0N3J) obj;
        return Intrinsics.areEqual(this.LIZ, c0n3j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0n3j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0n3j.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c0n3j.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c0n3j.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJ;
        return iHashCode4 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StdTextVO(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", colorDark=");
        sb.append(this.LIZJ);
        sb.append(", fontSize=");
        sb.append(this.LIZLLL);
        sb.append(", fontWeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0N3J() {
        this(null, null, null, null, null);
    }

    public C0N3J(String str, String str2, String str3, Float f, Float f2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = f;
        this.LJ = f2;
    }
}
