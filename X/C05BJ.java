package X;

import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.05BJ, reason: invalid class name */
/* loaded from: classes23.dex */
public /* synthetic */ class C05BJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BacktrackState.values().length];
        try {
            iArr[BacktrackState.TIMEOUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.aud18.LiveAudienceBacktrackPreviewDialog$onCreateDialog$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.aud18.LiveAudienceBacktrackPreviewDialog$onCreateDialog$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BacktrackState.DONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.aud18.LiveAudienceBacktrackPreviewDialog$onCreateDialog$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
