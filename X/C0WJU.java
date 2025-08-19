package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;

/* renamed from: X.0WJU, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0WJU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CoCreatorInvitationAction.values().length];
        try {
            iArr[CoCreatorInvitationAction.Reject.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.CoCreateActionPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CoCreatorInvitationAction.Accept.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.coc.CoCreateActionPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
