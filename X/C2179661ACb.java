package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailReqScene;

/* renamed from: X.1ACb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2179661ACb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyUgcDetailReqScene.values().length];
        try {
            iArr[NearbyUgcDetailReqScene.CIRCLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$onlineLoadMoreInner$disposable$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyUgcDetailReqScene.COMMON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$onlineLoadMoreInner$disposable$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
