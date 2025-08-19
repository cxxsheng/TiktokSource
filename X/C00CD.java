package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ec_search_default_hint")
/* renamed from: X.00CD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CD {
    public static final String LIZ = (String) SettingsManager.getInstance().getValueSafely("ec_search_default_hint", String.class, "搜你想看的");
}
