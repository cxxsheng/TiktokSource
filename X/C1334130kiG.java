package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailNetworkState;

/* renamed from: X.0kiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1334130kiG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrendsDetailNetworkState.values().length];
        try {
            iArr[TrendsDetailNetworkState.Loading.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie5.TrendsDetailAwemeSharedExtension$onInit$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailNetworkState.Error.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tre.vie5.TrendsDetailAwemeSharedExtension$onInit$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrendsDetailNetworkState.NoMore.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.tre.vie5.TrendsDetailAwemeSharedExtension$onInit$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
