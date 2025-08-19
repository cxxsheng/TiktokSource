package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDataState;

/* renamed from: X.0y3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1847110y3e {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMShareProfileDataState.values().length];
        try {
            iArr[IMShareProfileDataState.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileDialog$IMShareProfileModel$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMShareProfileDataState.LOADING_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileDialog$IMShareProfileModel$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMShareProfileDataState.MORE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileDialog$IMShareProfileModel$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMShareProfileDataState.NO_MORE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileDialog$IMShareProfileModel$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMShareProfileDataState.ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileDialog$IMShareProfileModel$init$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
