package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo;

/* renamed from: X.0UO7, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UO7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NewMusicDiscoveryRepo.LoadStatus.values().length];
        try {
            iArr[NewMusicDiscoveryRepo.LoadStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NewMusicDiscoveryRepo.LoadStatus.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NewMusicDiscoveryRepo.LoadStatus.FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
