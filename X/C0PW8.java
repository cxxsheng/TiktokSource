package X;

import com.bytedance.android.livesdk.revenue.ktv.IRevKtvRoomInfo$Kind;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0PW8, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0PW8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IRevKtvRoomInfo$Kind.values().length];
        try {
            iArr[IRevKtvRoomInfo$Kind.Singing.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.vot2.tra.VoteKtvInfoMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevKtvRoomInfo$Kind.Paused.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.vot2.tra.VoteKtvInfoMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevKtvRoomInfo$Kind.Idle.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.pro9.vot2.tra.VoteKtvInfoMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IRevKtvRoomInfo$Kind.CountDown.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.pro9.vot2.tra.VoteKtvInfoMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
