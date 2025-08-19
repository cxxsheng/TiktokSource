package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("app_mix_urls")
/* renamed from: X.10Z3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Z3 {

    @Group
    public static final C10Z2 LIZ = new C10Z2("https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=edit", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=preview", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=recommend", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=create", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=recommend_v2", "https://aweme.snssdk.com/goofy/fe_react_main/collection/index.html?hide_nav_bar=1&route=preview_v2");
    public static C10Z2 LIZIZ;

    @JvmStatic
    public static final C10Z2 LIZ() {
        C10Z2 c10z2 = LIZIZ;
        if (c10z2 != null) {
            return c10z2;
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        C10Z2 c10z22 = LIZ;
        C10Z2 c10z23 = (C10Z2) settingsManager.getValueSafely("app_mix_urls", C10Z2.class, c10z22);
        if (c10z23 != null) {
            LIZIZ = c10z23;
        }
        C10Z2 c10z24 = LIZIZ;
        if (c10z24 != null) {
            return c10z24;
        }
        return c10z22;
    }
}
