package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_actionbar_sleep_notice_max_times")
/* renamed from: X.00Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C088400Et {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_actionbar_sleep_notice_max_times", 3);
}
