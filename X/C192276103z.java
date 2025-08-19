package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.103z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C192276103z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        try {
            iArr[RequestType.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.rep.LearningBookDetailVideoFeedRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.REFRESH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.boo.boo.rep.LearningBookDetailVideoFeedRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.LOAD_MORE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.boo.boo.rep.LearningBookDetailVideoFeedRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
