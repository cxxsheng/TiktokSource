package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317650kHg {

    @SerializedName("cold_boot_user_force")
    public final int LIZ;

    @SerializedName("cold_boot_system_force")
    public final int LIZIZ;

    @SerializedName("cold_boot_user_normal")
    public final int LIZJ;

    @SerializedName("cold_boot_system_normal")
    public final int LIZLLL;

    @SerializedName("cold_boot_on_time_video")
    public final int LJ;

    @SerializedName("hot_boot_user_force")
    public final int LJFF;

    @SerializedName("hot_boot_system_force")
    public final int LJI;

    @SerializedName("hot_boot_user_normal")
    public final int LJII;

    @SerializedName("hot_boot_system_normal")
    public final int LJIIIIZZ;

    @SerializedName("hot_boot_on_time_video")
    public final int LJIIIZ;

    @SerializedName("user_force_interval")
    public final int LJIIJ;

    @SerializedName("non_user_force_interval")
    public final int LJIIJJI;

    public final Object[] LJIIJJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1317650kHg) {
            return CheckNpe.checkEqual(((C1317650kHg) obj).LJIIJJI(), LJIIJJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AntiAddictionAvoidThreshold:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJJI());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJII;
    }

    public final int LJIIJ() {
        return this.LJIIJJI;
    }

    public final int LJIIL() {
        return this.LJIIJ;
    }

    public C1317650kHg() {
        this(2, 20, 2, 20, 15, 1, 5, 1, 5, 5, 2, 20);
    }

    public C1317650kHg(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
        this.LJIIIZ = i10;
        this.LJIIJ = i11;
        this.LJIIJJI = i12;
    }
}
