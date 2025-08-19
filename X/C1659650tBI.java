package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CleanTiming;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.ShowTiming;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659650tBI {

    @SerializedName("alpha_anim_duration_ms")
    public final long LIZ;

    @SerializedName("alpha_dismiss_value")
    public final float LIZIZ;

    @SerializedName("alpha_num_opt_new")
    public final boolean LIZJ;

    @SerializedName("quickly_scroll_opt")
    public final boolean LIZLLL;

    @SerializedName("clean_timing")
    public final int LJ;

    @SerializedName("clean_include_not_inscreen_widget")
    public final boolean LJFF;

    @SerializedName("show_timing")
    public final int LJI;

    @SerializedName("idle_show_all_widget")
    public final boolean LJII;

    @SerializedName("force_exit_clean_mode")
    public final boolean LJIIIIZZ;

    @SerializedName("reset_clean_when_refresh")
    public final boolean LJIIIZ;

    @SerializedName("scroll_clean_mode")
    public final int LJIIJ;

    @SerializedName("draw_child_with_danmaku")
    public final boolean LJIIJJI;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1659650tBI) {
            return CheckNpe.checkEqual(((C1659650tBI) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedScrollWidgetConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJIIJJI;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final boolean LJIIIZ() {
        return this.LIZLLL;
    }

    public final boolean LJIIJ() {
        return this.LJIIIZ;
    }

    public final int LJIIJJI() {
        return this.LJIIJ;
    }

    public C1659650tBI(long j, float f, boolean z) {
        this(j, f, z, false, 0, false, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2) {
        this(j, f, z, z2, 0, false, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i) {
        this(j, f, z, z2, i, false, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3) {
        this(j, f, z, z2, i, z3, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3, int i2, boolean z4) {
        this(j, f, z, z2, i, z3, i2, z4, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5) {
        this(j, f, z, z2, i, z3, i2, z4, z5, false, 2, false);
    }

    public final CleanTiming LIZLLL() {
        C1659640tBH c1659640tBH = CleanTiming.Companion;
        int i = this.LJ;
        c1659640tBH.getClass();
        CleanTiming cleanTiming = CleanTiming.map$delegate.getValue().get(Integer.valueOf(i));
        if (cleanTiming == null) {
            return CleanTiming.DEFAULT_DO_NOTHING;
        }
        return cleanTiming;
    }

    public final ShowTiming LJIIL() {
        C1659660tBJ c1659660tBJ = ShowTiming.Companion;
        int i = this.LJI;
        c1659660tBJ.getClass();
        ShowTiming showTiming = ShowTiming.map$delegate.getValue().get(Integer.valueOf(i));
        if (showTiming == null) {
            return ShowTiming.DEFAULT_DO_NOTHING;
        }
        return showTiming;
    }

    public C1659650tBI() {
        this(500L, 0.3f, false, false, 0, false, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j) {
        this(j, 0.3f, false, false, 0, false, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f) {
        this(j, f, false, false, 0, false, 0, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3, int i2) {
        this(j, f, z, z2, i, z3, i2, false, false, false, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5, boolean z6) {
        this(j, f, z, z2, i, z3, i2, z4, z5, z6, 2, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5, boolean z6, int i3) {
        this(j, f, z, z2, i, z3, i2, z4, z5, z6, i3, false);
    }

    public C1659650tBI(long j, float f, boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5, boolean z6, int i3, boolean z7) {
        this.LIZ = j;
        this.LIZIZ = f;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
        this.LJFF = z3;
        this.LJI = i2;
        this.LJII = z4;
        this.LJIIIIZZ = z5;
        this.LJIIIZ = z6;
        this.LJIIJ = i3;
        this.LJIIJJI = z7;
    }
}
