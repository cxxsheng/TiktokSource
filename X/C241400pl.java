package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("profile_like_collect_pc_guide_schema")
/* renamed from: X.00pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241400pl {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("profile_like_collect_pc_guide_schema", "aweme://lynxview_popup?mix_container_type=annie&mask_color=00000080&close_by_mask=1&close_by_gesture=1&url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fprofile_lynx_profile_batch_processing%2Fpages%2Fguide%2Ftemplate.js");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
