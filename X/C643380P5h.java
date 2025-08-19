package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.type.RoomStateChangeReason;

/* renamed from: X.0P5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C643380P5h {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoomStateChangeReason.values().length];
        try {
            iArr[RoomStateChangeReason.JOIN_ROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.new6.XrCallingCoreImpl$rtcIRTCRoomEventHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RoomStateChangeReason.RECONNECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.new6.XrCallingCoreImpl$rtcIRTCRoomEventHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
