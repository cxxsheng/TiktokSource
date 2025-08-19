package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_fix_not_see_him_event")
/* renamed from: X.00EP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EP {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("enable_fix_not_see_him_event", true);
}
