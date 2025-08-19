package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975640bO3 {

    @SerializedName("enable_refresh_refactor")
    public final boolean LIZ;

    @SerializedName("enable_prefetch_on_click")
    public final boolean LIZIZ;

    @SerializedName("enable_prefetch_on_scroll")
    public final boolean LIZJ;

    @SerializedName("enable_prefetch_on_undertake")
    public final boolean LIZLLL;

    @SerializedName("enable_cache_landing_tab")
    public final boolean LJ;

    @SerializedName("prefetch_on_activity_create")
    public final boolean LJFF;

    @SerializedName("enable_refresh_check")
    public final boolean LJI;

    @SerializedName("enable_preload_nita")
    public final boolean LJII;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C975640bO3) {
            return CheckNpe.checkEqual(((C975640bO3) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GrouponRefreshRefactorExp$RefreshRefactorConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C975640bO3() {
        this(false, false, false, false, false, false, false, false);
    }

    public C975640bO3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
    }
}
