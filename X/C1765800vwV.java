package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;

/* renamed from: X.0vwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1765800vwV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AS_ENCODE_PROFILE.values().length];
        try {
            iArr[AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.con55.AS_ENCODE_PROFILE$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_BASELINE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.as.con55.AS_ENCODE_PROFILE$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_MAIN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.as.con55.AS_ENCODE_PROFILE$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AS_ENCODE_PROFILE.AS_ENCODE_PROFILE_HIGH.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.as.con55.AS_ENCODE_PROFILE$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
