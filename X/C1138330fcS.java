package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.goldbooster_api.ICoinAwardExitService;

/* renamed from: X.0fcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1138330fcS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICoinAwardExitService.UpdateStrategy.values().length];
        try {
            iArr[ICoinAwardExitService.UpdateStrategy.MEMORY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.coi21.CoinAwardExitService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICoinAwardExitService.UpdateStrategy.DISK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.go.coi21.CoinAwardExitService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICoinAwardExitService.UpdateStrategy.ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.go.coi21.CoinAwardExitService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
