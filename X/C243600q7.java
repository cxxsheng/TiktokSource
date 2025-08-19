package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_sticker_count_view_schema")
/* renamed from: X.00q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C243600q7 {
    public static final String LIZ;

    static {
        String stringValue = ABManager.getInstance().getStringValue(true, "live_sticker_count_view_schema", 31744, "sslocal://webcast_lynxview?type=popup&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fcommunity_live_notice_lynx_douyin%2Fpages%2Flive_notice_order%2Ftemplate.js&enable_latch=1&height=593&radius=20&gravity=bottom&pull_down_close=1&web_bg_color=%23ffffff&pull_down_indicator_not_show=1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
