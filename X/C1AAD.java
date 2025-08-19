package X;

import com.bytedance.bdp.app.minigame.lynx.handler.ResultType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1AAD, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ResultType.values().length];
        try {
            iArr[ResultType.CANNOT_FIND_CONATINER_ID.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.mi.ly.ha.UpdateGameContainerFrameApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ResultType.BULLET_VIEW_IS_NOT_SHOWING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.mi.ly.ha.UpdateGameContainerFrameApiHandler$handleApi$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
