package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Krb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534880Krb {

    @SerializedName("Country")
    public final C534900Krd LIZ;

    @SerializedName("Subdivisions")
    public final List<C534900Krd> LIZIZ;

    @SerializedName("City")
    public final C534900Krd LIZJ;

    @SerializedName("District")
    public final C534900Krd LIZLLL;

    @SerializedName("Place")
    public final C534890Krc LJ;

    @SerializedName("Town")
    public final C534900Krd LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534880Krb)) {
            return false;
        }
        C534880Krb c534880Krb = (C534880Krb) obj;
        return Intrinsics.areEqual(this.LIZ, c534880Krb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534880Krb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534880Krb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c534880Krb.LIZLLL) && Intrinsics.areEqual(this.LJ, c534880Krb.LJ) && Intrinsics.areEqual(this.LJFF, c534880Krb.LJFF);
    }

    public final int hashCode() {
        C534900Krd c534900Krd = this.LIZ;
        int iHashCode = (c534900Krd == null ? 0 : c534900Krd.hashCode()) * 31;
        List<C534900Krd> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C534900Krd c534900Krd2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c534900Krd2 == null ? 0 : c534900Krd2.hashCode())) * 31;
        C534900Krd c534900Krd3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c534900Krd3 == null ? 0 : c534900Krd3.hashCode())) * 31;
        C534890Krc c534890Krc = this.LJ;
        int iHashCode5 = (iHashCode4 + (c534890Krc == null ? 0 : c534890Krc.hashCode())) * 31;
        C534900Krd c534900Krd4 = this.LJFF;
        return iHashCode5 + (c534900Krd4 != null ? c534900Krd4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Location(country=");
        sb.append(this.LIZ);
        sb.append(", subdivisions=");
        sb.append(this.LIZIZ);
        sb.append(", city=");
        sb.append(this.LIZJ);
        sb.append(", district=");
        sb.append(this.LIZLLL);
        sb.append(", place=");
        sb.append(this.LJ);
        sb.append(", town=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C534900Krd LIZ() {
        return this.LIZJ;
    }

    public final C534900Krd LIZIZ() {
        return this.LIZ;
    }

    public final C534900Krd LIZJ() {
        return this.LIZLLL;
    }

    public final C534890Krc LIZLLL() {
        return this.LJ;
    }

    public final List<C534900Krd> LJ() {
        return this.LIZIZ;
    }

    public C534880Krb() {
        this(null, null, null, null, null, null);
    }

    public C534880Krb(C534900Krd c534900Krd, List<C534900Krd> list, C534900Krd c534900Krd2, C534900Krd c534900Krd3, C534890Krc c534890Krc, C534900Krd c534900Krd4) {
        this.LIZ = c534900Krd;
        this.LIZIZ = list;
        this.LIZJ = c534900Krd2;
        this.LIZLLL = c534900Krd3;
        this.LJ = c534890Krc;
        this.LJFF = c534900Krd4;
    }
}
