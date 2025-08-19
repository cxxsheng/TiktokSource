package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0G6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C414310G6g {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        try {
            iArr[RequestType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.c2.flo.ha.HangoutDataHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestType.APPEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.f.c2.flo.ha.HangoutDataHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
