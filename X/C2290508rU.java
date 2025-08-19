package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;

/* renamed from: X.08rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public /* synthetic */ class C2290508rU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DPlayerState.values().length];
        try {
            iArr[DPlayerState.STATE_PLAYING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.opr.OLandscapePlayPausePresenter$init$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DPlayerState.STATE_BUFFERING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon.lan.hom.new5.opr.OLandscapePlayPausePresenter$init$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DPlayerState.STATE_PREPARE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lon.lan.hom.new5.opr.OLandscapePlayPausePresenter$init$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DPlayerState.STATE_PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lon.lan.hom.new5.opr.OLandscapePlayPausePresenter$init$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
