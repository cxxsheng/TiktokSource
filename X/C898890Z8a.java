package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_entrance_location_whitelist")
/* renamed from: X.0Z8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898890Z8a {
    public static final C898900Z8b LIZ = (C898900Z8b) SettingsManager.getInstance().getValueSafely("search_entrance_location_whitelist", C898900Z8b.class, null);
}
