package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_collect_folder_request_opt")
/* renamed from: X.00mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C221600mZ {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_collect_folder_request_opt", true);
}
