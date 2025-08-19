package X;

import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ndc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1446570ndc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreInitState.values().length];
        try {
            iArr[PreInitState.COMPLETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.vie1.PreInitFragmentContext$runWithRoomCreateInfoReady$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreInitState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.vie1.PreInitFragmentContext$runWithRoomCreateInfoReady$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
