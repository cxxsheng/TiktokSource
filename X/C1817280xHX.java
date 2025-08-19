package X;

import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xHX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1817280xHX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoomUpdateReason.values().length];
        try {
            iArr[RoomUpdateReason.PULL_COLD_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.gr.r.ColdStartPullDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RoomUpdateReason.PULL_RECONNECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.gr.r.ColdStartPullDelegate$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
