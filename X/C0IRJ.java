package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_feed_privacy_check_validate_opt")
/* renamed from: X.0IRJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRJ {

    @Group(isDefault = true, value = "默认开启")
    public static final C0IRD LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final long LIZLLL;

    static {
        C0IRD c0ird = new C0IRD(false, 100, 30L);
        LIZ = c0ird;
        try {
            C0IRD c0ird2 = (C0IRD) SettingsManager.getInstance().getValueSafely("im_feed_privacy_check_validate_opt", C0IRD.class, c0ird);
            if (c0ird2 != null) {
                c0ird = c0ird2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMFeedPrivacyCheckAwemeValidateOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c0ird = LIZ;
        }
        LIZIZ = c0ird.LIZ();
        LIZJ = c0ird.LIZJ();
        LIZLLL = c0ird.LIZIZ() * 1000;
    }
}
