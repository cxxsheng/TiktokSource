package Y;

import X.C2317371Fga;
import X.C2319431Fju;
import X.C2319461Fjx;
import X.InterfaceC1690550tz8;
import X.InterfaceC2319481Fjz;
import X.RunnableC2319451Fjw;
import Y.ARunnableS171S0000000_50;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.plugin.mira.MomentListenerHelper$4;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes47.dex */
public class ACallableS229S0000000_50 implements Callable {
    public final int $t;

    public static final Object call$0(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        return TTLiveSDKContext.lambda$semisugar$$init$$0();
    }

    public static final Object call$1(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        return TTLiveSDKContext.lambda$semisugar$$init$$1();
    }

    public static final Object call$2(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        return TTLiveSDKContext.lambda$semisugar$$init$$2();
    }

    public static final Object call$3(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        return Live.lambda$postOnBootFinish$2();
    }

    public static final Object call$4(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        return Live.lambda$postDelayInit$1();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public ACallableS229S0000000_50(int i) {
        this.$t = i;
    }

    public static final Object call$5(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        C2317371Fga.LIZLLL(true);
        return null;
    }

    public static final Object call$6(ACallableS229S0000000_50 aCallableS229S0000000_50) {
        if (C2319431Fju.LJI == null) {
            synchronized (C2319431Fju.class) {
                if (C2319431Fju.LJI == null) {
                    C2319431Fju.LJI = new C2319431Fju();
                }
            }
        }
        final C2319431Fju c2319431Fju = C2319431Fju.LJI;
        if (!c2319431Fju.LIZJ) {
            c2319431Fju.LIZJ = true;
            if (C2319461Fjx.LIZ().LIZLLL) {
                RunnableC2319451Fjw runnableC2319451Fjw = c2319431Fju.LIZIZ;
                if (runnableC2319451Fjw != null) {
                    QmiHandler.removeCallbacks2(c2319431Fju.LIZ, runnableC2319451Fjw);
                }
                RunnableC2319451Fjw runnableC2319451Fjw2 = new RunnableC2319451Fjw(c2319431Fju);
                c2319431Fju.LIZIZ = runnableC2319451Fjw2;
                c2319431Fju.LIZ.postDelayed(runnableC2319451Fjw2, 1800000L);
            }
            C2319461Fjx c2319461FjxLIZ = C2319461Fjx.LIZ();
            ((ArrayList) c2319461FjxLIZ.LIZJ).add(new InterfaceC2319481Fjz() { // from class: X.1Fjv
                public final ARunnableS171S0000000_50 LIZ = new ARunnableS171S0000000_50(12);

                @Override // X.InterfaceC2319481Fjz
                public final void LIZJ() {
                    Schedulers.io().scheduleDirect(this.LIZ);
                }

                @Override // X.InterfaceC2319481Fjz
                public final void LIZIZ() {
                    C2319431Fju c2319431Fju2 = c2319431Fju;
                    RunnableC2319451Fjw runnableC2319451Fjw3 = c2319431Fju2.LIZIZ;
                    if (runnableC2319451Fjw3 != null) {
                        QmiHandler.removeCallbacks2(c2319431Fju2.LIZ, runnableC2319451Fjw3);
                    }
                    RunnableC2319451Fjw runnableC2319451Fjw4 = new RunnableC2319451Fjw(c2319431Fju2);
                    c2319431Fju2.LIZIZ = runnableC2319451Fjw4;
                    c2319431Fju2.LIZ.postDelayed(runnableC2319451Fjw4, 1800000L);
                }

                @Override // X.InterfaceC2319481Fjz
                public final void LIZ() {
                    if (c2319431Fju.LJ) {
                        C2319721FkN.LJI("trigger fetch plugin configs in idle for app is foreground now (Polling every 30 minutes)", true);
                        c2319431Fju.getClass();
                        Lego.Transaction transaction = Lego.INSTANCE.transaction();
                        transaction.add((LegoTask) new MomentListenerHelper$4());
                        transaction.commit();
                        c2319431Fju.LJ = false;
                    }
                }
            });
            final ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
            iCommonFeedServiceLJJJ.LJIL(new InterfaceC1690550tz8() { // from class: X.1Fjt
                @Override // X.InterfaceC1690550tz8
                public final void LIZ(int i) {
                    C2319721FkN.LJI("onFeedSlideSelected is invoked | mFeedSlideListener: " + c2319431Fju.LJFF, true);
                    InterfaceC1690550tz8 interfaceC1690550tz8 = c2319431Fju.LJFF;
                    if (interfaceC1690550tz8 != null) {
                        interfaceC1690550tz8.LIZ(i);
                    }
                    C2319431Fju c2319431Fju2 = c2319431Fju;
                    c2319431Fju2.LIZLLL = true;
                    c2319431Fju2.LJFF = null;
                    iCommonFeedServiceLJJJ.LJFF(this);
                }
            });
            return null;
        }
        return null;
    }
}
