package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("scan_optimize_downgrade")
/* renamed from: X.012u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3121012u {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("scan_optimize_downgrade", false);
}
