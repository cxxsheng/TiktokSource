package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("new_hot_spot_channel_setting")
/* renamed from: X.00pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241800pp {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("new_hot_spot_channel_setting", "aweme://lynxview/?dynamic=3&use_bdx=1&enable_font_scale=1&bundle=main%2Ftemplate.js&trans_status_bar=1&channel=fe_reactlynx_hotspot_tab&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Ffe_reactlynx_hotspot_tab%2Fmain%2Ftemplate.js");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
