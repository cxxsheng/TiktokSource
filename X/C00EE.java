package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("collect_folder_info_update")
/* renamed from: X.00EE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EE {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("collect_folder_info_update", true);
}
