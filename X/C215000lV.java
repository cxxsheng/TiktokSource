package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("follow_status_error_switch")
/* renamed from: X.00lV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C215000lV {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("follow_status_error_switch", false);
}
