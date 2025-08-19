package X;

import com.bytedance.android.format.utils.ConstValue$LeaveReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1DyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2277481DyR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConstValue$LeaveReason.values().length];
        try {
            iArr[ConstValue$LeaveReason.CLOSE_BY_USER_SWIPE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.r.ta.LeaveFormatLiveTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConstValue$LeaveReason.CLOSE_BY_USER_CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.for.l.r.ta.LeaveFormatLiveTask$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
