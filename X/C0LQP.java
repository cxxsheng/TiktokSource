package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.picker.ChangeType;

/* renamed from: X.0LQP, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0LQP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChangeType.values().length];
        try {
            iArr[ChangeType.CHECK_STATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.se.PickerCellStateServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChangeType.ENABLE_STATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.pic.ri.se.PickerCellStateServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChangeType.BUTTON_STATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.pic.ri.se.PickerCellStateServiceLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
