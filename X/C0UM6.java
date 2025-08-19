package X;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UM6, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UM6 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[TTCJPayDoFaceLive.CJPayFaceUIType.values().length];
        try {
            iArr[TTCJPayDoFaceLive.CJPayFaceUIType.FULL_SCREEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.hos1.CJFaceServiceImpl$invokeFace$delegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TTCJPayDoFaceLive.CJPayFaceUIType.HALF_SCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cjp.hos1.CJFaceServiceImpl$invokeFace$delegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[TTCJPayDoFaceLive.CJPayFaceUEType.values().length];
        try {
            iArr2[TTCJPayDoFaceLive.CJPayFaceUEType.SHOW_FACE.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cjp.hos1.CJFaceServiceImpl$invokeFace$delegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[TTCJPayDoFaceLive.CJPayFaceUEType.VIRTUAL_AVATAR.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.cjp.hos1.CJFaceServiceImpl$invokeFace$delegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[TTCJPayDoFaceLive.CJPayFaceUEType.NO_FACE.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.cjp.hos1.CJFaceServiceImpl$invokeFace$delegate$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
