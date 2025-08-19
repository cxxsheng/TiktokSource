package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_widget_action_downgrade")
/* renamed from: X.00FA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00FA {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("search_widget_action_downgrade", false);
}
