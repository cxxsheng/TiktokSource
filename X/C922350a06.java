package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.FansRedPacketLogUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a06, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922350a06 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("distinguish_style")
    public int LIZIZ;

    @SerializedName("start_interval")
    public long LIZJ = 5;

    @SerializedName("showing_duration")
    public long LIZLLL = 10;

    @SerializedName("buffer_duration")
    public long LJ = 15;

    @SerializedName("show_pages")
    public List<String> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow"});

    @SerializedName("lucky_money_schema")
    public String LJI = "sslocal://webcast_lynxview?type=popup&width_percent=100&height_percent=100&forbid_right_back=1&open_animate=0&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Flive-open%2Ftemplate.js&enter_source=live_rp_share_in_app_group&redpacket_channel=2&pad_use_phone_size=1&margin_bottom=0&margin_right=0";

    @SerializedName("schema_entrance")
    public List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{FansRedPacketLogUtils.TeaSourceType.FOLLOW_LIVE_COVER.getValue(), FansRedPacketLogUtils.TeaSourceType.WINDOW_ICON.getValue(), FansRedPacketLogUtils.TeaSourceType.WINDOW_BOTTOM_BUTTON.getValue()});

    public final long LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final boolean LIZ(FansRedPacketLogUtils.TeaSourceType teaSourceType) {
        Intrinsics.checkNotNullParameter(teaSourceType, "teaSourceType");
        return this.LJII.contains(teaSourceType.getValue());
    }
}
