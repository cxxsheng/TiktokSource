package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FeatureWedgeType;

/* renamed from: X.03S0, reason: invalid class name */
/* loaded from: classes12.dex */
public /* synthetic */ class C03S0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeatureWedgeType.values().length];
        try {
            iArr[FeatureWedgeType.QUERY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.ne.BaseFreeRideApiSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeatureWedgeType.POST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.ne.BaseFreeRideApiSelector$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
