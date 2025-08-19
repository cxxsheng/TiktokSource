package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534710KrK {

    @SerializedName("country")
    public final String LIZ;

    @SerializedName("province")
    public final String LIZIZ;

    @SerializedName("city")
    public final String LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534710KrK)) {
            return false;
        }
        C534710KrK c534710KrK = (C534710KrK) obj;
        return Intrinsics.areEqual(this.LIZ, c534710KrK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534710KrK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534710KrK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c534710KrK.LIZLLL) && Intrinsics.areEqual(this.LJ, c534710KrK.LJ);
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
        sb.append("Location(country=");
        sb.append(this.LIZ);
        sb.append(", province=");
        sb.append(this.LIZIZ);
        sb.append(", city=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(", id=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C534710KrK() {
        this(null, null, null, null, null);
    }

    public C534710KrK(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
