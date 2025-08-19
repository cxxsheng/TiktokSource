package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;

/* renamed from: X.0UIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774290UIu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KeyboardState.values().length];
        try {
            iArr[KeyboardState.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hub1.f.mob.MiddlePageC2CardViewDetectorV2$startMustDetect$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KeyboardState.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.hub1.f.mob.MiddlePageC2CardViewDetectorV2$startMustDetect$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
