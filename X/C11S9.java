package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11S9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11S9 {

    @SerializedName("download_pause_abtest")
    public final int LIZ;

    @SerializedName("download_pause_game_detail_abtest")
    public final int LIZIZ;

    @SerializedName("download_pause_introduce_card_abtest")
    public final int LIZJ;

    @SerializedName("dialog_switch")
    public final boolean LIZLLL;

    @SerializedName("strong_tips_speed")
    public final float LJ;

    @SerializedName("strong_tips_time")
    public final long LJFF;

    @SerializedName("debug_pause_dialog_no_limit")
    public final boolean LJI;

    @SerializedName("after_click_check_pause_delay_time")
    public final long LJII;

    @SerializedName("get_pause_text_by_pkg_size")
    public final boolean LJIIIIZZ;

    @SerializedName("last_click_interval_time")
    public final long LJIIIZ;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Long.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Long.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11S9) {
            return CheckNpe.checkEqual(((C11S9) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadPauseConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final long LIZ() {
        return this.LJII;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJIIIZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final float LJII() {
        return this.LJ;
    }

    public final long LJIIIIZZ() {
        return this.LJFF;
    }

    public C11S9() {
        this(0, 0, 0, true, 8.5f, ImSdkSlowDbOpCostLimitSettings.DEFAULT, false, 500L, false, 1500L);
    }

    public C11S9(int i, int i2, int i3, boolean z, float f, long j, boolean z2, long j2, boolean z3, long j3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = j;
        this.LJI = z2;
        this.LJII = j2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = j3;
    }
}
