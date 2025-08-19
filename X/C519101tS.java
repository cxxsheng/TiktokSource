package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.01tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public /* synthetic */ class C519101tS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SessionParamsType.values().length];
        try {
            iArr[SessionParamsType.TRACK_PARAMS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ses.Session$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SessionParamsType.SCHEMA_PARAMS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bas1.ses.Session$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SessionParamsType.EXTRA_PARAMS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.bas1.ses.Session$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
