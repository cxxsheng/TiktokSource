package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailAwemeSharedExtension;

/* renamed from: X.0ULb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774880ULb {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrendsDetailAwemeSharedExtension.Request.values().length];
        try {
            iArr[TrendsDetailAwemeSharedExtension.Request.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie5.TrendsDetailAwemeSharedExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailAwemeSharedExtension.Request.REFRESH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.vie5.TrendsDetailAwemeSharedExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailAwemeSharedExtension.Request.LOADMORE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.tre.vie5.TrendsDetailAwemeSharedExtension$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
