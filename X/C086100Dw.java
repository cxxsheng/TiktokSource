package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("download_permission_decision_by_server")
/* renamed from: X.00Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086100Dw {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("download_permission_decision_by_server", false);
}
