package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("series_pocket_panel_scheme")
/* renamed from: X.00pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242200pt {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("series_pocket_panel_scheme", "sslocal://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fplaylet_lynx_douyin%2Fpages%2Fplaylet_episode_panel%2Ftemplate.js&pad_use_phone_size=0&enable_pad_adapter=1&screen_size_adaptation=1&enable_prefetch=1&enable_preload=all&mix_container_type=annie&bdhm_pid=playlet_lynx_playlet_episode_panel&bdhm_bid=ife_webcast_vs_fe_playlet");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
