package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_mode_protocol_url_config")
/* renamed from: X.0Vyx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819720Vyx {

    @Group
    public static final C819730Vyy LIZ = new C819730Vyy("https://api.amemv.com/draft/douyin_agreement/79f8e7b6-e39d-4329-9cec-da7d38efc43a.html?hide_nav_bar=1", "https://api.amemv.com/magic/eco/runtime/release/6086d26dbe98180570886317?appType=douyin&showNavigationBar=1&hide_nav_bar=false", "https://api.amemv.com/draft/douyin_agreement/06c0b91e-829a-4742-9bdd-bbc23d9366a4.html?hide_nav_bar=1", "https://api.amemv.com/draft/douyin_agreement/4b946eba-cd9a-4717-bdab-47d6e85b18b0.html?hide_nav_bar=1", "https://api.amemv.com/draft/douyin_agreement/194077e3-5f6f-4fd8-b7ca-3b2c878bea30.html?hide_nav_bar=1", "aweme://webview/?url=https%3a%2f%2fhelpdesk.bytedance.com%2fsites%2fstandalone%2fhelpcenter%2ffeedback%2f%3fbiz_id%3d2%26qr_id%3d14108%26feedback_source%3dteen_mode%26hide_nav_bar%3d1%26should_full_screen%3d1");

    @JvmStatic
    public static final C819730Vyy LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C819730Vyy c819730Vyy = LIZ;
            C819730Vyy c819730Vyy2 = (C819730Vyy) settingsManager.getValueSafely("teen_mode_protocol_url_config", C819730Vyy.class, c819730Vyy);
            if (c819730Vyy2 != null) {
                return c819730Vyy2;
            }
            return c819730Vyy;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com141.com.set1.tee61", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
