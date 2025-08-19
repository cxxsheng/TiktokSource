package X;

import Y.ACallableS414S0100000_27;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt;
import com.ss.android.ugc.aweme.familiar.multitab.service.FamiliarTabServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotFeedDataMonitor;
import com.ss.android.ugc.aweme.launch.ColdCacheLaunchHelper;
import com.ss.android.ugc.aweme.launch.DelayWorkManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.0iJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241700iJB implements InterfaceC1241480iIp<FeedItemList>, InterfaceC1020540cYT {
    public static volatile int LJ = -1;
    public FeedItemList LIZ;
    public volatile Task LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    @Override // X.InterfaceC1020540cYT
    public final boolean isReady() {
        if (this.LIZIZ != null && this.LIZIZ.isCompleted()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1241480iIp
    public final void reset() {
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZLLL = false;
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1241480iIp
    public final void LIZ() {
        this.LIZLLL = true;
        if (C1238790iEU.LIZ()) {
            DelayWorkManager.GroupWork groupWorkLJFF = ColdCacheLaunchHelper.LIZIZ().LJFF("feed_preload");
            if (groupWorkLJFF != null) {
                ColdCacheLaunchHelper.LIZIZ().LIZ(groupWorkLJFF);
            }
            C1238790iEU.LIZLLL();
        }
    }

    @Override // X.InterfaceC1241480iIp
    public final void preload() {
        if (!this.LIZJ) {
            synchronized (this) {
                if (!this.LIZJ) {
                    this.LIZJ = true;
                    LIZLLL();
                }
            }
        }
    }

    public static int LIZJ() {
        if (LJ != -1) {
            return LJ;
        }
        synchronized (C1241700iJB.class) {
            int i = 0;
            if (NewUserNoDidFeedServerLaunchOpt.LIZ() > 1) {
                return 17;
            }
            if (LJ != -1) {
                return LJ;
            }
            if (C388801Wh.LIZ()) {
                i = 4;
            }
            LJ = i;
            return LJ;
        }
    }

    public final void LIZLLL() {
        if (C238100pE.LIZ) {
            final C1241720iJD<Double> c1241720iJD = new C1241720iJD<>(Double.valueOf(0.0d));
            final C1241720iJD<String> c1241720iJD2 = new C1241720iJD<>("");
            final C1241720iJD<Integer> c1241720iJD3 = new C1241720iJD<>(0);
            final C1241720iJD<Integer> c1241720iJD4 = new C1241720iJD<>(0);
            C1241710iJC.LJFF = Task.call(new Callable() { // from class: X.0iJE
                /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Double] */
                /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Integer] */
                /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1241720iJD<Double> c1241720iJD5 = c1241720iJD;
                    ?? ValueOf = Double.valueOf(AudioUtils.getVolume());
                    c1241720iJD5.LIZIZ = true;
                    c1241720iJD5.LIZJ = ValueOf;
                    C1241720iJD<String> c1241720iJD6 = c1241720iJD2;
                    ?? LIZ = C1316170kFI.LIZ();
                    c1241720iJD6.LIZIZ = true;
                    c1241720iJD6.LIZJ = LIZ;
                    C1241720iJD<Integer> c1241720iJD7 = c1241720iJD3;
                    ?? ValueOf2 = Integer.valueOf(C1225390hss.LIZLLL());
                    c1241720iJD7.LIZIZ = true;
                    c1241720iJD7.LIZJ = ValueOf2;
                    C1241720iJD<Integer> c1241720iJD8 = c1241720iJD4;
                    ?? ValueOf3 = Integer.valueOf(C1225390hss.LIZJ());
                    c1241720iJD8.LIZIZ = true;
                    c1241720iJD8.LIZJ = ValueOf3;
                    return Boolean.TRUE;
                }
            }, ThreadPoolHelper.getIOExecutor());
            C1241710iJC.LIZIZ = c1241720iJD;
            C1241710iJC.LIZJ = c1241720iJD2;
            C1241710iJC.LIZLLL = c1241720iJD3;
            C1241710iJC.LJ = c1241720iJD4;
        }
        this.LIZIZ = Task.call(new ACallableS414S0100000_27(this, 43), ThreadPoolHelper.getIOExecutor());
    }

    @Override // X.InterfaceC1241480iIp
    public final FeedItemList getData() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            this.LIZIZ = null;
            this.LIZ = null;
        } else {
            FeedItemList feedItemList = this.LIZ;
            if (feedItemList != null) {
                List<Aweme> items = feedItemList.getItems();
                FamiliarTabServiceImpl.LIZ().repetitionService().LJIJ(items);
                feedItemList.setItems(items);
                this.LIZIZ = null;
                this.LIZ = null;
                return feedItemList;
            }
            if (this.LIZIZ != null) {
                if (!this.LIZIZ.isCompleted()) {
                    try {
                        this.LIZIZ.waitForCompletion();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre1.ope45", "gd", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                try {
                    if (this.LIZIZ.isFaulted()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(this.LIZIZ.getError());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre1.ope45", "gd", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                FeedItemList feedItemList2 = this.LIZ;
                this.LIZIZ = null;
                this.LIZ = null;
                C1267060iy5.LIZIZ("OpenFeedApiCommandV2 handle feed data");
                boolean z = true;
                if (LIZJ() != 1) {
                    z = false;
                }
                SnapShotFeedDataMonitor.LIZ(feedItemList2, "network", z);
                return feedItemList2;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1241480iIp
    public final void LIZIZ(FeedItemList feedItemList) {
        reset();
        this.LIZJ = true;
        this.LIZ = feedItemList;
    }
}
