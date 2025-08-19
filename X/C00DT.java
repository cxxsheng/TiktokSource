package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_preview_room_back_search_cache_opt")
/* renamed from: X.00DT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DT {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("live_preview_room_back_search_cache_opt", true);
}
