package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailCircleState;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailReqMode;

/* renamed from: X.100Q, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C100Q {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[NearbyUgcDetailReqMode.values().length];
        try {
            iArr[NearbyUgcDetailReqMode.ONLINE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyUgcDetailReqMode.OFFLINE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[NearbyUgcDetailCircleState.values().length];
        try {
            iArr2[NearbyUgcDetailCircleState.INIT_STATE.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NearbyUgcDetailCircleState.A_STATE.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[NearbyUgcDetailCircleState.C_STATE.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
