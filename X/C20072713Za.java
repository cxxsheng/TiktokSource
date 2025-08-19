package X;

import android.app.Application;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.util.Pair;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ILogObtainListener;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.psmv3.PlaySessionManagerV3;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20072713Za implements ISimplifyPlayer {
    public final InterfaceC20076313aA a;
    public C20072813Zb b;
    public volatile Surface c;
    public boolean d;
    public WeakReference<OnUIPlayListener> e;
    public IEventListener f;
    public ILogObtainListener g;
    public IPrePrepareEventTimeListener h;
    public INorPrepareEventTimeListener i;
    public InterfaceC20099213dr j;

    public C20072713Za() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJIJJLI(int i) {
        ISimplifyPlayer.CC.$default$adjustPlayerKernelThreadPriority(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIIZ(int i, String str) {
        LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIIZI(boolean z) {
        ISimplifyPlayer.CC.$default$setIsReleasing(this, true);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJ(String str) {
        ISimplifyPlayer.CC.$default$postResumeMessage(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJIIJI() {
        ISimplifyPlayer.CC.$default$initDecoder(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJL() {
        ISimplifyPlayer.CC.$default$updatePlayProgress(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ float getPlayerVolume() {
        return getVolume();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void startSamplePlayProgress() {
        LIZIZ(300);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void stopSamplePlayProgress() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution[] LIZ() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZJ() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZLLL() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoMediaMeta LJFF() {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb == null || (iSimplifyPlayer = c20072813Zb.LJFF) == null) {
            return null;
        }
        return iSimplifyPlayer.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution LJI() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.LJI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution[] LJII() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int[] LJIIL() {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb == null || (iSimplifyPlayer = c20072813Zb.LJFF) == null) {
            return null;
        }
        return iSimplifyPlayer.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int LJIILJJIL() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.LJIILJJIL();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIILLIIL() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF.LJIILLIIL()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJI() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.LJIJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String LJJIII() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.LJJIII();
        }
        return null;
    }

    public final String LJJJ() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LIZ;
        }
        return "null";
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJJJ() {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb == null || (iSimplifyPlayer = c20072813Zb.LJFF) == null) {
            return false;
        }
        return iSimplifyPlayer.LJJJJ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution getCurrentResolution() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getCurrentResolution();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getDuration() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getDuration();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final OnUIPlayListener getOnUIPlayListener() {
        WeakReference<OnUIPlayListener> weakReference = this.e;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getOption() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getOption();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PlayerConfig.Type getPlayerType() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getPlayerType();
        }
        return PlayerConfig.Type.TT;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getState() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getState();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String getVersion() {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb == null || (iSimplifyPlayer = c20072813Zb.LJFF) == null) {
            return null;
        }
        return iSimplifyPlayer.getVersion();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoInfo getVideoInfo() {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb == null || (iSimplifyPlayer = c20072813Zb.LJFF) == null) {
            return null;
        }
        return iSimplifyPlayer.getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float getVolume() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getVolume();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getWatchedDuration() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getWatchedDuration();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isLoading() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJII()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isMute() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF.isMute()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPaused() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF.isPaused()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPlaying() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF.isPlaying()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getCurrentPosition() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resetAcceleratePlaySession() {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJI()) {
            this.b = null;
            this.c = null;
            this.a.LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PrepareData LJIIZILJ() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInnerCurrentPrepareData()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJII;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJ() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("render()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJ.sendEmptyMessage(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PrepareData LJJII() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInnerMidrollPrepareData()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJIIIIZZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void clearMidRollAd() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearMidRollAd()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.clearMidRollAd();
            c20072813Zb.LJIIIIZZ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void init() {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", "init()");
        }
        C20072813Zb c20072813ZbLJIIIZ = this.b;
        if (c20072813ZbLJIIIZ == null) {
            c20072813ZbLJIIIZ = this.a.LJIIIZ();
            this.b = c20072813ZbLJIIIZ;
            if (c20072813ZbLJIIIZ == null) {
                return;
            }
        }
        IPrePrepareEventTimeListener iPrePrepareEventTimeListener = this.h;
        if (iPrePrepareEventTimeListener != null) {
            c20072813ZbLJIIIZ.LJIJJ(iPrePrepareEventTimeListener);
        }
        INorPrepareEventTimeListener iNorPrepareEventTimeListener = this.i;
        if (iNorPrepareEventTimeListener != null) {
            c20072813ZbLJIIIZ.LJFF.LJIJ(iNorPrepareEventTimeListener);
        }
        c20072813ZbLJIIIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void pause() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void release() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        this.a.release();
        this.b = null;
        this.c = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void releaseCurrentPlayerManually() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseLastPlayerManualy()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        this.a.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void start() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start() key:");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        InterfaceC20076313aA interfaceC20076313aA = this.a;
        if (interfaceC20076313aA != null) {
            interfaceC20076313aA.LJIIJ();
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJ.sendEmptyMessage(3);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void stop() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume() {
        if (PlayerLog.LIZ) {
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", "resume()");
        }
        InterfaceC20076313aA interfaceC20076313aA = this.a;
        if (interfaceC20076313aA != null) {
            interfaceC20076313aA.LJIIJ();
        }
        if (this.b != null) {
            if (PlayerSettingCenter.isEnableStateCheckBeforeCalling() && LJJIIJZLJL(LJJJ())) {
                return;
            }
            this.b.LJIIZILJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void sleep() {
        if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sleep()");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            if (PlayerSettingCenter.getADD_LOG_WHEN_VIDEO_STOP()) {
                PlayerLog.LIZJ(Log.getStackTraceString(new Throwable()));
            }
            c20072813Zb.LJ.obtainMessage(19).sendToTarget();
        }
        if (PlayerSettingCenter.INSTANCE.getSLEEP_RELEASE_BACKGROUND_SESSION()) {
            if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
                PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", "sleep : release background session");
            }
            this.a.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJJ(InterfaceC20099213dr interfaceC20099213dr) {
        this.j = interfaceC20099213dr;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int LJ(String str) {
        return this.a.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJIZL(C20110613fh c20110613fh) {
        this.a.LIZLLL(c20110613fh);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoInfo LJIIIIZZ(String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        this.h = iPrePrepareEventTimeListener;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJIJJ(iPrePrepareEventTimeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIILIIL(String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJIIIZ(str)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIILL(EffectInfo effectInfo) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJ.obtainMessage(25, effectInfo).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener) {
        this.i = iNorPrepareEventTimeListener;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.LJIJ(iNorPrepareEventTimeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJJ(IEventListener iEventListener) {
        this.f = iEventListener;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.LJIJJ(iEventListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJJI(int i) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.LJJI(i);
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJJIJIL(float f) {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && (iSimplifyPlayer = c20072813Zb.LJFF) != null) {
            return iSimplifyPlayer.LJJIJIL(f);
        }
        return f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIZ(ILogObtainListener iLogObtainListener) {
        this.g = iLogObtainListener;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.LJJIZ(iLogObtainListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJJI(float f) {
        ISimplifyPlayer iSimplifyPlayer;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && (iSimplifyPlayer = c20072813Zb.LJFF) != null) {
            return iSimplifyPlayer.LJJJI(f);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String LJJJJJL(String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJ(str);
        }
        return null;
    }

    public final boolean LJJJJL(PlaySessionV3.Status status) {
        C20072813Zb c20072813Zb = this.b;
        if ((c20072813Zb instanceof PlaySessionV3) && ((PlaySessionV3) c20072813Zb).LJIL == status) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configManualResolution(ManualResolution manualResolution) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.configManualResolution(manualResolution);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configResolution(IResolution iResolution) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.configResolution(iResolution);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        return (T) execCommand(null, playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getCurrentPosition(String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LJFF.getCurrentPosition(str);
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setExternalLog(String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.setExternalLog(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.setOnSurfaceSwitchListener(interfaceC20097713dc);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJIJI(onUIPlayListener);
        }
        this.e = new WeakReference<>(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setRadioModeEnable(boolean z) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJFF.setRadioModeEnable(z);
        }
        this.d = z;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJIL(IPlayInfoCallback iPlayInfoCallback) {
        this.a.LIZ(iPlayInfoCallback);
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJIJJLI = iPlayInfoCallback;
            c20072813Zb.LJFF.LJJJIL(iPlayInfoCallback);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configGaussianParams(Bundle bundle) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF != null) {
            Message message = new Message();
            message.what = 27;
            message.obj = bundle;
            c20072813Zb.LJ.sendMessage(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getDuration(String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LIZJ(str);
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            if (onUIPlayListener == null) {
                c20072813Zb.getClass();
                onUIPlayListener = OnUIPlayListener.Empty;
            }
            c20072813Zb.LJIIL = onUIPlayListener;
            c20072813Zb.LJFF.setAdOnUIPlayListener(onUIPlayListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF != null) {
            Message message = new Message();
            message.what = 26;
            message.obj = interfaceC20065613Wh;
            c20072813Zb.LJ.sendMessage(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setLoop(boolean z) {
        InterfaceC788800UqB interfaceC788800UqB;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            if (PlayerSettingCenter.isSetLoopByMsg()) {
                if (z) {
                    interfaceC788800UqB = C20070813Yh.d;
                } else {
                    interfaceC788800UqB = C20071113Yk.d;
                }
                c20072813Zb.LIZIZ(null, interfaceC788800UqB);
                return;
            }
            c20072813Zb.LJFF.setLoop(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setPlaySpeed(float f) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            if (PlayerSettingCenter.isSetSpeedByMsg()) {
                c20072813Zb.LIZIZ(null, new C1282250jMa(f));
            } else {
                c20072813Zb.LJFF.setPlaySpeed(f);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        OnUIPlayListener wrapperedListener;
        if (onUIPlayListener == null) {
            return false;
        }
        C20072813Zb c20072813Zb = this.b;
        WeakReference<OnUIPlayListener> weakReference = this.e;
        OnUIPlayListener wrapperedListener2 = null;
        if (c20072813Zb != null) {
            wrapperedListener = c20072813Zb.LJIIJJI;
            if (wrapperedListener != null) {
                wrapperedListener = wrapperedListener.getWrapperedListener();
            }
        } else {
            wrapperedListener = null;
        }
        if (weakReference != null && (wrapperedListener2 = weakReference.get()) != null) {
            wrapperedListener2 = wrapperedListener2.getWrapperedListener();
        }
        if (!onUIPlayListener.equals(wrapperedListener) && !onUIPlayListener.equals(wrapperedListener2)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void playAdWithInitialStart(int i) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playAdWithInitialStart() ");
            sb.append(i);
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJ.obtainMessage(31, Integer.valueOf(i)).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume(String str) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resume()");
            sb.append(str);
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        InterfaceC20076313aA interfaceC20076313aA = this.a;
        if (interfaceC20076313aA != null) {
            interfaceC20076313aA.LJIIJ();
        }
        if (this.b != null) {
            if (PlayerSettingCenter.isEnableStateCheckBeforeCalling() && LJJIIJZLJL(str)) {
                return;
            }
            this.b.LJIJ(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void seekTo(float f) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seekTo() progress:");
            sb.append(f);
            sb.append(", key:");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJ.obtainMessage(11, Float.valueOf(f)).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LIZIZ(int i) {
        int i2;
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && !c20072813Zb.LJIIJ && !c20072813Zb.LJIIIZ) {
            if (PlayerSettingCenter.isEnablePlayerProgressByCallback().booleanValue()) {
                int minProgressInterval = PlayerSettingCenter.INSTANCE.getMinProgressInterval();
                if (i < minProgressInterval) {
                    i = minProgressInterval;
                }
                c20072813Zb.LIZIZ(null, new C1282280jMd(i));
                return;
            }
            HandlerC20072913Zc handlerC20072913Zc = c20072813Zb.LJ;
            handlerC20072913Zc.getClass();
            if (i > 0) {
                int minProgressInterval2 = PlayerSettingCenter.INSTANCE.getMinProgressInterval();
                if (i < minProgressInterval2) {
                    i = minProgressInterval2;
                }
                handlerC20072913Zc.s = i;
            }
            if (PlayerSettingCenter.getStartProgressDelay()) {
                i2 = handlerC20072913Zc.s;
            } else {
                i2 = 0;
            }
            handlerC20072913Zc.sendEmptyMessageDelayed(12, i2);
        }
    }

    public final boolean LJJIIJZLJL(String str) {
        if (isPlaying() || (LJJJJL(PlaySessionV3.Status.RESUME) && !LIZJ())) {
            if (PlayerLog.LIZ) {
                PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", "resume, already in playing state or resume just called, notify onResumePlay only and return");
            }
            this.b.LJFF.LJJIJ(str);
            return true;
        }
        if ((LIZJ() || LJJJJL(PlaySessionV3.Status.STOPPED)) && this.c != null) {
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkStateThenResume, in stopped state, set surface again, mCurrentSurface = ");
                sb.append(C13XX.LJIIIIZZ(this.c));
                PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
            }
            this.b.LJIL(this.c);
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJIIJIL(PrepareData prepareData) {
        InterfaceC20076313aA interfaceC20076313aA;
        String str;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nextPrepare()");
            if (prepareData != null) {
                str = prepareData.LJI;
            } else {
                str = "null";
            }
            sb.append(str);
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        if (prepareData != null && (interfaceC20076313aA = this.a) != null) {
            if (prepareData.LJLI) {
                interfaceC20076313aA.LIZIZ(prepareData, this.j);
                return;
            } else {
                interfaceC20076313aA.LJII(prepareData, this.j);
                return;
            }
        }
        SimRadar.errorScan("SimplifyAsyncPlayerV3", "nextPrepare", new StartFailed("PrepareData or PlaySessionManager is null.Prepare next failed."), prepareData, this.a);
        SimRadar.analyzer().getClass();
        C13XM.LIZIZ("SF-PDataNull1");
        if (prepareData != null) {
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(10, prepareData.LJI, prepareData.LJIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJLIJ(Surface surface) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMidRollSurfaceDirectly(), surface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", mCurrentPlaySession = ");
            sb.append(this.b);
            sb.append(", ");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            if (PlayerSettingCenter.INSTANCE.getPLAYER_SET_SURFACE_BY_MSG()) {
                c20072813Zb.LJ.obtainMessage(29, surface).sendToTarget();
            } else {
                c20072813Zb.LJFF.LJJIJLIJ(surface);
                c20072813Zb.LJ.obtainMessage(29, surface).sendToTarget();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setMidRollSurface(Surface surface) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMidRollSurface(), surface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", mCurrentPlaySession = ");
            sb.append(this.b);
            sb.append(", ");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            if (PlayerSettingCenter.INSTANCE.getPLAYER_SET_SURFACE_BY_MSG()) {
                c20072813Zb.LJ.obtainMessage(30, surface).sendToTarget();
            } else {
                c20072813Zb.LJFF.setMidRollSurface(surface);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setSurface(Surface surface) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurface(), surface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", mCurrentPlaySession = ");
            sb.append(this.b);
            sb.append(", ");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        this.c = surface;
        if (this.b != null) {
            if (PlayerSettingCenter.isEnableStateCheckBeforeCalling() && LJJJJL(PlaySessionV3.Status.STOPPED)) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setSurface(), in stop state, jump this calling, surface = ");
                    sb2.append(C13Y0.LJ(surface));
                    PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            this.b.LJIL(surface);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJ(Surface surface) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceDirectly(), surface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", mCurrentPlaySession = ");
            sb.append(this.b);
            sb.append(", ");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        if (this.b != null) {
            if (PlayerSettingCenter.isEnableStateCheckBeforeCalling() && LJJJJL(PlaySessionV3.Status.STOPPED)) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setSurfaceDirectly(), in stop state or reset state, jump this calling, surface = ");
                    sb2.append(C13Y0.LJ(surface));
                    PlayerLog.LIZLLL("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb2));
                }
                this.c = surface;
                return;
            }
            C20072813Zb c20072813Zb = this.b;
            c20072813Zb.getClass();
            if (PlayerSettingCenter.INSTANCE.getPLAYER_SET_SURFACE_BY_MSG()) {
                c20072813Zb.LJ.obtainMessage(15, surface).sendToTarget();
            } else {
                c20072813Zb.LJFF.LJIIJ(surface);
                c20072813Zb.LJ.obtainMessage(15, surface).sendToTarget();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void prepare(PrepareData prepareData) {
        OnUIPlayListener onUIPlayListener;
        String str;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare() ");
            if (prepareData != null) {
                str = prepareData.LJI;
            } else {
                str = "null";
            }
            sb.append(str);
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        if (prepareData != null && this.a != null) {
            if (PlayerSettingCenter.INSTANCE.getFixCrossTalkStrategy() == 2) {
                StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                if (stackTrace.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb2.append(stackTraceElement.toString());
                        sb2.append("\n");
                    }
                    prepareData.LJZI = sb2.toString();
                }
            }
            prepareData.LJLIIIL = this.d;
            prepareData.LJLJJI = 3;
            WeakReference<OnUIPlayListener> weakReference = this.e;
            if (weakReference != null) {
                onUIPlayListener = weakReference.get();
            } else {
                onUIPlayListener = null;
            }
            if (Config.getInstance().isPrerenderSurfaceSlowSetFix() || prepareData.LJJIJLIJ) {
                PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", "fix prerender surface slow : fill surface before startSession");
                prepareData.LJIJI = this.c;
            }
            InterfaceC199987136o interfaceC199987136o = C548780LXl.LIZ;
            this.a.LJIIIIZZ(prepareData, onUIPlayListener, this.j);
            C20072813Zb c20072813ZbLIZJ = this.a.LIZJ();
            this.b = c20072813ZbLIZJ;
            if (c20072813ZbLIZJ != null) {
                INorPrepareEventTimeListener iNorPrepareEventTimeListener = this.i;
                if (iNorPrepareEventTimeListener != null) {
                    c20072813ZbLIZJ.LJFF.LJIJ(iNorPrepareEventTimeListener);
                }
                if (this.c != null && C13XX.LIZLLL(prepareData.LJIILIIL)) {
                    c20072813ZbLIZJ.LJIL(this.c);
                    this.c = null;
                }
                IEventListener iEventListener = this.f;
                if (iEventListener != null) {
                    c20072813ZbLIZJ.LJFF.LJIJJ(iEventListener);
                }
                ILogObtainListener iLogObtainListener = this.g;
                if (iLogObtainListener != null) {
                    c20072813ZbLIZJ.LJFF.LJJIZ(iLogObtainListener);
                }
                Application application = C20059413Tx.LIZ;
                C20059413Tx.LJIILJJIL = new WeakReference<>(this);
                return;
            }
            return;
        }
        SimRadar.errorScan("SimplifyAsyncPlayerV3", "prepare", new StartFailed("PrepareData or PlaySessionManager is null. Prepare failed."), prepareData, this.a);
        SimRadar.analyzer().getClass();
        C13XM.LIZIZ("SF-DataNull3");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIL(PrepareData prepareData) {
        String strategyTokens;
        String str;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareMidRollAd() ");
            if (prepareData != null) {
                str = prepareData.LJI;
            } else {
                str = "null";
            }
            sb.append(str);
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        if (prepareData != null && this.a != null) {
            final C20072813Zb c20072813Zb = this.b;
            if (c20072813Zb != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepareMidRollAd: ");
                sb2.append(false);
                sb2.append("  ");
                sb2.append(c20072813Zb.LJIIIZ);
                sb2.append(" ");
                sb2.append(c20072813Zb.LJIIJ);
                StringBuilderCache.release(sb2);
                if (!c20072813Zb.LJIIIZ && !c20072813Zb.LJIIJ) {
                    c20072813Zb.LJIIIIZZ = prepareData;
                    final String str2 = prepareData.LJI;
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    MetaInfo metaInfo = c20072813Zb.LJIIIIZZ.LJIIZILJ;
                    if (metaInfo == null) {
                        strategyTokens = null;
                    } else {
                        strategyTokens = metaInfo.getStrategyTokens();
                    }
                    InterfaceC20099213dr interfaceC20099213dr = c20072813Zb.LJIJJ;
                    if (interfaceC20099213dr != null && !TextUtils.isEmpty(str2) && jElapsedRealtime > 0) {
                        ((C20080113am) interfaceC20099213dr).LIZ(2, jElapsedRealtime, str2);
                    }
                    PrepareData prepareData2 = c20072813Zb.LJIIIIZZ;
                    if (prepareData2.LJJIIJ && !C20080313ao.LIZ(prepareData2)) {
                        final PlayerEvent playerEvent = new PlayerEvent(str2);
                        playerEvent.LJII = c20072813Zb.LJFF.isMute();
                        if (!TextUtils.isEmpty(strategyTokens)) {
                            playerEvent.LIZ("strategy_tokens", strategyTokens);
                        }
                        final PrepareData prepareData3 = c20072813Zb.LJIIIIZZ;
                        c20072813Zb.LJI.LIZJ(new C20086713bq(str2, new Runnable() { // from class: X.13a7
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i;
                                C20072813Zb c20072813Zb2 = c20072813Zb;
                                String str3 = str2;
                                PlayerEvent playerEvent2 = playerEvent;
                                long j = jCurrentTimeMillis;
                                long j2 = jElapsedRealtime;
                                PrepareData prepareData4 = prepareData3;
                                c20072813Zb2.LJIIL.onPreparePlay(str3);
                                playerEvent2.LIZLLL = j;
                                playerEvent2.LJFF = j;
                                playerEvent2.LJ = j2;
                                if (prepareData4.LJIJ) {
                                    i = 2;
                                } else {
                                    i = 3;
                                }
                                playerEvent2.LJIIJ = i;
                                playerEvent2.LJI = c20072813Zb2.LIZJ;
                                playerEvent2.LJIILJJIL = prepareData4.LLF;
                                playerEvent2.LJIIIIZZ = prepareData4.LJJJJ;
                                playerEvent2.LJIIJJI = prepareData4.LJLJJL;
                                IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
                                if (iEventBusinessParamsSupplier != null) {
                                    playerEvent2.LIZIZ(iEventBusinessParamsSupplier.getVideoPlayRequestInfo(prepareData4.LJI, prepareData4.LJZL.LJII));
                                }
                                c20072813Zb2.LJIIL.onPreparePlay(str3, playerEvent2);
                            }
                        }));
                        C13YV.LIZ(C20058513To.LIZIZ(str2, c20072813Zb.LJIIIIZZ, "session_prepare"));
                    }
                    c20072813Zb.LJFF.LJJJIL(c20072813Zb.LJIJJLI);
                    c20072813Zb.LJ.obtainMessage(28, c20072813Zb.LJIIIIZZ).sendToTarget();
                    return;
                }
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
                C469520IMp.LIZJ(38, prepareData.LJI, prepareData.LJIJ);
                return;
            }
            return;
        }
        SimRadar.errorScan("SimplifyAsyncPlayerV3", "prepareMidRollAd", new StartFailed("PrepareData or PlaySessionManager is null. prepareMidRollAd failed."), prepareData, this.a);
        SimRadar.analyzer().getClass();
        C13XM.LIZIZ("SF-DataNull3");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(String str, PlayerCommand<T> playerCommand) {
        return (T) this.a.execCommand(str, playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJIIIZ(int i, String str) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            return c20072813Zb.LIZLLL(i, str);
        }
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJIIJ(String str, String str2) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && TextUtils.equals(str, c20072813Zb.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIFFI(int i, int i2) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJ.obtainMessage(13, new Pair(Integer.valueOf(i), Integer.valueOf(i2))).sendToTarget();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configCropParams(boolean z, Bundle bundle) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF != null) {
            Message message = new Message();
            message.what = 23;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("crop_param_open", z);
            message.obj = bundle;
            c20072813Zb.LJ.sendMessage(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configLayoutParams(int i, Bundle bundle) {
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null && c20072813Zb.LJFF != null) {
            Message message = new Message();
            message.what = 24;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("texture_layout_param", i);
            message.obj = bundle;
            c20072813Zb.LJ.sendMessage(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setVolume(float f, float f2) {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume() leftVolume:");
            sb.append(f);
            sb.append(", rightVolume:");
            sb.append(f2);
            sb.append(", key:");
            sb.append(LJJJ());
            PlayerLog.LIZIZ("SimplifyAsyncPlayerV3", StringBuilderCache.release(sb));
        }
        InterfaceC20076313aA interfaceC20076313aA = this.a;
        if (interfaceC20076313aA != null) {
            if (f <= 0.0f && f2 <= 0.0f) {
                interfaceC20076313aA.setMute(true);
            } else {
                interfaceC20076313aA.setMute(false);
            }
        }
        C20072813Zb c20072813Zb = this.b;
        if (c20072813Zb != null) {
            c20072813Zb.LJJ(f, f2);
        }
    }

    public C20072713Za(PlayerConfig.Type type, PlaySessionConfig playSessionConfig, C20102013eJ c20102013eJ) {
        InterfaceC20076313aA c20100013dz;
        if (playSessionConfig != null && playSessionConfig.LJIILIIL) {
            this.a = new PlaySessionManagerV3(type, playSessionConfig, c20102013eJ);
            return;
        }
        if (PlayerSettingCenter.INSTANCE.getPLAYER_SESSION_MANAGER_V3_ENABLE()) {
            c20100013dz = new PlaySessionManagerV3(type, playSessionConfig, c20102013eJ);
        } else {
            c20100013dz = new C20100013dz(type, playSessionConfig);
        }
        this.a = c20100013dz;
    }
}
