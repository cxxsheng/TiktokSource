package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X6E, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X6E {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("id")
    public String LIZIZ;

    @SerializedName("dark_icon_url")
    public String LIZJ;

    @SerializedName("light_icon_url")
    public String LIZLLL;

    @SerializedName("has_choose")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X6E)) {
            return false;
        }
        C0X6E c0x6e = (C0X6E) obj;
        return Intrinsics.areEqual(this.LIZ, c0x6e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x6e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0x6e.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0x6e.LIZLLL) && Intrinsics.areEqual(this.LJ, c0x6e.LJ);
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
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestLabelData(name=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", darkIconUrl=");
        sb.append(this.LIZJ);
        sb.append(", lightIconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", hasChoose=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0X6E() {
        this(null, null, null, null, Boolean.FALSE);
    }

    public C0X6E(String str, String str2, String str3, String str4, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = bool;
    }
}
