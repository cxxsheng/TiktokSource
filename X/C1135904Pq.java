package X;

import com.bytedance.android.livesdk.room.state.LiveSdkState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04Pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1135904Pq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveSdkState.values().length];
        try {
            iArr[LiveSdkState.SDK_START_LOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sd.LiveSdkStateManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveSdkState.SDK_START_LOAD_FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.sd.LiveSdkStateManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveSdkState.SDK_UN_INSTALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.sd.LiveSdkStateManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
