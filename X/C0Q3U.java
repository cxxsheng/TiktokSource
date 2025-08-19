package X;

import com.bytedance.android.live.liveinteract.revenue.adventure.model.AdventureUpdateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Q3U, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0Q3U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AdventureUpdateType.values().length];
        try {
            iArr[AdventureUpdateType.UPDATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.adv1.AdventureOutService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdventureUpdateType.JOIN_RTC_ROOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.rev1.adv1.AdventureOutService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdventureUpdateType.LEAVE_RTC_ROOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.rev1.adv1.AdventureOutService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdventureUpdateType.CHECK_RTC_ROOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.rev1.adv1.AdventureOutService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
