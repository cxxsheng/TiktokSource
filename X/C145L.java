package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdPlayState;

/* renamed from: X.145L, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C145L {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AdPlayState.values().length];
        try {
            iArr[AdPlayState.PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdPlayState.PLAY_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdPlayState.PLAY_OVER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdPlayState.PLAY_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdPlayState.PLAY_CONTINUE.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdPlayState.PLAY_BREAK.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AdPlayState.NOT_INIT.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.lon.lan.hom.new5.opr.LandscapeMLVideoMidAdsCardPresenter$initAdPlayStateObserver$observer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
