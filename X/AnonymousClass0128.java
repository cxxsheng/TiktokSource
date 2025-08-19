package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_vs_enable_watermark")
/* renamed from: X.0128, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0128 {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("live_vs_enable_watermark", true);
}
