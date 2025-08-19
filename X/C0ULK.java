package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant_base.playlet_incentive.RequestStatus;

/* renamed from: X.0ULK, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestStatus.values().length];
        try {
            iArr[RequestStatus.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.PlayletIncentiveComponent$handleResumeP$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
