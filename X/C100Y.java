package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGPayType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.100Y, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C100Y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CGPayType.values().length];
        try {
            iArr[CGPayType.START_PAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.lau.CGEnjoyPlayProvider$registerJSBEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CGPayType.RECEIVE_PAY_RESULT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.pro6.lau.CGEnjoyPlayProvider$registerJSBEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
