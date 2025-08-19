package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedLockOrientation;

/* renamed from: X.0tQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1669290tQq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressFastSpeedLockOrientation.values().length];
        try {
            iArr[LongPressFastSpeedLockOrientation.SWIPE_UP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.spe13.uti.LongPressLockSpeedHelper$VerticalLockSpeedConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressFastSpeedLockOrientation.SWIPE_DOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.con7.spe13.uti.LongPressLockSpeedHelper$VerticalLockSpeedConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
