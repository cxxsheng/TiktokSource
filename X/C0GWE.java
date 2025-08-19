package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.inspire.InterceptEnterFrom;

/* renamed from: X.0GWE, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GWE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InterceptEnterFrom.values().length];
        try {
            iArr[InterceptEnterFrom.AICREATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.sto2.con36.FamiliarRecordBegForStayWorker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InterceptEnterFrom.INSPIRE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.sto2.con36.FamiliarRecordBegForStayWorker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
