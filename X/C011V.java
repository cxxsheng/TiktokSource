package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_ai_monitor_new_enable")
/* renamed from: X.011V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011V {
    public static final C011V LIZ = new C011V();
    public static final boolean LIZIZ = SettingsManager.getInstance().getBooleanValue("search_ai_monitor_new_enable", true);
}
