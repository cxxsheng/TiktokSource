package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0i8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235350i8w {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sample")
    public final C02DU LIZIZ;

    @SerializedName("cache_option")
    public final C776550URm LIZJ;

    @SerializedName("upload_option")
    public final C959760ayR LIZLLL;

    @SerializedName("avoid_labels")
    public final List<String> LJ;

    @SerializedName("interest_event")
    public final Map<String, List<String>> LJFF;

    @SerializedName("perf_sample")
    public final C1235190i8g LJI;

    @SerializedName("sfw_upload_sample")
    public final Map<String, List<AnonymousClass0260>> LJII;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235350i8w) {
            return CheckNpe.checkEqual(((C1235350i8w) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final C776550URm LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZLLL() {
        return this.LJFF;
    }

    public final C1235190i8g LJFF() {
        return this.LJI;
    }

    public final C959760ayR LJI() {
        return this.LIZLLL;
    }

    public final Map<String, List<AnonymousClass0260>> LJII() {
        return this.LJII;
    }

    public C1235350i8w() {
        this(false, new C02DU(10000000, 10000), new C776550URm(20, 60000L), new C959760ayR(50), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), new C1235190i8g(0, 0, 0, 0), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1235350i8w(boolean z, C02DU c02du, C776550URm c776550URm, C959760ayR c959760ayR, List<String> list, Map<String, ? extends List<String>> map, C1235190i8g c1235190i8g, Map<String, ? extends List<AnonymousClass0260>> map2) {
        this.LIZ = z;
        this.LIZIZ = c02du;
        this.LIZJ = c776550URm;
        this.LIZLLL = c959760ayR;
        this.LJ = list;
        this.LJFF = map;
        this.LJI = c1235190i8g;
        this.LJII = map2;
    }
}
