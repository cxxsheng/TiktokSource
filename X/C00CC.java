package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_web_search_bar_black_list")
/* renamed from: X.00CC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CC {
    public static final String[] LIZ = (String[]) SettingsManager.getInstance().getValueSafely("search_web_search_bar_black_list", String[].class, new String[0]);
}
