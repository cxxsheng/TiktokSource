package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;

/* renamed from: X.16AC, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C16AC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnchorIntentionAction.values().length];
        try {
            iArr[AnchorIntentionAction.Like.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.vc.ExpandViewController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorIntentionAction.FocusOnAuthor.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.com.vc.ExpandViewController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
