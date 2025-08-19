package X;

import com.bytedance.android.live.room.incentiveinfo.model.BizContentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1606290rnE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BizContentType.values().length];
        try {
            iArr[BizContentType.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.inc8.vie.RoomIndicatorHolder$playNewOrderTips$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BizContentType.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.r.inc8.vie.RoomIndicatorHolder$playNewOrderTips$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
