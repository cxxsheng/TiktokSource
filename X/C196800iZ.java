package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("challenge_live_icon_setting")
/* renamed from: X.00iZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196800iZ {
    @JvmStatic
    public static final String LIZ() {
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("challenge_live_icon_setting", "https://p3.douyinpic.com/aweme-client-static-resource/challenge_live_normal_icon.webp~tplv-obj.image");
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ab.com377", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return "https://p3.douyinpic.com/aweme-client-static-resource/challenge_live_normal_icon.webp~tplv-obj.image";
        }
    }
}
