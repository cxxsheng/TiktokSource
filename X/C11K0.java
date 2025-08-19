package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11K0, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C11K0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConnectionState.values().length];
        try {
            iArr[ConnectionState.CONNECTING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.CJCodeCommonHostServiceImpl$getByteSyncAbility$1$registerWsConnectStateListener$stateListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConnectionState.CONNECT_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cjp.hos1.CJCodeCommonHostServiceImpl$getByteSyncAbility$1$registerWsConnectStateListener$stateListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConnectionState.CONNECTED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cjp.hos1.CJCodeCommonHostServiceImpl$getByteSyncAbility$1$registerWsConnectStateListener$stateListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConnectionState.CONNECT_CLOSED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.cjp.hos1.CJCodeCommonHostServiceImpl$getByteSyncAbility$1$registerWsConnectStateListener$stateListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
