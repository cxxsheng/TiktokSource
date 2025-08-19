package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0G6Y, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0G6Y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        try {
            iArr[RequestType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.int27.al.lis.rep3.InterestAwemeRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.APPEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.int27.al.lis.rep3.InterestAwemeRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
