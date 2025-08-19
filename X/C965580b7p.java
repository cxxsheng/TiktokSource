package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_fe_url_config")
/* renamed from: X.0b7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965580b7p {

    @Group
    public static final C965590b7q LIZ = new C965590b7q("https://web.byteky.com/ky/web/h5/species-baike", "https://web.byteky.com/ky/web/h5/protect-eye-remind?enter_method=click_learn_more");

    @JvmStatic
    public static final C965590b7q LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C965590b7q c965590b7q = LIZ;
            C965590b7q c965590b7q2 = (C965590b7q) settingsManager.getValueSafely("teen_fe_url_config", C965590b7q.class, c965590b7q);
            if (c965590b7q2 != null) {
                return c965590b7q2;
            }
            return c965590b7q;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.set1.tee81", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
