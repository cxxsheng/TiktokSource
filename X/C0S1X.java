package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;

/* renamed from: X.0S1X, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0S1X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChooseCoverVideoPlayerController.InitFrom.values().length];
        try {
            iArr[ChooseCoverVideoPlayerController.InitFrom.COVER_GENERATOR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vec1.cro2.ChooseCoverVideoPlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChooseCoverVideoPlayerController.InitFrom.COVER_CHOOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.vec1.cro2.ChooseCoverVideoPlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
