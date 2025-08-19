package X;

import com.bytedance.android.live.profit.scoreboard.EventName;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UNN, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EventName.values().length];
        try {
            iArr[EventName.ON_ROUND_MESSAGE_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.son1.SonicScoreboardService$start$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EventName.ON_ROUND_MESSAGE_FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.ope.son1.SonicScoreboardService$start$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EventName.ON_ROUND_MESSAGE_SCORE_CHANGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.ope.son1.SonicScoreboardService$start$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
