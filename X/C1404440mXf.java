package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0mXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1404440mXf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DataNodeMutationType.values().length];
        try {
            iArr[DataNodeMutationType.CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.f.dat.MomentFeedRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataNodeMutationType.REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom1.f.dat.MomentFeedRepository$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
