package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;

/* renamed from: X.0Eg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C374860Eg5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AppWidgetKey.values().length];
        try {
            iArr[AppWidgetKey.DESKTOP_WIDGET_HANGOUT_22.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.des.ab.HangoutWidgetAB$AdaptiveConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppWidgetKey.DESKTOP_WIDGET_HANGOUT_42.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.des.ab.HangoutWidgetAB$AdaptiveConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppWidgetKey.DESKTOP_WIDGET_HANGOUT_44.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.han.des.ab.HangoutWidgetAB$AdaptiveConfig$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
