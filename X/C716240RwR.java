package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;

/* renamed from: X.0RwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C716240RwR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxMultiStylePrompt.Style.values().length];
        try {
            iArr[DuxMultiStylePrompt.Style.ACTION_SHEET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.sto2.con36.FamiliarEditBegForStayWorker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxMultiStylePrompt.Style.ALERT_DIALOG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.sto2.con36.FamiliarEditBegForStayWorker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxMultiStylePrompt.Style.POP_OVER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.sto2.con36.FamiliarEditBegForStayWorker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
