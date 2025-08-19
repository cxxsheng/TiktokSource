package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.pendant_base.playlet_incentive.FetchPendantEnter;

/* renamed from: X.0UMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775140UMb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FetchPendantEnter.values().length];
        try {
            iArr[FetchPendantEnter.FROM_ENTER_PLAYLET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla128.PlayletIncentiveComponent$fetchPendantData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FetchPendantEnter.FROM_SWITCH_SERIES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pen.pla128.PlayletIncentiveComponent$fetchPendantData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
