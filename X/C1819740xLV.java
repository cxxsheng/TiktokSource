package X;

import com.bytedance.android.xr.fusion.view.ModelUpdateReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1819740xLV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ModelUpdateReason.values().length];
        try {
            iArr[ModelUpdateReason.LOCAL_FRAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.v.XrVoipFloatWindowSceneDispatcher$updateCallerStatus$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ModelUpdateReason.REMOTE_FRAME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.v.XrVoipFloatWindowSceneDispatcher$updateCallerStatus$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ModelUpdateReason.STATE_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.fus.v.XrVoipFloatWindowSceneDispatcher$updateCallerStatus$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
