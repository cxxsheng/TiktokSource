package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_collect_page_live_data_opt")
/* renamed from: X.00Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C083800Cz {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_collect_page_live_data_opt", true);
}
