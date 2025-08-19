package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.recorder.filter.swipe.SwitchType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0R22, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0R22 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SwitchType.values().length];
        try {
            iArr[SwitchType.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.rec1.fi.swi.FilterSwipeLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SwitchType.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.rec1.fi.swi.FilterSwipeLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SwitchType.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.rec1.fi.swi.FilterSwipeLogicComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
