package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_fix_aweme_count_reverse")
/* renamed from: X.011D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011D {
    public static final /* synthetic */ int LIZ = 0;

    static {
        SettingsManager.getInstance().getBooleanValue("profile_fix_aweme_count_reverse", false);
    }
}
