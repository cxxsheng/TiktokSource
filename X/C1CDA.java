package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.excitingvideo.BannerAdView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CDA, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CDA<BannerView extends View> {
    public final InterfaceC2230921CDf LIZ;
    public GameAdModel LIZIZ;
    public BannerAdView LIZJ;
    public TransmitHandler LIZLLL;
    public boolean LJ;

    public abstract void LIZ();

    public abstract void LIZJ(GameAdModel gameAdModel);

    public abstract void LJ();

    public abstract void LJI(GameAdModel gameAdModel);

    public final BdpAppContext LIZIZ() {
        return ((C1CD2) this.LIZ).LIZLLL();
    }

    public final void LJFF() {
        BannerAdView bannerAdView;
        TransmitHandler transmitHandler = this.LIZLLL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        GameAdModel gameAdModel = this.LIZIZ;
        if (gameAdModel == null || gameAdModel.adIntervals <= 0 || (bannerAdView = this.LIZJ) == null || bannerAdView.getVisibility() != 0 || !this.LJ) {
            return;
        }
        int i = this.LIZIZ.adIntervals;
        if (i < 30) {
            i = 30;
        }
        final long j = i * 1000;
        if (this.LIZLLL == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "GameBannerAd_startTimerIfNecessary_mHandler");
            this.LIZLLL = transmitHandler2;
        }
        this.LIZLLL.postDelayed(new Runnable() { // from class: X.1CDP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJ();
                TransmitHandler transmitHandler3 = this.b.LIZLLL;
                if (transmitHandler3 != null) {
                    transmitHandler3.postDelayed(this, j);
                }
            }
        }, j);
    }

    public C1CDA(C1CDB c1cdb) {
        this.LIZ = c1cdb;
    }

    public final void LIZLLL(boolean z) {
        BannerAdView bannerAdView = this.LIZJ;
        if (bannerAdView == null) {
            return;
        }
        ViewParent parent = bannerAdView.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.LIZJ);
        }
        if (z) {
            InterfaceC2230921CDf interfaceC2230921CDf = this.LIZ;
            GameAdModel gameAdModel = this.LIZIZ;
            C1CDB c1cdb = (C1CDB) interfaceC2230921CDf;
            if (gameAdModel != null) {
                c1cdb.d.remove(gameAdModel.adUnitId);
            } else {
                c1cdb.getClass();
            }
        }
    }
}
