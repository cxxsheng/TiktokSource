package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;

/* renamed from: X.0Y0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C871400Y0h {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PopularRecommendEvent.values().length];
        try {
            iArr[PopularRecommendEvent.LYNX_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.NATIVE_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.CLICK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.RENDER_FIRST_FRAME.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.RESUME_PLAY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.PAUSE_PLAY.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.PLAY_COMPLETED.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.EXPAND_VIDEO.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopularRecommendEvent.SINGLE_COMMENT_CARD_CLICK.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.mod.PopularRecommendTriggerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
