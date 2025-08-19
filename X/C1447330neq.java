package X;

import com.bytedance.android.livesource.broadcast.preview.widget.focus.ScrollerItemType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0neq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1447330neq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ScrollerItemType.values().length];
        try {
            iArr[ScrollerItemType.Stick.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewDailyPlayScrollerWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScrollerItemType.Empty.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.PreviewDailyPlayScrollerWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
