package X;

import com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19585911dG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenMobileGameUtil.GameStatus.values().length];
        try {
            iArr[OpenMobileGameUtil.GameStatus.GAME_STATUS_INSTALLED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.OpenMobileGameUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenMobileGameUtil.GameStatus.GAME_STATUS_INSTALLED_BUT_FAILED_TO_OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.com.ut.OpenMobileGameUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenMobileGameUtil.GameStatus.GAME_STATUS_UNINSTALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.com.ut.OpenMobileGameUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenMobileGameUtil.GameStatus.GAME_STATUS_CONSIDER_OPEN_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.com.ut.OpenMobileGameUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
