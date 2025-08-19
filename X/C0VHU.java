package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.login.authorize.platforms.ReportTokenResponseUtil;

/* renamed from: X.0VHU, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0VHU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReportTokenResponseUtil.TokenResponseStatus.values().length];
        LIZ = iArr;
        try {
            iArr[ReportTokenResponseUtil.TokenResponseStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log4.aut7.pla124.ReportTokenResponseUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ReportTokenResponseUtil.TokenResponseStatus.FAILURE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.log4.aut7.pla124.ReportTokenResponseUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ReportTokenResponseUtil.TokenResponseStatus.CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.log4.aut7.pla124.ReportTokenResponseUtil$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
