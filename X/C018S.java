package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("sub_tab_manager_add_init")
/* renamed from: X.018S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018S {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("sub_tab_manager_add_init", true);
}
