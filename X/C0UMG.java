package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pizza_impl.data.InternalFetchType;

/* renamed from: X.0UMG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UMG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InternalFetchType.values().length];
        try {
            iArr[InternalFetchType.GET_COMPONENTS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.dat.InitCacheDataFromKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InternalFetchType.GET_COMPONENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.piz.dat.InitCacheDataFromKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InternalFetchType.GET_STRATEGIES.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.piz.dat.InitCacheDataFromKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
