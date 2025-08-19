package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_live_push_show_in_other_home")
/* renamed from: X.00Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C088900Ey {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("enable_live_push_show_in_other_home", false);
}
