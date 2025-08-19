package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("playlet_skylight_scheme")
/* renamed from: X.00pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242500pw {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("playlet_skylight_scheme", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Fplaylet_center_douyin%2Fpages%2Fskylight%2Ftemplate.js&mix_container_type=annie&enable_preload=1&enable_prefetch=1&hide_nav_bar=1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
