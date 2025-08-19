package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.slardar.IMCrashReporter;

/* renamed from: X.0jIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1279740jIX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMCrashReporter.Type.values().length];
        try {
            iArr[IMCrashReporter.Type.CustomTag.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.slardar.DefaultCrashReporter$putBizInfo$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMCrashReporter.Type.UserData.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.slardar.DefaultCrashReporter$putBizInfo$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
