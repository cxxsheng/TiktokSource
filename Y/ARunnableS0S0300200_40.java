package Y;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyAsyncPlayer;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;

/* loaded from: classes36.dex */
public class ARunnableS0S0300200_40 implements Runnable {
    public final int $t;
    public long j3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS0S0300200_40 aRunnableS0S0300200_40) {
        SimplifyPlayerImpl simplifyPlayerImpl = (SimplifyPlayerImpl) aRunnableS0S0300200_40.l0;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS0S0300200_40.l1;
        long j = aRunnableS0S0300200_40.j3;
        long j2 = aRunnableS0S0300200_40.j4;
        PrepareData prepareData = (PrepareData) aRunnableS0S0300200_40.l2;
        IBusinessPlayInterceptor iBusinessPlayInterceptor = SimplifyPlayerImpl.P0;
        simplifyPlayerImpl.getClass();
        playerEvent.LIZLLL = j;
        playerEvent.LJFF = j;
        playerEvent.LJ = j2;
        playerEvent.LJIIJ = 3;
        playerEvent.LJI = prepareData.LJLLLLLL;
        playerEvent.LJIILJJIL = prepareData.LLF;
        playerEvent.LJIIIIZZ = prepareData.LJJJJ;
        simplifyPlayerImpl.C.onPreparePlay(prepareData.LJI);
        simplifyPlayerImpl.C.onPreparePlay(prepareData.LJI, playerEvent);
    }

    public static final void run$1(ARunnableS0S0300200_40 aRunnableS0S0300200_40) {
        SimplifyAsyncPlayer simplifyAsyncPlayer = (SimplifyAsyncPlayer) aRunnableS0S0300200_40.l0;
        PrepareData prepareData = (PrepareData) aRunnableS0S0300200_40.l1;
        PlayerEvent playerEvent = (PlayerEvent) aRunnableS0S0300200_40.l2;
        long j = aRunnableS0S0300200_40.j3;
        long j2 = aRunnableS0S0300200_40.j4;
        if (simplifyAsyncPlayer.b != null && prepareData != null) {
            playerEvent.LIZLLL = j;
            playerEvent.LJFF = j;
            playerEvent.LJ = j2;
            playerEvent.LJIIJ = 3;
            playerEvent.LJI = prepareData.LJLLLLLL;
            playerEvent.LJIILJJIL = prepareData.LLF;
            playerEvent.LJIIIIZZ = prepareData.LJJJJ;
            IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
            if (iEventBusinessParamsSupplier != null) {
                playerEvent.LIZIZ(iEventBusinessParamsSupplier.getVideoPlayRequestInfo(prepareData.LJI, prepareData.LJZL.LJII));
            }
            try {
                simplifyAsyncPlayer.b.onPreparePlay(prepareData.LJI);
                simplifyAsyncPlayer.b.onPreparePlay(prepareData.LJI, playerEvent);
            } catch (AbstractMethodError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.sim34", "lam135", "java/lang/AbstractMethodError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public ARunnableS0S0300200_40(Object obj, Object obj2, Object obj3, long j, long j2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.j3 = j;
        this.j4 = j2;
    }
}
