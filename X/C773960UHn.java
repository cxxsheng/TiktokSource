package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773960UHn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxSwitch.DuxSwitchStyleMode.values().length];
        try {
            iArr[DuxSwitch.DuxSwitchStyleMode.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.duxswitch.DuxSwitch$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxSwitch.DuxSwitchStyleMode.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.duxswitch.DuxSwitch$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
