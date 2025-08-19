package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus;

/* renamed from: X.0RZY, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RZY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecordPageOnCreateCheckStatus.values().length];
        LIZ = iArr;
        try {
            iArr[RecordPageOnCreateCheckStatus.ERROR_PLUGIN_NOT_LOADED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoRecordNewActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RecordPageOnCreateCheckStatus.ERROR_PRIVACY_NOT_PASSED_OR_TEEN_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.VideoRecordNewActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RecordPageOnCreateCheckStatus.ERROR_RECORD_ENV_NOT_READY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.VideoRecordNewActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[RecordPageOnCreateCheckStatus.ERROR_ROUTER_BLOCK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.ui.VideoRecordNewActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
