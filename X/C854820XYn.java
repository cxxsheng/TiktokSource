package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;

/* renamed from: X.0XYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final /* synthetic */ class C854820XYn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProfileDotBusiness.values().length];
        try {
            iArr[ProfileDotBusiness.PROFILE_ADD_FRIEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.dot.hep.ProfileDotHelperUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileDotBusiness.PROFILE_LOGIN_GUIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.dot.hep.ProfileDotHelperUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileDotBusiness.COLLECT_TAB.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.dot.hep.ProfileDotHelperUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileDotBusiness.COMPILATION_TAB.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pr.dot.hep.ProfileDotHelperUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileDotBusiness.COLLECT_POI_TAB.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.pr.dot.hep.ProfileDotHelperUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileDotBusiness.COLLECT_GROUPON_TAB.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.pr.dot.hep.ProfileDotHelperUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
