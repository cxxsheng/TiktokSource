package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;

/* renamed from: X.1DNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2258981DNd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChooseMusicDataModel.CurMusicFrom.values().length];
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Recommend.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Collection.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Search.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Local.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseMusicDataModel.CurMusicFrom.Selected.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.cho.discoverynew.NewMusicDiscoveryFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
