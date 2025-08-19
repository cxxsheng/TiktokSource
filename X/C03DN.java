package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.PendingVideoState;

/* renamed from: X.03DN, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C03DN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PendingVideoState.values().length];
        try {
            iArr[PendingVideoState.Pending.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.ant8.AntiAddictionAvoidComponent$pendingVideoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PendingVideoState.Deleting.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.ant8.AntiAddictionAvoidComponent$pendingVideoObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
