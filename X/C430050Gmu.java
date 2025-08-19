package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;

/* renamed from: X.0Gmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C430050Gmu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DraftAndPublishApi.SaveDraftFrom.values().length];
        try {
            iArr[DraftAndPublishApi.SaveDraftFrom.USER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.draftandpublish.DraftAndPublishComponent$showToast$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftAndPublishApi.SaveDraftFrom.PUBLISH_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.com7.draftandpublish.DraftAndPublishComponent$showToast$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
