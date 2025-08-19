package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.operation.business.SideBarOfflineBizType;

/* renamed from: X.08uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2308408uN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SideBarOfflineBizType.values().length];
        try {
            iArr[SideBarOfflineBizType.ENTRANCE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.ope3.bu.lot.si.HomeSideBarOfflineServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SideBarOfflineBizType.LOTTIE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.ope3.bu.lot.si.HomeSideBarOfflineServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
