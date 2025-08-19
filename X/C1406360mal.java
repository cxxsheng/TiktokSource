package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;

/* renamed from: X.0mal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1406360mal {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentPageStage.values().length];
        try {
            iArr[MomentPageStage.CONSUME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.NowCameraShootView$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentPageStage.NOTES_PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.all1.t.now.cam1.sho34.NowCameraShootView$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentPageStage.SHOOT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.all1.t.now.cam1.sho34.NowCameraShootView$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
