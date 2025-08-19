package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("optimize_download_permission_debug_enable")
/* renamed from: X.00Du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C085900Du {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("optimize_download_permission_debug_enable", false);
}
