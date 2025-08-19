package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_aweme_provider_start_index_jump_fix1")
/* renamed from: X.00iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196300iU {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_aweme_provider_start_index_jump_fix1", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.exp1.IMAwemeProviderStartIndexJumpFixV1", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
