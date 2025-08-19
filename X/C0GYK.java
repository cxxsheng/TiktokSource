package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;

/* renamed from: X.0GYK, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GYK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DraftSaveFrom.values().length];
        try {
            iArr[DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftSaveFrom.QUIT_TASK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftSaveFrom.IMAGE_EDIT_CLICK_SAVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftSaveFrom.EDIT_CLICK_SAVE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_RECORD.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftSaveFrom.CHECK_POINT_TO_DRAFT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftSaveFrom.CHECKPOINT_TO_DRAFT_AUTO.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.dr.se.DraftMobService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
