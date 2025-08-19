package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0thN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679540thN {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("phone_auto_record")
    public int LIZIZ;

    @SerializedName("phone_auto_record_to_pc")
    public int LIZJ;

    @SerializedName("pad_auto_record_to_pc")
    public int LIZLLL;

    @SerializedName("phone_play_auto")
    public int LJ;

    @SerializedName("pad_auto_record")
    public int LJFF;

    @SerializedName("pad_play_auto")
    public int LJI;

    @SerializedName("phone_manual")
    public int LJII;

    @SerializedName("pad_manual")
    public int LJIIIIZZ;

    @SerializedName("phone_manual_to_pc")
    public int LJIIIZ;

    @SerializedName("pad_manual_to_pc")
    public int LJIIJ;

    @SerializedName("notice_type")
    public int LJIIJJI;

    @SerializedName("notice_duration")
    public long LJIIL;

    @SerializedName("max_deny_time")
    public int LJIILIIL;

    @SerializedName("strike_time_start")
    public int LJIILJJIL;

    @SerializedName("strike_time_end")
    public int LJIILL;

    @SerializedName("video_play_second")
    public int LJIILLIIL;

    @SerializedName("video_left_second")
    public int LJIIZILJ;

    @SerializedName("exempt_passive_notice")
    public int LJIJ;

    @SerializedName("debug_toast")
    public int LJIJI;

    @SerializedName("local_test_toast")
    public int LJIJJ;

    @SerializedName("launch_check_timer")
    public int LJIJJLI;

    @SerializedName("warn_start_query")
    public int LJIL;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Integer.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL), Integer.valueOf(this.LJIIZILJ), Integer.valueOf(this.LJIJ), Integer.valueOf(this.LJIJI), Integer.valueOf(this.LJIJJ), Integer.valueOf(this.LJIJJLI), Integer.valueOf(this.LJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1679540thN) {
            return CheckNpe.checkEqual(((C1679540thN) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiDeviceResumeExperiment$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJIJI;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJIJ;
    }

    public final int LIZLLL() {
        return this.LJIJJ;
    }

    public final int LJ() {
        return this.LJIJJLI;
    }

    public final long LJFF() {
        return this.LJIIL;
    }

    public final int LJI() {
        return this.LJIIJJI;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJIIJ;
    }

    public final int LJIIL() {
        return this.LJI;
    }

    public final int LJIILIIL() {
        return this.LIZIZ;
    }

    public final int LJIILJJIL() {
        return this.LIZJ;
    }

    public final int LJIILL() {
        return this.LJII;
    }

    public final int LJIILLIIL() {
        return this.LJIIIZ;
    }

    public final int LJIIZILJ() {
        return this.LJ;
    }

    public final int LJIJ() {
        return this.LJIILL;
    }

    public final int LJIJI() {
        return this.LJIILJJIL;
    }

    public final int LJIJJ() {
        return this.LJIILLIIL;
    }

    public final int LJIJJLI() {
        return this.LJIIZILJ;
    }

    public final int LJIL() {
        return this.LJIL;
    }

    public C1679540thN() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5000L, 5, 11, 17, 3, 30, 0, 0, 1, 8, 1);
    }

    public C1679540thN(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, long j, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22) {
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
        this.LJIIL = j;
        this.LJIILIIL = i13;
        this.LJIILJJIL = i14;
        this.LJIILL = i15;
        this.LJIILLIIL = i16;
        this.LJIIZILJ = i17;
        this.LJIJ = i18;
        this.LJIJI = i19;
        this.LJIJJ = i20;
        this.LJIJJLI = i21;
        this.LJIL = i22;
    }
}
