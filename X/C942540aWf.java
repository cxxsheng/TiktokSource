package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942540aWf {

    @SerializedName("expand_double_speed_area")
    public final boolean LIZ;

    @SerializedName("adjust_long_press_panel")
    public final boolean LIZIZ;

    @SerializedName("intercept_long_press_trigger")
    public final String LIZJ;

    @SerializedName("personal_share_icon_optimize")
    public final int LIZLLL;

    @SerializedName("disable_auto_play_guide")
    public final boolean LJ;

    @SerializedName("feed_share_landscape_long_press_show")
    public final boolean LJFF;

    @SerializedName("opt_show_long_press_method")
    public final int LJI;

    @SerializedName("opt_long_press_show_timeout_prompt")
    public final String LJII;

    @SerializedName("opt_more_icon_gone_flag")
    public final long LJIIIIZZ;

    @SerializedName("opt_bubble_dialog_anchor_location")
    public final boolean LJIIIZ;

    public final Object[] LJIIIIZZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII, Long.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C942540aWf) {
            return CheckNpe.checkEqual(((C942540aWf) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadLongPressSpeedConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final long LJII() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final int LJIIJ() {
        return this.LJI;
    }

    public C942540aWf() {
        this(false, false, "FeedStickerPresenter#handleLongPress", 0, false, false, 0, "当前场景不支持长按面板", -1L, true);
    }

    public C942540aWf(boolean z, boolean z2, String interceptLongPressTrigger, int i, boolean z3, boolean z4, int i2, String longPressShowTimeoutPrompt, long j, boolean z5) {
        Intrinsics.checkNotNullParameter(interceptLongPressTrigger, "interceptLongPressTrigger");
        Intrinsics.checkNotNullParameter(longPressShowTimeoutPrompt, "longPressShowTimeoutPrompt");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = interceptLongPressTrigger;
        this.LIZLLL = i;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = i2;
        this.LJII = longPressShowTimeoutPrompt;
        this.LJIIIIZZ = j;
        this.LJIIIZ = z5;
    }
}
