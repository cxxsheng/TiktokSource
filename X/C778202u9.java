package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;

@Deprecated(message = "不建议继续复用此配置")
/* renamed from: X.02u9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C778202u9 {

    @SerializedName("fix_player_callback_messy_order")
    public final boolean LIZ;

    @SerializedName("can_goto_landscape_page")
    public final boolean LIZIZ;

    @SerializedName("resume_prepare_video_net_change")
    public final boolean LIZJ;

    @SerializedName("spy_event_bus_subscriber_invoke_exception")
    public final boolean LIZLLL;

    @SerializedName("spy_recommend_feed_response_aid_is_null")
    public final boolean LJ;

    @SerializedName("intro_info_log_type")
    public final int LJFF;

    @SerializedName("video_switch_notification_show_time")
    public final long LJI;

    @SerializedName("video_quality_switch_show")
    public final boolean LJII;

    @SerializedName("ad_video_seekbar_can_drag")
    public final boolean LJIIIIZZ;

    @SerializedName("photo_quality_downgrade_version")
    public final int LJIIIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778202u9) {
            return CheckNpe.checkEqual(((C778202u9) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedBaseConfigData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public C778202u9() {
        this(true, true, false, true, true, 3, 9000L, true, false, 26);
    }

    public C778202u9(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, long j, boolean z6, boolean z7, int i2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = i;
        this.LJI = j;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = i2;
    }
}
