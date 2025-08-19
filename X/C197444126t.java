package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.data.CommonWsMsgType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.126t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197444126t {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonWsMsgType.values().length];
        try {
            iArr[CommonWsMsgType.MINORS_BLOCKED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CloudGamePlayEventHelper$playerListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
