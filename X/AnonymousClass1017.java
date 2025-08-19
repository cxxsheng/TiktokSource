package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.guide_dialog.RevisitGuideDialogType;

/* renamed from: X.1017, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class AnonymousClass1017 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevisitGuideDialogType.values().length];
        try {
            iArr[RevisitGuideDialogType.SERIES_INNER_BACK_TIPS_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.guide_dialog.PlayletTabGuideUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevisitGuideDialogType.COLLECT_TIPS_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.guide_dialog.PlayletTabGuideUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
