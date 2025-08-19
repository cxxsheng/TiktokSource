package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;

/* renamed from: X.0T7D, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DraftAndPublishApi.EventType.values().length];
        try {
            iArr[DraftAndPublishApi.EventType.ON_PUBLISH_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.xbi.CreationXBizPublishComponent$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftAndPublishApi.EventType.ON_QUICK_PUBLISH_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.com7.xbi.CreationXBizPublishComponent$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftAndPublishApi.EventType.ON_SAVE_DRAFT_DONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.com.com7.xbi.CreationXBizPublishComponent$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
