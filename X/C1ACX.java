package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.NearbyUgcDetailBizType;

/* renamed from: X.1ACX, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1ACX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyUgcDetailBizType.values().length];
        try {
            iArr[NearbyUgcDetailBizType.UGC_HOT_RANK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.ui.NearbyUgcDetailLayerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyUgcDetailBizType.UGC_HOT_DEPLOY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.ugcfeed.ui.NearbyUgcDetailLayerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
