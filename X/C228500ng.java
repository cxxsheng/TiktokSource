package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_web_loading_timeout_limit")
/* renamed from: X.00ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C228500ng {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("search_web_loading_timeout_limit", 5000);
}
