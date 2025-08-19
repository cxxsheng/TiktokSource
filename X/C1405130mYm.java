package X;

import com.aweme.im.platform.host.business.friends.wrapper.AddMateActionTypeStub;
import com.aweme.im.platform.host.business.friends.wrapper.TransitionSceneStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.anim.IMomentPageShareAnimService;

/* renamed from: X.0mYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final /* synthetic */ class C1405130mYm {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        IMomentPageShareAnimService.TransitionScene.values();
        try {
            IMomentPageShareAnimService.TransitionScene.FAMILIAR_SKYLINE.ordinal();
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            IMomentPageShareAnimService.TransitionScene.IM_SKYLINE.ordinal();
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            IMomentPageShareAnimService.TransitionScene.NOTIFICATION.ordinal();
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            IMomentPageShareAnimService.TransitionScene.IM_SESSION_AND_CHAT.ordinal();
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr = new int[TransitionSceneStub.values().length];
        try {
            iArr[TransitionSceneStub.FAMILIAR_SKYLINE.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TransitionSceneStub.IM_SKYLINE.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TransitionSceneStub.NOTIFICATION.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TransitionSceneStub.IM_SESSION_AND_CHAT.ordinal()] = 4;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[AddMateActionTypeStub.values().length];
        try {
            iArr2[AddMateActionTypeStub.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[AddMateActionTypeStub.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[AddMateActionTypeStub.PASS.ordinal()] = 3;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.aw.i.pla.hos.bu.fri.wr.WrapperKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
