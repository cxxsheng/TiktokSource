package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("reverse_punish_banner_mainstate_show")
/* renamed from: X.00p0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C236700p0 {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "reverse_punish_banner_mainstate_show", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ex.ProfileMainStatePublishBannerReverseExp", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
