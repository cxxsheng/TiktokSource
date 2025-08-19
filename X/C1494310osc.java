package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0osc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1494310osc {

    @SerializedName("enable_code_cache_when_page_created")
    public final boolean LIZ;

    @SerializedName("always_try_when_enter_page")
    public final boolean LIZIZ;

    @SerializedName("enable_fetch_from_cloud")
    public final boolean LIZJ;

    @SerializedName("enable_poi_pre_code_cache_for_goodsdetail")
    public final boolean LIZLLL;

    @SerializedName("enable_goodsdetail_code_cache_when_page_created")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1494310osc) {
            return CheckNpe.checkEqual(((C1494310osc) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LifeLynxOptConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public C1494310osc() {
        this(false, false, false, false, false);
    }

    public C1494310osc(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
