package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("awe_image_comment_support_camera_page_config")
/* renamed from: X.0zyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921070zyw {

    @Group(isDefault = true, value = "开启")
    public static final C1921060zyv LIZ;
    public static final C1921060zyv LIZIZ;

    static {
        C1921060zyv c1921060zyv = new C1921060zyv();
        LIZ = c1921060zyv;
        LIZIZ = (C1921060zyv) SettingsManager.getInstance().getValueSafely("awe_image_comment_support_camera_page_config", C1921060zyv.class, c1921060zyv);
    }
}
