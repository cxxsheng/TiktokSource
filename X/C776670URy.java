package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_delete_item_config")
/* renamed from: X.0URy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776670URy {
    public static final C776660URx LIZ;

    static {
        C776660URx c776660URx = new C776660URx(20);
        C776660URx c776660URx2 = (C776660URx) SettingsManager.getInstance().getValueSafely("search_delete_item_config", C776660URx.class, c776660URx);
        if (c776660URx2 != null) {
            c776660URx = c776660URx2;
        }
        LIZ = c776660URx;
    }
}
