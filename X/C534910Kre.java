package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534910Kre {

    @SerializedName("admin_area")
    public final String LIZ;

    @SerializedName("locality")
    public final String LIZIZ;

    @SerializedName("sub_locality")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534910Kre)) {
            return false;
        }
        C534910Kre c534910Kre = (C534910Kre) obj;
        return Intrinsics.areEqual(this.LIZ, c534910Kre.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534910Kre.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534910Kre.LIZJ);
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
        sb.append("Place(adminArea=");
        sb.append(this.LIZ);
        sb.append(", locality=");
        sb.append(this.LIZIZ);
        sb.append(", subLocality=");
        sb.append(this.LIZJ);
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
        return this.LIZJ;
    }

    public C534910Kre() {
        this(null, null, null);
    }

    public C534910Kre(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
