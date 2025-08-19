package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_touch_pre_pull")
/* renamed from: X.00Dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084800Dj {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("live_touch_pre_pull", false);
}
