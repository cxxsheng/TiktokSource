package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLoadingType;

/* renamed from: X.09JL, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09JL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QLoadingType.values().length];
        try {
            iArr[QLoadingType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.dat3.LandscapeDataCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QLoadingType.LOAD_LATEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon.lan.hom.dat3.LandscapeDataCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QLoadingType.LOAD_MORE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lon.lan.hom.dat3.LandscapeDataCenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
