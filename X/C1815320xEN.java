package X;

import com.bytedance.android.xr.fusion.feedshare.clock.XrRoomClockController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xEN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1815320xEN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrRoomClockController.XrClockRole.values().length];
        try {
            iArr[XrRoomClockController.XrClockRole.HOST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.clock.XrRoomClockController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrRoomClockController.XrClockRole.GUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.clock.XrRoomClockController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
