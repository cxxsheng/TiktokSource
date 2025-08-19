package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("nearby_repeated_bubble_req_interval")
/* renamed from: X.00CY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CY {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("nearby_repeated_bubble_req_interval", 3600);
}
