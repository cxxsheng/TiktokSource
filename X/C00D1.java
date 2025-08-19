package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_collect_page_mem_leak_opt")
/* renamed from: X.00D1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00D1 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("profile_collect_page_mem_leak_opt", true);
}
