package X;

import com.bytedance.android.livesdk.utils.animate.frame.FrameAnimatorSet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0m0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1383750m0I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FrameAnimatorSet.PlayMode.values().length];
        try {
            iArr[FrameAnimatorSet.PlayMode.Together.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.ani3.fra2.FrameAnimatorSet$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FrameAnimatorSet.PlayMode.Sequentially.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.ani3.fra2.FrameAnimatorSet$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
