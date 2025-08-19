package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("reward_panel_schema_settings")
/* renamed from: X.00py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C242700py {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("reward_panel_schema_settings", "aweme://lynxview_popup/?popup_enter_type=bottom&close_by_mask=1&height=430&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Faccount_lynx%2Ffe_reactlynx_account%2Fsrc%2Fpages%2Fvideo_admire%2Ftemplate.js&channel=fe_reactlynx_account&bundle=src/pages/video_admire/template.js&dynamic=1&use_bdx=1&use_gecko_first=1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
