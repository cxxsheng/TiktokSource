package X;

import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerSessionThreadPriorityConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.SoundError;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.13Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20072813Zb {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public final InterfaceC20110413ff LIZLLL;
    public final HandlerC20072913Zc LJ;
    public final ISimplifyPlayer LJFF;
    public final C20073113Ze LJI;
    public PrepareData LJII;
    public PrepareData LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public OnUIPlayListener LJIIJJI;
    public OnUIPlayListener LJIIL;
    public volatile int LJIILIIL;
    public volatile boolean LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public final AtomicInteger LJIJI;
    public InterfaceC20099213dr LJIJJ;
    public IPlayInfoCallback LJIJJLI;

    public boolean LJI() {
        return this instanceof C20109213fT;
    }

    public final boolean LJII() {
        return this.LJFF.isLoading();
    }

    public final boolean LJIIIIZZ() {
        return this.LJFF.LIZLLL();
    }

    public void LJIIJJI() {
        this.LJ.sendEmptyMessage(16);
    }

    public void LJIILIIL() {
        LJIILJJIL(false);
    }

    public final void LJIILL() {
        LJJI();
        LJJIFFI();
        this.LJ.sendEmptyMessage(17);
    }

    public void LJIIZILJ() {
        this.LJ.obtainMessage(4).sendToTarget();
    }

    public void LJIIJ() {
        if (PlayerSettingCenter.getADD_LOG_WHEN_VIDEO_STOP()) {
            PlayerLog.LIZJ(Log.getStackTraceString(new Throwable()));
        }
        this.LJ.sendEmptyMessage(5);
    }

    public void LJJI() {
        if (PlayerSettingCenter.getADD_LOG_WHEN_VIDEO_STOP()) {
            PlayerLog.LIZJ(Log.getStackTraceString(new Throwable()));
        }
        this.LJIIIIZZ = null;
        this.LJ.sendEmptyMessage(6);
    }

    public final void LJJIFFI() {
        if (PlayerSettingCenter.isEnablePlayerProgressByCallback().booleanValue()) {
            LIZIZ(null, C20070913Yi.d);
            return;
        }
        HandlerC20072913Zc handlerC20072913Zc = this.LJ;
        handlerC20072913Zc.getClass();
        QmiHandler.removeMessages2(handlerC20072913Zc, 12);
    }

    public void LJIILLIIL() {
        Message messageObtainMessage = this.LJ.obtainMessage(17);
        if (1 == PlayerSettingCenter.INSTANCE.getPLAYER_SET_ENABLE_THREAD_PRIORIT()) {
            messageObtainMessage.obj = Boolean.TRUE;
        }
        LIZ(4);
        LJJI();
        LJJIFFI();
        messageObtainMessage.sendToTarget();
    }

    public String toString() {
        return String.format("PlaySession{this=%s, key=%s, mIsReleasing=%s, mIsReleased=%s}", super.toString(), this.LIZ, Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ));
    }

    public final long LIZJ(String str) {
        return this.LJFF.getDuration(str);
    }

    public final String LJ(String str) {
        return this.LJFF.LJJJJJL(str);
    }

    public final boolean LJIIIZ(String str) {
        return this.LJFF.LJIILIIL(str);
    }

    public final void LJIJJ(IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        this.LJFF.LJIIJJI(iPrePrepareEventTimeListener);
    }

    public final IPlayer.VideoInfo LJFF(String str) {
        ISimplifyPlayer iSimplifyPlayer = this.LJFF;
        if (iSimplifyPlayer != null) {
            return iSimplifyPlayer.LJIIIIZZ(str);
        }
        return null;
    }

    public void LJIJ(String str) {
        this.LJ.obtainMessage(4, str).sendToTarget();
    }

    public final void LJIJI(OnUIPlayListener onUIPlayListener) {
        if (onUIPlayListener == null) {
            onUIPlayListener = OnUIPlayListener.Empty;
        }
        this.LJIIJJI = onUIPlayListener;
        this.LJFF.setOnUIPlayListener(onUIPlayListener);
    }

    public final void LJIJJLI(InterfaceC20099213dr interfaceC20099213dr) {
        this.LJIJJ = interfaceC20099213dr;
        ISimplifyPlayer iSimplifyPlayer = this.LJFF;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.LJJJJJ(interfaceC20099213dr);
        }
    }

    public final void LJIL(Surface surface) {
        if (PlayerSettingCenter.INSTANCE.getPLAYER_SET_SURFACE_BY_MSG()) {
            this.LJ.obtainMessage(21, surface).sendToTarget();
        } else {
            this.LJFF.setSurface(surface);
        }
    }

    public final void LJJII(PrepareData prepareData) {
        PrepareData prepareData2 = this.LJII;
        if (prepareData2 != null && prepareData != null && TextUtils.equals(prepareData2.LJI, prepareData.LJI) && TextUtils.equals(prepareData2.LJJJLIIL, "snapshot")) {
            prepareData.LJJJLIIL = "snapshot";
        }
        this.LJII = prepareData;
    }

    public final void LIZ(int i) throws SecurityException, IllegalArgumentException {
        InterfaceC20110413ff interfaceC20110413ff;
        int i2;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (1 == playerSettingCenter.getPLAYER_SET_ENABLE_SESSION_THREAD_PRIORIT() && (interfaceC20110413ff = this.LIZLLL) != null && interfaceC20110413ff.LIZIZ() != null && this.LIZLLL.LIZIZ() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            PlayerSessionThreadPriorityConfig player_session_thread_priority_config = playerSettingCenter.getPLAYER_SESSION_THREAD_PRIORITY_CONFIG();
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            i2 = 0;
                        } else {
                            i2 = player_session_thread_priority_config.recycleStory;
                        }
                    } else {
                        i2 = player_session_thread_priority_config.releaseStory;
                    }
                } else {
                    i2 = player_session_thread_priority_config.preprepareStory;
                }
            } else {
                i2 = player_session_thread_priority_config.prepareStory;
            }
            int threadId = this.LIZLLL.getThreadId();
            if (threadId > 0) {
                try {
                    Process.setThreadPriority(threadId, i2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.v3.pla68", "adjplathpri2", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LJIILJJIL(boolean z) {
        if (PlayerSettingCenter.getADD_LOG_WHEN_VIDEO_STOP()) {
            PlayerLog.LIZJ(Log.getStackTraceString(new Throwable()));
        }
        this.LJIIIIZZ = null;
        Message messageObtainMessage = this.LJ.obtainMessage(7);
        if (!z || !PlayerSettingCenter.INSTANCE.getPLAYER_URGENT_RELEASE_ENABLE().booleanValue()) {
            if (1 == PlayerSettingCenter.INSTANCE.getPLAYER_SET_ENABLE_THREAD_PRIORIT()) {
                messageObtainMessage.obj = Boolean.TRUE;
            }
            LIZ(3);
        }
        this.LJFF.LJJIIZI(true);
        QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
        SimRadar.keyScan(this.LJ, "removeCallbacksAndMessages(null)", new Object[0]);
        messageObtainMessage.sendToTarget();
        this.LJIIIZ = true;
    }

    public void LJIIL(PrepareData prepareData) {
        final boolean z;
        boolean z2;
        boolean z3;
        String strategyTokens;
        boolean z4;
        SimPlayOption simPlayOption;
        C1698560uC3 c1698560uC3;
        String string;
        PrepareData prepareData2 = this.LJII;
        if (prepareData2 != null && prepareData2.LJIJ && prepareData != null && !prepareData.LJIJ && TextUtils.equals(prepareData.LJI, prepareData2.LJI)) {
            prepareData.LJLJJL = this.LJII.LJLJJL;
            z = true;
        } else {
            z = false;
        }
        LJJII(prepareData);
        if (prepareData == null) {
            z2 = false;
        } else {
            z2 = prepareData.LJLLLLLL;
        }
        this.LIZJ = z2;
        if (prepareData != null) {
            this.LIZ = prepareData.LJI;
            this.LIZIZ = prepareData.LJJ;
            this.LJIJ = prepareData.LJJJIL;
            if (!this.LJIIZILJ || !this.LJII.LJIIJJI) {
                this.LJIILIIL = this.LJII.LJIIJ;
                PrepareData prepareData3 = this.LJII;
                this.LJIILL = prepareData3.LJJJJZ;
                this.LJIILLIIL = prepareData3.LJJJJZI;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare: ");
        if (this.LJII == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append("  ");
        sb.append(this.LJIIIZ);
        sb.append(" ");
        sb.append(this.LJIIJ);
        StringBuilderCache.release(sb);
        PrepareData prepareData4 = this.LJII;
        if (prepareData4 != null) {
            if (!this.LJIIIZ && !this.LJIIJ) {
                if (prepareData4.LJIJ && prepareData4.LJLLI) {
                    LIZ(2);
                } else {
                    LIZ(1);
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                MetaInfo metaInfo = this.LJII.LJIIZILJ;
                if (metaInfo == null) {
                    strategyTokens = null;
                } else {
                    strategyTokens = metaInfo.getStrategyTokens();
                }
                InterfaceC20099213dr interfaceC20099213dr = this.LJIJJ;
                String str = this.LIZ;
                if (interfaceC20099213dr != null && !TextUtils.isEmpty(str) && jElapsedRealtime > 0) {
                    ((C20080113am) interfaceC20099213dr).LIZ(2, jElapsedRealtime, str);
                }
                PrepareData prepareData5 = this.LJII;
                String str2 = prepareData5.LJI;
                if (TextUtils.equals("snapshot", prepareData5.LJJJLIIL) && TextUtils.equals(str2, prepareData5.LJI) && Boolean.TRUE.equals(this.LJFF.execCommand(new C20072213Yv(this.LJII.LJI)))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                PrepareData prepareData6 = this.LJII;
                if (prepareData6.LJJIIJ && !C20080313ao.LIZ(prepareData6) && !z4) {
                    final PlayerEvent playerEvent = new PlayerEvent(this.LIZ);
                    playerEvent.LJII = this.LJFF.isMute();
                    if (!TextUtils.isEmpty(strategyTokens)) {
                        playerEvent.LIZ("strategy_tokens", strategyTokens);
                    }
                    this.LJI.LIZJ(new C20086713bq(this.LIZ, new Runnable() { // from class: X.13a6
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            C20072813Zb c20072813Zb = this.a;
                            PlayerEvent playerEvent2 = playerEvent;
                            long j = jCurrentTimeMillis;
                            long j2 = jElapsedRealtime;
                            boolean z5 = z;
                            c20072813Zb.getClass();
                            playerEvent2.LIZLLL = j;
                            playerEvent2.LJFF = j;
                            playerEvent2.LJ = j2;
                            if (z5) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            playerEvent2.LJIIJ = i;
                            playerEvent2.LJI = c20072813Zb.LIZJ;
                            PrepareData prepareData7 = c20072813Zb.LJII;
                            playerEvent2.LJIILJJIL = prepareData7.LLF;
                            playerEvent2.LJIIIIZZ = prepareData7.LJJJJ;
                            playerEvent2.LJIIJJI = prepareData7.LJLJJL;
                            IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
                            if (iEventBusinessParamsSupplier != null) {
                                PrepareData prepareData8 = c20072813Zb.LJII;
                                playerEvent2.LIZIZ(iEventBusinessParamsSupplier.getVideoPlayRequestInfo(prepareData8.LJI, prepareData8.LJZL.LJII));
                            }
                            c20072813Zb.LJIIJJI.onPreparePlay(c20072813Zb.LIZ);
                            c20072813Zb.LJIIJJI.onPreparePlay(c20072813Zb.LIZ, playerEvent2);
                        }
                    }));
                    C13YV.LIZ(C20058513To.LIZIZ(this.LIZ, this.LJII, "session_prepare"));
                }
                PrepareData prepareData7 = this.LJII;
                if (prepareData7 != null && (simPlayOption = prepareData7.LJZL) != null && (c1698560uC3 = simPlayOption.LJIIJJI) != null && c1698560uC3.LJ && c1698560uC3.LIZ && TextUtils.isEmpty(c1698560uC3.LIZIZ)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("logPaymentNoAk: info: ");
                    sb2.append(prepareData7.LJZL.LIZ);
                    sb2.append(" ");
                    sb2.append(prepareData7.LJJJLIIL);
                    sb2.append(" ");
                    sb2.append(prepareData7.LJJJLL);
                    sb2.append(" ");
                    sb2.append(prepareData7.LJJJLZIJ);
                    PlayerLog.LIZLLL("PlaySession", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("logPaymentNoAk: trace: ");
                    StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                    if (stackTrace != null && stackTrace.length > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            sb4.append(stackTraceElement.getClassName());
                            sb4.append(".");
                            sb4.append(stackTraceElement.getMethodName());
                            sb4.append("(");
                            sb4.append(stackTraceElement.getFileName());
                            sb4.append(Constants.COLON_SEPARATOR);
                            sb4.append(stackTraceElement.getLineNumber());
                            sb4.append(")\n");
                        }
                        string = sb4.toString();
                    } else {
                        string = "";
                    }
                    sb3.append(string);
                    PlayerLog.LIZLLL("PlaySession", StringBuilderCache.release(sb3));
                }
                this.LJ.obtainMessage(1, this.LJII).sendToTarget();
                return;
            }
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(38, prepareData4.LJI, prepareData4.LJIJ);
        }
    }

    public final float LIZLLL(int i, String str) {
        return this.LJFF.LJIIIZ(i, str);
    }

    public final void LJJ(float f, float f2) {
        if (f == 0.0f || f2 == 0.0f) {
            SimRadar.errorScan("SimPlayer", "setVolume", new SoundError("volume is 0"), new Object[0]);
        }
        this.LJ.obtainMessage(9, new Pair(Float.valueOf(f), Float.valueOf(f2))).sendToTarget();
    }

    public final <T> T LIZIZ(String str, PlayerCommand<T> playerCommand) {
        if (playerCommand instanceof C13Z0) {
            String str2 = ((C13Z0) playerCommand).e;
            PrepareData prepareData = this.LJII;
            if (prepareData != null && TextUtils.equals("snapshot", prepareData.LJJJLIIL) && TextUtils.equals(str2, prepareData.LJI)) {
                return (T) Boolean.TRUE;
            }
            return (T) playerCommand.LIZ();
        }
        if (playerCommand instanceof C1298360jmZ) {
            PrepareData prepareData2 = this.LJII;
            if (prepareData2 != null && TextUtils.equals(prepareData2.LJJJLIIL, "snapshot")) {
                prepareData2.LJJJLIIL = "snapshot-disable";
            }
            return (T) playerCommand.LIZ();
        }
        if (playerCommand.a) {
            this.LJ.sendMessage(this.LJ.obtainMessage(255, playerCommand));
            return (T) playerCommand.LIZ();
        }
        ISimplifyPlayer iSimplifyPlayer = this.LJFF;
        if (iSimplifyPlayer == null) {
            return (T) playerCommand.LIZ();
        }
        return (T) iSimplifyPlayer.execCommand(str, playerCommand);
    }

    public C20072813Zb(PlayerConfig.Type type, InterfaceC20110413ff interfaceC20110413ff, PrepareData prepareData, InterfaceC20091613cd interfaceC20091613cd, IPlayInfoCallback iPlayInfoCallback) {
        this(type, interfaceC20110413ff, prepareData, interfaceC20091613cd, iPlayInfoCallback, null, -1);
    }

    public C20072813Zb(final PlayerConfig.Type type, InterfaceC20110413ff interfaceC20110413ff, PrepareData prepareData, InterfaceC20091613cd interfaceC20091613cd, IPlayInfoCallback iPlayInfoCallback, C20100513e4 c20100513e4, final int i) {
        Looper looperLIZIZ;
        boolean z;
        OnUIPlayListener onUIPlayListener = OnUIPlayListener.Empty;
        this.LJIIJJI = onUIPlayListener;
        this.LJIIL = onUIPlayListener;
        this.LJIILJJIL = true;
        this.LJIJI = new AtomicInteger(0);
        if (PlayerSettingCenter.INSTANCE.getUseGroupPlayer()) {
            if (prepareData != null) {
                z = prepareData.LLFFF;
            } else {
                z = false;
            }
            C13ZJ c13zj = new C13ZJ(type, i, interfaceC20110413ff, z);
            this.LJFF = c13zj;
            c13zj.r = new C20092113ci(this);
        } else {
            this.LJFF = new SimplifyPlayerImpl(type, i) { // from class: X.13ae
                @Override // com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl
                public final void LJJLIIIJL(int i2) {
                    if (PlayerSettingCenter.INSTANCE.getENGINE_REUSE_OPT_CODEC_ADJUST_V3()) {
                        this.v1.LJIILIIL = i2;
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl
                public final void LJJLIIIJLJLI(boolean z2) {
                    String str;
                    this.v1.LJIILJJIL = z2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("codec hs updated：");
                    if (z2) {
                        str = "<hardware decode>";
                    } else {
                        str = "<software decode>";
                    }
                    sb.append(str);
                    StringBuilderCache.release(sb);
                }
            };
        }
        this.LJIJJLI = iPlayInfoCallback;
        this.LJFF.LJJJIL(iPlayInfoCallback);
        this.LIZLLL = interfaceC20110413ff;
        LJJII(prepareData);
        this.LIZJ = prepareData != null ? prepareData.LJLLLLLL : false;
        if (prepareData != null) {
            this.LIZ = prepareData.LJI;
            this.LIZIZ = prepareData.LJJ;
            this.LJIILIIL = this.LJII.LJIIJ;
            this.LJIILL = prepareData.LJJJJZ;
            this.LJIILLIIL = prepareData.LJJJJZI;
        }
        InterfaceC20093713cy.L2.getClass();
        this.LJI = C20073113Ze.a;
        if (interfaceC20110413ff == null) {
            looperLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperLIZIZ = interfaceC20110413ff.LIZIZ();
        }
        if (interfaceC20110413ff == null && PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlaySession create play thread null, looper:");
            sb.append(looperLIZIZ);
            sb.append(", di:");
            sb.append(c20100513e4);
            PlayerLog.LIZIZ("PlaySession", StringBuilderCache.release(sb));
        }
        if (looperLIZIZ == null && PlayerLog.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PlaySession create with looper null, playThread:");
            sb2.append(interfaceC20110413ff);
            sb2.append(", di:");
            sb2.append(c20100513e4);
            PlayerLog.LIZIZ("PlaySession", StringBuilderCache.release(sb2));
        }
        HandlerC20072913Zc handlerC20072913Zc = new HandlerC20072913Zc(new C20086513bo(this, interfaceC20091613cd), looperLIZIZ, this.LJFF);
        QmiHandler.setName2(handlerC20072913Zc, "PlaySession_<init>_mPlayHandler");
        this.LJ = handlerC20072913Zc;
    }
}
