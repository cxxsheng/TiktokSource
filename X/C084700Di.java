package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_preview_main_leak")
/* renamed from: X.00Di, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C084700Di {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("live_preview_main_leak", false);
}
