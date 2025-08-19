package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Krc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534890Krc {

    @SerializedName("AdminArea")
    public final String LIZ;

    @SerializedName("Locality")
    public final String LIZIZ;

    @SerializedName("SubLocality")
    public final String LIZJ;

    @SerializedName("Name")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534890Krc)) {
            return false;
        }
        C534890Krc c534890Krc = (C534890Krc) obj;
        return Intrinsics.areEqual(this.LIZ, c534890Krc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534890Krc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534890Krc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c534890Krc.LIZLLL);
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
        sb.append("Place(adminArea=");
        sb.append(this.LIZ);
        sb.append(", locality=");
        sb.append(this.LIZIZ);
        sb.append(", subLocality=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C534890Krc() {
        this(null, null, null, null);
    }

    public C534890Krc(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
