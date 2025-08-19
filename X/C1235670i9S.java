package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0i9S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235670i9S {

    @SerializedName("enable_route_safety")
    public final boolean LIZ;

    @SerializedName("enable_web_route_safety")
    public final boolean LIZIZ;

    @SerializedName("enable_web_route_seclink")
    public final boolean LIZJ;

    @SerializedName("router_sample")
    public final C1235510i9C LIZLLL;

    @SerializedName("exported_compose")
    public final C1235690i9U LJ;

    @SerializedName("report_filter")
    public C1235880i9n LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235670i9S) {
            return CheckNpe.checkEqual(((C1235670i9S) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrafficRouteConfig:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final C1235690i9U LIZ() {
        return this.LJ;
    }

    public final C1235880i9n LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final C1235510i9C LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public C1235670i9S() {
        this(false, false, false, new C1235510i9C(10000, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 10, false), new C1235690i9U(false, new C1235880i9n(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none"))), new C1235880i9n(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")));
    }

    public final void LJII(C1235880i9n c1235880i9n) {
        this.LJFF = c1235880i9n;
    }

    public C1235670i9S(boolean z, boolean z2, boolean z3, C1235510i9C c1235510i9C, C1235690i9U c1235690i9U, C1235880i9n c1235880i9n) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = c1235510i9C;
        this.LJ = c1235690i9U;
        this.LJFF = c1235880i9n;
    }
}
