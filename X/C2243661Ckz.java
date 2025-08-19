package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxPopViewClickType;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.LynxPopViewCloseType;

/* renamed from: X.1Ckz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final /* synthetic */ class C2243661Ckz {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[LynxPopViewClickType.values().length];
        try {
            iArr[LynxPopViewClickType.OTHER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxPopViewClickType.CLICK_MASK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxPopViewClickType.CLOSE_BUTTON.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxPopViewClickType.POSITIVE_BUTTON.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxPopViewClickType.NEGATIVE_BUTTON.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[LynxPopViewCloseType.values().length];
        try {
            iArr2[LynxPopViewCloseType.CLOSE_BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LynxPopViewCloseType.OUTSIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LynxPopViewCloseType.INSIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ho.pop1.ta.lynxpop.AbsLynxDynamicPopViewTaskKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
