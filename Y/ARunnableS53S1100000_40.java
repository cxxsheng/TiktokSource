package Y;

import X.C1282400jMp;
import X.C13ZI;
import X.C19889412l7;
import X.C20080313ao;
import X.C20154213mj;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.OfflineModeExperiment;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.player.sdk.api.OnPlayerPreparedListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.IBusinessPlayInterceptor;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ARunnableS53S1100000_40 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void run$11(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        SimRadar.lambda$eventScan$3(aRunnableS53S1100000_40.s0, (JSONObject) aRunnableS53S1100000_40.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        SimplifyPlayerImpl simplifyPlayerImpl = c13zi.LIZ;
        simplifyPlayerImpl.C.onCompleteLoaded(str, simplifyPlayerImpl.j);
    }

    public static final void run$4(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS53S1100000_40.l1;
        c13zi.LIZ.C.onPlayRelease(aRunnableS53S1100000_40.s0);
    }

    public static final void run$6(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        OnPlayerPreparedListener onPlayerPreparedListener = (OnPlayerPreparedListener) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        IBusinessPlayInterceptor iBusinessPlayInterceptor = SimplifyPlayerImpl.P0;
        if (onPlayerPreparedListener != null) {
            onPlayerPreparedListener.onPreparedReady(str);
        }
    }

    public static final void run$7(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        OnPreRenderListener onPreRenderListener = (OnPreRenderListener) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        if (onPreRenderListener != null) {
            onPreRenderListener.onPreRenderReady(str);
        }
    }

    public static final void run$9(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS53S1100000_40.l1;
        c13zi.LIZ.C.onPlayPause(aRunnableS53S1100000_40.s0);
    }

    public static final void run$0(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C19889412l7 c19889412l7 = (C19889412l7) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        c19889412l7.getClass();
        if (OfflineModeLiteExp.LIZ()) {
            OfflineModeCacheVideoManager.LIZ().LJJIIJZLJL(str, c19889412l7.LIZJ);
        }
    }

    public static final void run$1(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C19889412l7 c19889412l7 = (C19889412l7) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        c19889412l7.getClass();
        if (OfflineModeExperiment.LIZIZ()) {
            OfflineModeCacheVideoManager.LIZ().LJJIIJZLJL(str, c19889412l7.LIZJ);
        }
    }

    public static final void run$2(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        c13zi.getClass();
        if (!C20080313ao.LIZ(c13zi.LIZ.e)) {
            c13zi.LIZ.C.onPlayPrepared(str);
        }
    }

    public static final void run$5(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        c13zi.getClass();
        if (!C20080313ao.LIZ(c13zi.LIZ.e)) {
            c13zi.LIZ.C.onPlayPrepare(str);
        }
    }

    public static final void run$8(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        c13zi.LIZ.C.onPlayCompleted(str);
        SimplifyPlayerImpl simplifyPlayerImpl = c13zi.LIZ;
        simplifyPlayerImpl.C.onPlayCompleted(str, simplifyPlayerImpl.n);
    }

    public static final void run$10(ARunnableS53S1100000_40 aRunnableS53S1100000_40) {
        float fLIZJ;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        PowerFeedManager powerFeedManager = (PowerFeedManager) aRunnableS53S1100000_40.l1;
        String str = aRunnableS53S1100000_40.s0;
        if (powerFeedManager.f != null && str != null && str.equals(powerFeedManager.h)) {
            try {
                C20154213mj c20154213mj = powerFeedManager.i;
                InterfaceC1659530tB6 interfaceC1659530tB6 = powerFeedManager.f.a;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                    fLIZJ = iPlayerManagerLJIIJ.LIZJ();
                } else {
                    fLIZJ = 0.0f;
                }
                c20154213mj.LIZIZ = fLIZJ;
                powerFeedManager.r.run();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.fra2.pow3", "refvirat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (ABConfig.LIZJ()) {
            C1282400jMp.LIZ("update current video rate, aid:" + powerFeedManager.h + ", rate:" + powerFeedManager.i.LIZIZ);
        }
    }

    public ARunnableS53S1100000_40(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
