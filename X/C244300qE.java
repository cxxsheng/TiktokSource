package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_share_copy_channel_tab_name")
/* renamed from: X.00qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C244300qE {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("aweme_share_copy_channel_tab_name", "分享至");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
