package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700890RUm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("composer_new_source")
    public final boolean LIZIZ;

    @SerializedName("preload_all")
    public final boolean LIZJ;

    @SerializedName("migration_data")
    public final boolean LIZLLL;

    @SerializedName("remove_when_zero")
    public final boolean LJ;

    @SerializedName("gender_recognition_optimization")
    public final boolean LJFF;

    @SerializedName("male_beauty_auto_off_once")
    public final boolean LJI;

    @SerializedName("beauty_toolbar_switch")
    public final boolean LJII;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C700890RUm) {
            return CheckNpe.checkEqual(((C700890RUm) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordCKBeautyConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LIZJ;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public C700890RUm() {
        this(false, false, true, false, true, true, false, false);
    }

    public C700890RUm(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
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
