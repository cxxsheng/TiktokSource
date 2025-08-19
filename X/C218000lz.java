package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("following_recent_update_skip_watched_author")
/* renamed from: X.00lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C218000lz {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("following_recent_update_skip_watched_author", true);
}
