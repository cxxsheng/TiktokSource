package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus;

/* renamed from: X.0RZZ, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RZZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecordPageOnCreateCheckStatus.values().length];
        try {
            iArr[RecordPageOnCreateCheckStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.singlecreation.SCRecordRootScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
