package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

@SettingsKey("follow_feed_monitor_cache_setting")
/* renamed from: X.00DW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DW {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("follow_feed_monitor_cache_setting", LivePhotoEditExperiments.DEFAULT);
}
