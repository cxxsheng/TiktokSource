package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;

/* renamed from: X.0Y5B, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0Y5B {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DPlayerState.values().length];
        try {
            iArr[DPlayerState.STATE_PLAYING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.con7.ControlWeakenPresenter$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DPlayerState.STATE_PAUSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.car.pla5.con7.ControlWeakenPresenter$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
