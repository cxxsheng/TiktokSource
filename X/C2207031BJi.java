package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceByPinchExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.local_test.LocalTest;

/* renamed from: X.1BJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207031BJi {
    public static boolean LIZ() {
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext()) || !FeedPinchService.INSTANCE.isVideoPinchExperimentOn()) {
            return false;
        }
        C2EntranceByPinchExp.LIZ.getClass();
        if (!C2EntranceByPinchExp.LIZLLL) {
            return false;
        }
        Keva keva = ViewOnTouchListenerC1079040e4p.f2926m;
        if (keva.getBoolean("key_pinch_guide_shown", false) || keva.getBoolean("key_has_enter_by_pinch", false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        if (LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext()) || !FeedPinchService.INSTANCE.isVideoPinchExperimentOn()) {
            return false;
        }
        C2EntranceByPinchExp.LIZ.getClass();
        if (!C2EntranceByPinchExp.LIZLLL || ViewOnTouchListenerC1079040e4p.f2926m.getBoolean("key_quit_guide_shown", false)) {
            return false;
        }
        return true;
    }
}
