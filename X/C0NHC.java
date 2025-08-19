package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.PlayerState;

/* renamed from: X.0NHC, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NHC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayerState.values().length];
        try {
            iArr[PlayerState.STOPPED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.sim16.PlayerStopReleaseHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
