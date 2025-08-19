package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0E6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363290E6a implements C0E3X<C363290E6a> {

    @SerializedName("type")
    public final List<String> LIZ;

    @SerializedName("container_type")
    public final String LIZIZ;

    @SerializedName("container_name")
    public final String LIZJ;

    @SerializedName("url")
    public final String LIZLLL;

    @SerializedName("version")
    public final String LJ;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C363290E6a) {
            return CheckNpe.checkEqual(((C363290E6a) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Container:%s,%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<String> LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            return "Slice";
        }
        return str;
    }

    public C363290E6a() {
        this(null, null, null, null, null);
    }

    @Override // X.C0E3X
    public final Map<String, Object> LIZLLL() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("type", this.LIZ), TuplesKt.to("container_type", this.LIZIZ), TuplesKt.to("container_name", this.LIZJ), TuplesKt.to("url", this.LIZLLL), TuplesKt.to("version", this.LJ));
    }

    @Override // X.C0E3X
    public final C363290E6a LIZJ(int i) {
        return new C363290E6a(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public C363290E6a(List<String> list, String str, String str2, String str3, String str4) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
