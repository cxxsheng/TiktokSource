package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_chapter_view_scroll_fix")
/* renamed from: X.00CM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00CM {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!SettingsManager.getInstance().getBooleanValue("search_chapter_view_scroll_fix", true)) {
            z = false;
        }
        LIZ = z;
    }
}
