package X;

import com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1802850wuG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CalendarResultCallback.CalendarError.values().length];
        try {
            iArr[CalendarResultCallback.CalendarError.AUTH_DENY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.CREATE_ACCOUNT_FAIL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.GET_APPLICATION_FAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.PERMISSION_2_DENY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.REMOVE_REPEATED_EVENT_FAIL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.ADD_EVENT_FAIL.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.ADD_REMIND_FAIL.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.INVOKE_FREQUENTLY.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.PRIVACY_SCOPE_BEYOND.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CalendarResultCallback.CalendarError.PRIVACY_AUTH_DENY.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.bd.ap.m.se.cp.ha.cal.AddCalendarEventApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
