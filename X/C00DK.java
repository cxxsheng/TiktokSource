package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("friends_tab_deduplicate_valid_days")
/* renamed from: X.00DK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DK {
    public static final long LIZ = SettingsManager.getInstance().getLongValue("friends_tab_deduplicate_valid_days", 1);
}
