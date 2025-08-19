package X;

import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1457710nva {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.values().length];
        try {
            iArr[BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.flo2.BroadcastFloatWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_TIP_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.flo2.BroadcastFloatWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro.flo2.BroadcastFloatWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
