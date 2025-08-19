package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

@SettingsKey("ft_feed_insert_custom_data_max_count")
/* renamed from: X.00Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C087700Em {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("ft_feed_insert_custom_data_max_count", UserPublishActiveness.INVALID_VALUE);
}
