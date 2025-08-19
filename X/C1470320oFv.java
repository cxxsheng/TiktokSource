package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0oFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470320oFv {

    @SerializedName("component_init_opt")
    public final int LIZ;

    @SerializedName("card_anim_downgrade_android_low_device")
    public final float LIZIZ;

    @SerializedName("spread_flowers_anim_downgrade_android_low_device")
    public final float LIZJ;

    @SerializedName("small_card_anim_downgrade_android_low_device")
    public final float LIZLLL;

    @SerializedName("live_mini_app_preload_shelf_info")
    public final boolean LJ;

    @SerializedName("live_mini_app_inc_component_priority")
    public final boolean LJFF;

    @SerializedName("enable_toolbar_post_opt")
    public final int LJI;

    @SerializedName("enable_backend_post_opt")
    public final int LJII;

    @SerializedName("enable_preload_image")
    public final int LJIIIIZZ;

    @SerializedName("enable_new_small_card_url")
    public final int LJIIIZ;

    @SerializedName("enable_new_small_card_url_only_on_enter")
    public final boolean LJIIJ;

    @SerializedName("small_card_anim_timeout_duration")
    public final int LJIIJJI;

    @SerializedName("enable_preload_image_v2")
    public final int LJIIL;

    @SerializedName("enable_explain_card_decoupling_opt")
    public final boolean LJIILIIL;

    @SerializedName("enable_explain_card_anim_decoupling_opt")
    public final boolean LJIILJJIL;

    @SerializedName("enable_explain_card_remove_post_opt")
    public final boolean LJIILL;

    @SerializedName("enable_explain_card_layout_preload_opt")
    public final boolean LJIILLIIL;

    @SerializedName("enable_new_explain_card_anim")
    public final boolean LJIIZILJ;

    public final Object[] LJIILJJIL() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Boolean.valueOf(this.LJIILJJIL), Boolean.valueOf(this.LJIILL), Boolean.valueOf(this.LJIILLIIL), Boolean.valueOf(this.LJIIZILJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1470320oFv) {
            return CheckNpe.checkEqual(((C1470320oFv) obj).LJIILJJIL(), LJIILJJIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIILJJIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformMicroAppPerfConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIILJJIL());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJIILJJIL;
    }

    public final boolean LJ() {
        return this.LJIILIIL;
    }

    public final boolean LJFF() {
        return this.LJIILLIIL;
    }

    public final boolean LJI() {
        return this.LJIILL;
    }

    public final boolean LJII() {
        return this.LJIIZILJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJ;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJIIL;
    }

    public final int LJIIL() {
        return this.LJI;
    }

    public final boolean LJIILIIL() {
        return this.LJFF;
    }

    public final boolean LJIILL() {
        return this.LJ;
    }

    public final float LJIILLIIL() {
        return this.LIZLLL;
    }

    public final int LJIIZILJ() {
        return this.LJIIJJI;
    }

    public final float LJIJ() {
        return this.LIZJ;
    }

    public C1470320oFv() {
        this(0, 0.0f, 0.0f, 0.0f, false, false, 0, 0, 0, 0, false, 0, 0, false, false, false, false, false);
    }

    public C1470320oFv(int i, float f, float f2, float f3, boolean z, boolean z2, int i2, int i3, int i4, int i5, boolean z3, int i6, int i7, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = i5;
        this.LJIIJ = z3;
        this.LJIIJJI = i6;
        this.LJIIL = i7;
        this.LJIILIIL = z4;
        this.LJIILJJIL = z5;
        this.LJIILL = z6;
        this.LJIILLIIL = z7;
        this.LJIIZILJ = z8;
    }
}
