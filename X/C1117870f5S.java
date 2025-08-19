package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;

/* renamed from: X.0f5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1117870f5S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AppWidgetKey.values().length];
        try {
            iArr[AppWidgetKey.TASK_PAGE_APP_WIDGET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.idl4.UgLuckycatPinWidgetResultMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppWidgetKey.TASK_PAGE_APP_WIDGET_11.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.js.idl4.UgLuckycatPinWidgetResultMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppWidgetKey.TASK_PAGE_APP_WIDGET_41.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.js.idl4.UgLuckycatPinWidgetResultMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AppWidgetKey.TASK_PAGE_MIUI_WIDGET.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.js.idl4.UgLuckycatPinWidgetResultMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
