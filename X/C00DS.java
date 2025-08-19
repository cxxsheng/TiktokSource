package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("self_following_cache_time_setting")
/* renamed from: X.00DS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DS {
    public static final long LIZ = SettingsManager.getInstance().getLongValue("self_following_cache_time_setting", 259200000);
}
