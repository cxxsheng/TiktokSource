package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867960ybH {

    @SerializedName("ASCIName")
    public final String LIZ;

    @SerializedName("GeoNameID")
    public final int LIZIZ;

    @SerializedName("LocalID")
    public final String LIZJ;

    @SerializedName("Name")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1867960ybH)) {
            return false;
        }
        C1867960ybH c1867960ybH = (C1867960ybH) obj;
        return Intrinsics.areEqual(this.LIZ, c1867960ybH.LIZ) && this.LIZIZ == c1867960ybH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1867960ybH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1867960ybH.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CityEntity(ASCIName=");
        sb.append((Object) this.LIZ);
        sb.append(", GeoNameID=");
        sb.append(this.LIZIZ);
        sb.append(", LocalID=");
        sb.append((Object) this.LIZJ);
        sb.append(", Name=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1867960ybH(String str, int i, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
