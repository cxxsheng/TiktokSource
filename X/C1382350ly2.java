package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftDuplicateStatus;

/* renamed from: X.0ly2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1382350ly2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DraftDuplicateStatus.values().length];
        try {
            iArr[DraftDuplicateStatus.NO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransEnsureScene$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftDuplicateStatus.PART.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransEnsureScene$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DraftDuplicateStatus.ALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransEnsureScene$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
