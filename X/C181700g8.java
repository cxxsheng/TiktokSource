package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("search_result_show_cost_opt")
/* renamed from: X.00g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181700g8 {
    @JvmStatic
    public static final boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("search_result_show_cost_opt", false);
    }
}
