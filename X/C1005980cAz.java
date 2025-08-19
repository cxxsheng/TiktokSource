package X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;

/* renamed from: X.0cAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005980cAz {
    public boolean LIZ;

    public static boolean LIZ(Intent intent) {
        INearbyService iNearbyServiceLIZIZ;
        C0JXV c0jxvLLJILJIL;
        if (intent == null || (iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ()) == null || (c0jxvLLJILJIL = iNearbyServiceLIZIZ.LLJILJIL()) == null) {
            return false;
        }
        return c0jxvLLJILJIL.LIZIZ(intent);
    }

    public final boolean LIZIZ(Activity activity, Bitmap bitmap, Long l) {
        C0JXV c0jxvLLJILJIL;
        Pair<InterfaceC1178070geY, Boolean> pairLIZ;
        if (activity == null) {
            return false;
        }
        try {
            if (this.LIZ) {
                return false;
            }
            this.LIZ = true;
            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
            if (iNearbyServiceLIZIZ == null || (c0jxvLLJILJIL = iNearbyServiceLIZIZ.LLJILJIL()) == null || (pairLIZ = c0jxvLLJILJIL.LIZ(activity, bitmap, l)) == null) {
                return false;
            }
            InterfaceC1178070geY first = pairLIZ.getFirst();
            if (!pairLIZ.getSecond().booleanValue()) {
                EventBusWrapper.post(new C1002140c4n());
            }
            if (first == null) {
                return false;
            }
            return first.LIZIZ(activity, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sce.act.ta.life.LifeMallSceneBusiness", "isMallFinish", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return false;
        }
    }
}
