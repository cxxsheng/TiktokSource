package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_continues_chat_bitmap_set_cache_to_mainthread")
/* renamed from: X.00F3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00F3 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_continues_chat_bitmap_set_cache_to_mainthread", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
