package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("familiar_feed_api_recent_stories_length")
/* renamed from: X.018Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018Z {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("familiar_feed_api_recent_stories_length", 100);
}
