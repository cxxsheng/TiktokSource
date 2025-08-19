package X;

import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1EkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2294211EkK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BacktrackState.values().length];
        try {
            iArr[BacktrackState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.TIMEOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.BACKTRACK_DOING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.PREVIEWING.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.DONE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.ch.vie2.too.ToolbarAudienceRecordBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
