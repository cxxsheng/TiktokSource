package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("color_ring_memory_leak_fix_downgrade")
/* renamed from: X.0yDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853050yDE {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("color_ring_memory_leak_fix_downgrade", false);
    }
}
