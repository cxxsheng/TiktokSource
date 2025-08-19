package X;

import com.bytedance.bdp.app.miniapp.se.video.utils.CheckFilePathError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0x2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1807950x2U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CheckFilePathError.ErrorType.values().length];
        try {
            iArr[CheckFilePathError.ErrorType.FILE_PATH_ILLEGAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.vi.pu.pro13.VideoPathProcessor$processBeforeVideoMessage$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CheckFilePathError.ErrorType.FILE_NOT_READABLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.vi.pu.pro13.VideoPathProcessor$processBeforeVideoMessage$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CheckFilePathError.ErrorType.FILE_NOT_EXIST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.vi.pu.pro13.VideoPathProcessor$processBeforeVideoMessage$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CheckFilePathError.ErrorType.FILE_PATH_EMPTY.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.vi.pu.pro13.VideoPathProcessor$processBeforeVideoMessage$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
