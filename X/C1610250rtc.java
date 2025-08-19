package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0rtc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610250rtc {

    @SerializedName("tap_anim_interval")
    public final long LIZ;

    @SerializedName("cancel_digg_count_anim")
    public final boolean LIZIZ;

    @SerializedName("disable_vibration_effect")
    public final boolean LIZJ;

    @SerializedName("disable_icon_scale")
    public final boolean LIZLLL;

    @SerializedName("disable_icon_rotate")
    public final boolean LJ;

    @SerializedName("disable_icon_alpha")
    public final boolean LJFF;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public C1610250rtc() {
        this(0L, false, false, false, false, false);
    }

    public C1610250rtc(long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
    }
}
