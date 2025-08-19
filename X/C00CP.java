package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("account_app_log_common_header")
/* renamed from: X.00CP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CP {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("account_app_log_common_header", false);
}
