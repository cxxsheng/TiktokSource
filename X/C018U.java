package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_on_page_select_in_profile")
/* renamed from: X.018U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C018U {
    public static final boolean LIZ;

    static {
        new C018U();
        LIZ = SettingsManager.getInstance().getBooleanValue("fix_on_page_select_in_profile", true);
    }
}
