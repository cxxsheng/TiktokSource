package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;

/* renamed from: X.0UM4, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UM4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SmartPostLoadCntHelper.PostLoadType.values().length];
        try {
            iArr[SmartPostLoadCntHelper.PostLoadType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.SmartPostLoadCntHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SmartPostLoadCntHelper.PostLoadType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.uti.SmartPostLoadCntHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
