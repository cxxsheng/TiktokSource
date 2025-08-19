package Y;

import X.C1341770kua;
import X.C1341780kub;
import X.C410130Fvs;
import X.C410140Fvt;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.favorites.api.UserFavoritesApi;
import java.util.concurrent.Callable;

/* loaded from: classes22.dex */
public class ACallableS11S0102000_28 implements Callable {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS11S0102000_28 aCallableS11S0102000_28) throws Exception {
        Task<C410140Fvt> taskFetchCollectChallengeList = UserFavoritesApi.LIZ.fetchCollectChallengeList(((C410130Fvs) aCallableS11S0102000_28.l0).getmUid(), ((C410130Fvs) aCallableS11S0102000_28.l0).getmSecUid(), aCallableS11S0102000_28.i1, aCallableS11S0102000_28.i2);
        try {
            taskFetchCollectChallengeList.waitForCompletion();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.api.use9", "fetcol6cha4li", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (taskFetchCollectChallengeList.isFaulted()) {
            try {
                throw taskFetchCollectChallengeList.getError();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fav1.api.use9", "fetcol6cha4li", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return taskFetchCollectChallengeList.getResult();
    }

    public static final Object call$1(ACallableS11S0102000_28 aCallableS11S0102000_28) throws Exception {
        C1341770kua c1341770kua = (C1341770kua) aCallableS11S0102000_28.l0;
        int i = aCallableS11S0102000_28.i1;
        int i2 = aCallableS11S0102000_28.i2;
        Task<C1341780kub> taskFetchStickerList = UserFavoritesApi.LIZ.fetchStickerList(c1341770kua.getmUid(), c1341770kua.getmSecUid(), i, i2);
        try {
            taskFetchStickerList.waitForCompletion();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.api.use9", "fetstili", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (taskFetchStickerList.isFaulted()) {
            try {
                throw taskFetchStickerList.getError();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fav1.api.use9", "fetstili", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return taskFetchStickerList.getResult();
    }

    public ACallableS11S0102000_28(Object obj, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
