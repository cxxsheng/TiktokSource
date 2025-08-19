package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747570vT6 {

    @SerializedName("im_pre_request_achievement_config_single")
    public final boolean LIZ;

    @SerializedName("im_pre_request_invite_config_single")
    public final boolean LIZIZ;

    @SerializedName("im_preload_gecko_achievement_single")
    public final boolean LIZJ;

    @SerializedName("im_preload_resource_single")
    public final boolean LIZLLL;

    @SerializedName("im_pre_request_achievement_config_group")
    public final boolean LJ;

    @SerializedName("im_preload_gecko_group")
    public final boolean LJFF;

    @SerializedName("im_preload_resource_group")
    public final boolean LJI;

    @SerializedName("im_preload_gecko_pet_elf_anmiation_single")
    public final boolean LJII;

    @SerializedName("im_preload_gecko_pet_elf_anmiation_group")
    public final boolean LJIIIIZZ;

    @SerializedName("im_preload_resource_main_template")
    public final boolean LJIIIZ;

    public final Object[] LJIIIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1747570vT6) {
            return CheckNpe.checkEqual(((C1747570vT6) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMPetElfPageCollectionData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LJI;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C1747570vT6() {
        this(true, true, true, true, true, true, true, true, true, true);
    }

    public C1747570vT6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
    }
}
