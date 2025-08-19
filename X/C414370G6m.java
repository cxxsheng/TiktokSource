package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0G6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C414370G6m {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        try {
            iArr[RequestType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.rep.LearningFeedDataRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.APPEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.lea.rep.LearningFeedDataRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
