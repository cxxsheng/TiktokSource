package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_web_ad_image_block")
/* renamed from: X.0IRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470890IRw {
    public static final C470900IRx LIZ;

    static {
        C470900IRx c470900IRx = (C470900IRx) SettingsManager.getInstance().getValueSafely("search_web_ad_image_block", C470900IRx.class, null);
        if (c470900IRx == null) {
            c470900IRx = new C470900IRx();
        }
        LIZ = c470900IRx;
    }
}
