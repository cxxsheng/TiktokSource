package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;

/* renamed from: X.1CCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public /* synthetic */ class C2230711CCk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbsSidebarRevisitService.AdType.values().length];
        try {
            iArr[AbsSidebarRevisitService.AdType.BANNER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.rou.SidebarRevisitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsSidebarRevisitService.AdType.INTERSTITIAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.rou.SidebarRevisitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsSidebarRevisitService.AdType.INSPIRE_VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.rou.SidebarRevisitServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
