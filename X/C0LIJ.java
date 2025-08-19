package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.api.model.OpenShareDailyJumpType;

/* renamed from: X.0LIJ, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LIJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OpenShareDailyJumpType.values().length];
        try {
            iArr[OpenShareDailyJumpType.JUMP_H5.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.api.mo.OpenShareDailyInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OpenShareDailyJumpType.JUMP_MICRO_APP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.api.mo.OpenShareDailyInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
