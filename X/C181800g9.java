package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("general_search_fix_timing_total_under_prefetch")
/* renamed from: X.00g9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181800g9 {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("general_search_fix_timing_total_under_prefetch", false);
    }
}
