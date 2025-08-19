package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_web_catalog_loading_timeout_limit")
/* renamed from: X.00F8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00F8 {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("search_web_catalog_loading_timeout_limit", 5000);
}
