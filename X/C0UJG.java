package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.playfailed.LoadResultType;

/* renamed from: X.0UJG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadResultType.values().length];
        try {
            iArr[LoadResultType.LOAD_RESULT_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.playfailed.SeriesRefreshVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadResultType.LOAD_RESULT_NULL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.playfailed.SeriesRefreshVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
