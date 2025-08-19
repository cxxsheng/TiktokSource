package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("use_new_page_identify")
/* renamed from: X.0J1W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1W {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!SettingsManager.getInstance().getBooleanValue("use_new_page_identify", true)) {
            z = false;
        }
        LIZ = z;
    }
}
