package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_emoji_overlapping_limit_count")
/* renamed from: X.00DC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DC {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_emoji_overlapping_limit_count", 8);
}
