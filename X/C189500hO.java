package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_default_placeholder")
/* renamed from: X.00hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C189500hO {
    public static final String LIZ = (String) SettingsManager.getInstance().getValueSafely("search_default_placeholder", String.class, "搜你想看的");
}
