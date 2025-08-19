package X;

import com.bytedance.android.xr.ringtone.ui.select.page.enumm.XrRingTonePageState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xZ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1828140xZ3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XrRingTonePageState.values().length];
        try {
            iArr[XrRingTonePageState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.sel2.pag.XrRingToneBasePageFragment$initViewModels$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrRingTonePageState.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.ringtone.ui.sel2.pag.XrRingToneBasePageFragment$initViewModels$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrRingTonePageState.NORMAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.ringtone.ui.sel2.pag.XrRingToneBasePageFragment$initViewModels$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrRingTonePageState.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.x.ringtone.ui.sel2.pag.XrRingToneBasePageFragment$initViewModels$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XrRingTonePageState.EMPTY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.x.ringtone.ui.sel2.pag.XrRingToneBasePageFragment$initViewModels$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
