package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;

/* renamed from: X.0T8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C746170T8q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DraftAndPublishApi.SaveDraftFrom.values().length];
        try {
            iArr[DraftAndPublishApi.SaveDraftFrom.USER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftAndPublishApi.SaveDraftFrom.PUBLISH_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        DraftAndPublishApi.PublishFrom.values();
        try {
            DraftAndPublishApi.PublishFrom.BOTTOM_BAR.ordinal();
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DraftAndPublishApi.PublishFrom.SKIP_EDIT_PAGE.ordinal();
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DraftAndPublishApi.PublishFrom.PREVIEW_PAGE.ordinal();
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DraftAndPublishApi.PublishFrom.BOTTOM_BAR_FRIENDS_DAILY.ordinal();
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DraftAndPublishApi.PublishFrom.BOTTOM_BAR_SCHOOL_CIRCLE.ordinal();
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DraftAndPublishApi.PublishFrom.ACTION_BAR.ordinal();
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DraftAndPublishApi.PublishFrom.NONE.ordinal();
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.sho.ui.com.com7.bo.ToModifierTagUtilsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
