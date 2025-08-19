package X;

import com.bytedance.bdp.appbase.approute.contextservice.entity.NavigateToMiniAppError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C485540IuD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NavigateToMiniAppError.values().length];
        try {
            iArr[NavigateToMiniAppError.UN_SUPPORT_ON_GAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NavigateToMiniAppError.CANNOT_JUMP_SELF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NavigateToMiniAppError.NAVIGATE_APP_ID_NOT_IN_JUMP_LIST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NavigateToMiniAppError.CANCEL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.app.cp.im.ext2.ha.approute.NavigateToMiniProgramApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
