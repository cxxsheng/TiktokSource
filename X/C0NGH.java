package X;

import O.O;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;

/* renamed from: X.0NGH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGH {
    public static final C0NGH LIZ = new C0NGH();

    public static void LIZ() {
        try {
            int i = C198400ip.LIZ;
            if (i == 1) {
                Completable.fromAction(C0NGI.a).subscribeOn(Schedulers.io()).subscribe();
                return;
            }
            LegouExperimentServiceDefault.LJIJJ().LJI();
            if (i == 0) {
                LiveOuterService.LLLLLLIL().getLive().liveGeckoRegister();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.ent72", "tract2gec", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C0NFS.LIZIZ, O.C("try active gecko failed, catch exception is ", th.getMessage()));
        }
    }
}
