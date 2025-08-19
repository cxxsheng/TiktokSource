package X;

import android.os.Handler;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import com.ss.android.ugc.campaign.coin.awardpendant.timer.BigAwardTimerSecondTick;
import com.ss.android.ugc.campaign.coin.awardpendant.view.BigAwardPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* renamed from: X.0fHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1125630fHy implements Runnable {
    public static final RunnableC1125630fHy a = new RunnableC1125630fHy();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Disposable disposable;
        ViewGroup viewGroup;
        BigAwardTaskManger.LIZ.getClass();
        C1125560fHr c1125560fHrLJI = BigAwardTaskManger.LJI();
        c1125560fHrLJI.getClass();
        try {
            BigAwardPendantView bigAwardPendantView = c1125560fHrLJI.LIZIZ;
            if (bigAwardPendantView != null) {
                bigAwardPendantView.LJIL();
                ViewParent parent = bigAwardPendantView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bigAwardPendantView);
                }
            }
            c1125560fHrLJI.LIZIZ = null;
            c1125560fHrLJI.LIZJ = false;
            c1125560fHrLJI.LJII.onNext(new Pair<>(null, ""));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.se.tas11", "clealv", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearAllView ");
            sb.append(th);
            campaignLogger.e("TaskViewManager", StringBuilderCache.release(sb));
        }
        BigAwardTaskManger.LIZ.getClass();
        BigAwardTimerSecondTick bigAwardTimerSecondTickLJ = BigAwardTaskManger.LJ();
        bigAwardTimerSecondTickLJ.getClass();
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopTimer ");
        if (bigAwardTimerSecondTickLJ.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        campaignLogger2.i("BigAwardTimerSecondTick", StringBuilderCache.release(sb2));
        Disposable disposable2 = bigAwardTimerSecondTickLJ.LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = bigAwardTimerSecondTickLJ.LIZ) != null) {
            disposable.dispose();
        }
        bigAwardTimerSecondTickLJ.LIZ = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) BigAwardTaskManger.LJII.getValue(), null);
        QmiHandler.removeCallbacksAndMessages2((Handler) BigAwardTaskManger.LJIIIIZZ.getValue(), null);
        BigAwardTaskManger.LIZJ();
        BigAwardTaskManger.LIZIZ = false;
        BigAwardTaskManger.LIZJ = false;
    }
}
