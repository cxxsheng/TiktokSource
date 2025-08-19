package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_widget_update_killed_interval")
/* renamed from: X.00nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C226900nQ {
    public static final long LIZ = SettingsManager.getInstance().getLongValue("search_widget_update_killed_interval", 1800000);
}
