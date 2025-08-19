package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("account_info_request_opt")
/* renamed from: X.00l4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C212300l4 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("account_info_request_opt", true);
}
