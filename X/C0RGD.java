package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.choosemusic.play.PlayState;

/* renamed from: X.0RGD, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RGD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayState.values().length];
        try {
            iArr[PlayState.PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.cho.rec2.RecommendMusicComponent$onCreate$9$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.cho.rec2.RecommendMusicComponent$onCreate$9$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayState.LOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.rec1.cho.rec2.RecommendMusicComponent$onCreate$9$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
