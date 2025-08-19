package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("force_update_amap_privacy_status")
/* renamed from: X.00Dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084900Dk {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("force_update_amap_privacy_status", false);
}
