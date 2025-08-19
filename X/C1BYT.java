package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopStyle;

/* renamed from: X.1BYT, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1BYT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PinTopStyle.values().length];
        try {
            iArr[PinTopStyle.NORMAL_SNACK_BAR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.pin14.ui.PinTopUIFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PinTopStyle.COMPLEX_SNACK_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.edi.pin14.ui.PinTopUIFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PinTopStyle.MID_WINDOW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.edi.pin14.ui.PinTopUIFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PinTopStyle.BOTTOM_WINDOW.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ho.edi.pin14.ui.PinTopUIFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
