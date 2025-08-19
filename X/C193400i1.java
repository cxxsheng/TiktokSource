package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_aweme_reviewing_cover_not_show")
/* renamed from: X.00i1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C193400i1 {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_aweme_reviewing_cover_not_show", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImAwemeReviewingCoverNotShow", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
