package X;

import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.18AN, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C18AN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICalendarManager.ErrorCode.values().length];
        try {
            iArr[ICalendarManager.ErrorCode.Success.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ann3.AnnouncementViewModel$insertLiveEventIntoCalendar$1$dis$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICalendarManager.ErrorCode.NoPermission.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ann3.AnnouncementViewModel$insertLiveEventIntoCalendar$1$dis$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
