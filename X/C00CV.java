package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("text_token_down_grade")
/* renamed from: X.00CV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CV {
    public static final boolean LIZ;

    static {
        new C00CV();
        LIZ = SettingsManager.getInstance().getBooleanValue("text_token_down_grade", false);
    }
}
