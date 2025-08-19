package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ug_aweme_widget_update_interval")
/* renamed from: X.0112, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0112 {
    public static final AnonymousClass0112 LIZ = new AnonymousClass0112();
    public static final long LIZIZ = SettingsManager.getInstance().getLongValue("ug_aweme_widget_update_interval", 60000);
}
