package X;

import Y.ARunnableS15S0100001_40;
import Y.ARunnableS376S0100000_40;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.ILogObtainListener;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.13ZJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZJ implements ISimplifyPlayer, InterfaceC788800UqB {
    public final PlayerConfig.Type A;
    public Surface B;
    public final C20078913aa b;
    public SimplifyPlayerImpl c;
    public SimplifyPlayerImpl d;
    public boolean g;
    public volatile long h;
    public long i;
    public long j;
    public volatile long k;

    /* renamed from: m, reason: collision with root package name */
    public volatile long f4100m;
    public volatile long n;
    public PrepareData p;
    public PrepareData q;
    public InterfaceC20094713d8 r;
    public C1689800txv s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC20097713dc f4101t;
    public final InterfaceC20110413ff u;
    public InterfaceC20110413ff v;
    public final C20073113Ze w;
    public final TransmitHandler x;
    public TransmitHandler y;
    public final String z;
    public int a = -1;
    public String e = "";
    public String f = "";
    public int l = -1;
    public long o = 2000;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LIZIZ(int i) {
        ISimplifyPlayer.CC.$default$startSamplePlayProgress(this, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ int LJ(String str) {
        return ISimplifyPlayer.CC.$default$getPreRenderState(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ int[] LJIIL() {
        return ISimplifyPlayer.CC.$default$getSurfaceWH(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJIJIIJIL(PrepareData prepareData) {
        ISimplifyPlayer.CC.$default$nextPrepare(this, prepareData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void LJJJJIZL(C20110613fh c20110613fh) {
        ISimplifyPlayer.CC.$default$preCreateAheadSession(this, c20110613fh);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void resetAcceleratePlaySession() {
        ISimplifyPlayer.CC.$default$resetAcceleratePlaySession(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void startSamplePlayProgress() {
        LIZIZ(300);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final /* synthetic */ void stopSamplePlayProgress() {
        ISimplifyPlayer.CC.$default$stopSamplePlayProgress(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PrepareData LJIIZILJ() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PrepareData LJJII() {
        return this.q;
    }

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return this.z;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution[] LIZ() {
        return LIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZJ() {
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LIZLLL() {
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoMediaMeta LJFF() {
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution LJI() {
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int LJIILJJIL() {
        return this.b.n;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIILLIIL() {
        return LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJ() {
        LJJJJZ().LJJ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String LJJIII() {
        return LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJIIJI() {
        LJJIJIIJI();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJJJ() {
        return !LJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJI() {
        getClass();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void clearMidRollAd() {
        LJJJJLL(true);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IResolution getCurrentResolution() {
        return getCurrentResolution();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final OnUIPlayListener getOnUIPlayListener() {
        return this.s.getWrapperedListener();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getOption() {
        return getOption();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final PlayerConfig.Type getPlayerType() {
        return this.b.d;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float getPlayerVolume() {
        return getPlayerVolume();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getState() {
        return LJJJJZ().r;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String getVersion() {
        return getVersion();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoInfo getVideoInfo() {
        return getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float getVolume() {
        return getVolume();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void init() {
        init();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isMute() {
        return isMute();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void pause() {
        LJJJJZ().pause();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume() {
        LJJJJZ().resume();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void sleep() {
        sleep();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void start() {
        LJJJJZ().start();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final ManualResolution[] LJII() {
        return LJJJJZ().LJII();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJI() {
        LJIJI();
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJIJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJL() {
        LJJIJL();
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJJIJL();
        }
    }

    public final SimplifyPlayerImpl LJJJJZ() {
        if (LJJJLL()) {
            return this.b;
        }
        return this.d;
    }

    public final boolean LJJJLL() {
        if (this.g && this.q != null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getDuration() {
        if (LJJJLL()) {
            return getDuration();
        }
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isLoading() {
        return LJJJJZ().isLoading();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPaused() {
        return LJJJJZ().isPaused();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean isPlaying() {
        return LJJJJZ().isPlaying();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void releaseCurrentPlayerManually() {
        releaseCurrentPlayerManually();
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.releaseCurrentPlayerManually();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final int getWatchedDuration() {
        int watchedDuration;
        C20078913aa c20078913aa = this.b;
        if (c20078913aa != null) {
            watchedDuration = c20078913aa.getWatchedDuration();
        } else {
            watchedDuration = 0;
        }
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            return watchedDuration + simplifyPlayerImpl.getWatchedDuration();
        }
        return watchedDuration;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void release() {
        TransmitHandler transmitHandler;
        LJJJJLL(false);
        release();
        if (this.c != null && (transmitHandler = this.y) != null) {
            transmitHandler.post(new ARunnableS376S0100000_40(this, 8));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void stop() {
        LJJJJLL(false);
        stop();
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.stop();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getCurrentPosition() {
        SimplifyPlayerImpl simplifyPlayerImpl;
        if (!LJJJLL() && (simplifyPlayerImpl = this.c) != null) {
            int i = this.l;
            if (i == 0) {
                return getCurrentPosition();
            }
            if (i == 1) {
                return this.o + simplifyPlayerImpl.getCurrentPosition();
            }
            if (i == 2) {
                return this.j + getCurrentPosition();
            }
            return getCurrentPosition();
        }
        return getCurrentPosition();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.z);
        sb.append("{");
        StringBuilder sb2 = new StringBuilder("SimplifyPlayerGroupController {");
        C20078913aa c20078913aa = this.b;
        if (c20078913aa != null) {
            sb2.append("MainPlayer(");
            sb2.append(c20078913aa.toString());
            sb2.append(");");
        }
        C20078913aa c20078913aa2 = this.b;
        if (c20078913aa2 != null) {
            sb2.append("SubPlayer(");
            sb2.append(c20078913aa2.toString());
            sb2.append(");");
        }
        sb2.append("}");
        sb.append(sb2.toString());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setOnSurfaceSwitchListener(InterfaceC20097713dc interfaceC20097713dc) {
        this.f4101t = interfaceC20097713dc;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        LJIIJJI(iPrePrepareEventTimeListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJJLI(int i) {
        LJIJJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJJI(int i) {
        return LJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJ(String str) {
        LJJJJZ().LJJIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJJJ(InterfaceC20099213dr interfaceC20099213dr) {
        this.b.G = interfaceC20099213dr;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configManualResolution(ManualResolution manualResolution) {
        configManualResolution(manualResolution);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configResolution(IResolution iResolution) {
        LJJJJZ().configResolution(iResolution);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIIJ(Surface surface) {
        LJIIJ(surface);
        PrepareData prepareData = this.p;
        if (prepareData != null) {
            prepareData.LJIJI = surface;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIILL(EffectInfo effectInfo) {
        LJIILL(effectInfo);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJIILL(effectInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener) {
        LJIJ(iNorPrepareEventTimeListener);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJIJ(iNorPrepareEventTimeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJIJJ(IEventListener iEventListener) {
        LJIJJ(iEventListener);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJIJJ(iEventListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIL(OnUIPlayListener onUIPlayListener) {
        return this.s.getWrapperedListener().equals(onUIPlayListener);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIIZI(boolean z) {
        LJJIIZI(true);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJJIIZI(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIJLIJ(Surface surface) {
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJIIJ(surface);
        }
        PrepareData prepareData = this.q;
        if (prepareData != null) {
            prepareData.LJIJI = surface;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIZ(ILogObtainListener iLogObtainListener) {
        this.b.z = iLogObtainListener;
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.z = iLogObtainListener;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJJI(float f) {
        SimplifyPlayerImpl simplifyPlayerImplLJJJLIIL = LJJJLIIL(f);
        if (simplifyPlayerImplLJJJLIIL != null && simplifyPlayerImplLJJJLIIL == this.c) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJJIL(IPlayInfoCallback iPlayInfoCallback) {
        this.b.F = iPlayInfoCallback;
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.F = iPlayInfoCallback;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configGaussianParams(Bundle bundle) {
        configGaussianParams(bundle);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.configGaussianParams(bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.execCommand(playerCommand);
        }
        return (T) execCommand(playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        setAudioProcessorListener(interfaceC20065613Wh);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setAudioProcessorListener(interfaceC20065613Wh);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setExternalLog(String str) {
        setExternalLog(str);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setExternalLog(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setLoop(boolean z) {
        setLoop(z);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setLoop(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setMidRollSurface(Surface surface) {
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setSurface(surface);
        }
        PrepareData prepareData = this.q;
        if (prepareData != null) {
            prepareData.LJIJI = surface;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setPlaySpeed(float f) {
        setPlaySpeed(f);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setPlaySpeed(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setRadioModeEnable(boolean z) {
        setRadioModeEnable(z);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setRadioModeEnable(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setSurface(Surface surface) {
        setSurface(surface);
        PrepareData prepareData = this.p;
        if (prepareData != null) {
            prepareData.LJIJI = surface;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setAdOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        if (this.s == null) {
            this.s = new C1689800txv(this);
        }
        C1689800txv c1689800txv = this.s;
        c1689800txv.b = onUIPlayListener;
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setOnUIPlayListener(c1689800txv);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final IPlayer.VideoInfo LJIIIIZZ(String str) {
        if (LJJJLL()) {
            return getVideoInfo();
        }
        if (this.b != null && str != null && str.equals(this.e)) {
            return getVideoInfo();
        }
        if (this.c != null && str != null && str.equals(this.f)) {
            return this.c.getVideoInfo();
        }
        return getVideoInfo();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJIILIIL(String str) {
        if (LJJJLL()) {
            return LIZLLL();
        }
        if (this.b != null && str != null && str.equals(this.e)) {
            return LIZLLL();
        }
        if (this.c != null && str != null && str.equals(this.f)) {
            return this.c.LIZLLL();
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJJIJIL(float f) {
        float f2;
        long j;
        float f3;
        long j2 = (long) (f * 0.01f * this.h);
        long j3 = this.o;
        if (j2 < j3) {
            f2 = j2;
            j = this.i;
        } else {
            long j4 = this.j;
            if (j2 < j3 + j4) {
                f2 = j2 - j3;
                f3 = j4;
                return (f2 / f3) * 100.0f;
            }
            f2 = j2 - j4;
            j = this.i;
        }
        f3 = j;
        return (f2 / f3) * 100.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final String LJJJJJL(String str) {
        if (LJJJLL()) {
            return LJJIII();
        }
        if (this.b != null && str != null && str.equals(this.e)) {
            return LJJIII();
        }
        if (this.c != null && str != null && str.equals(this.f)) {
            return this.c.LJJIII();
        }
        return LJJIII();
    }

    public final SimplifyPlayerImpl LJJJLIIL(float f) {
        if (LJJJLL()) {
            return this.b;
        }
        long j = (long) (f * 0.01f * this.h);
        long j2 = this.o;
        if (j < j2) {
            return this.b;
        }
        if (j < j2 + this.j) {
            return this.c;
        }
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getCurrentPosition(String str) {
        if (this.b != null && str != null && str.equals(this.e)) {
            return getCurrentPosition();
        }
        if (this.c != null && str != null && str.equals(this.f)) {
            return this.c.getCurrentPosition();
        }
        return getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final long getDuration(String str) {
        if (this.b != null && str != null && str.equals(this.e)) {
            return getDuration();
        }
        if (this.c != null && str != null && str.equals(this.f)) {
            return this.c.getDuration();
        }
        return getDuration();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void playAdWithInitialStart(int i) {
        if (LJJJLL() || this.c == null) {
            return;
        }
        if (LJJJJZ() == this.c) {
            this.l = 1;
            SimRadar.keyScan(this, "playAdWithInitialStart, current is subPlayer", new Object[0]);
        } else {
            if (LJJJJZ() != this.b) {
                return;
            }
            SimRadar.keyScan(this, "playAdWithInitialStart, need to change to subPlayer,", new Object[0]);
            LJJJJLI(5, i, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void resume(String str) {
        if (LJJJLL()) {
            resume(str);
        } else if (str != null && str.equals(this.e) && LJJJJZ() == this.b) {
            LJJJJZ().resume(str);
        } else {
            LJJJJZ().resume();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setOnUIPlayListener(OnUIPlayListener onUIPlayListener) {
        SimplifyPlayerImpl simplifyPlayerImpl;
        if (this.s == null) {
            this.s = new C1689800txv(this);
        }
        C1689800txv c1689800txv = this.s;
        c1689800txv.a = onUIPlayListener;
        setOnUIPlayListener(c1689800txv);
        if (this.g && (simplifyPlayerImpl = this.c) != null) {
            simplifyPlayerImpl.setOnUIPlayListener(this.s);
        }
    }

    public final void LJJJJLL(boolean z) {
        if (LJJJLL()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearMidRollAd, clear midroll ad fromExternal:");
        sb.append(z);
        SimRadar.keyScan(this, StringBuilderCache.release(sb), new Object[0]);
        this.l = -1;
        if (LJJJJZ() == this.c && z) {
            LJJJJLI(4, this.o, true);
        }
        this.g = false;
        this.c.execCommand(C20070913Yi.d);
        if (z && this.c != null) {
            this.y.post(new ARunnableS376S0100000_40(this, 12));
        }
        this.a = -1;
        this.q = null;
        this.j = 0L;
        this.o = 0L;
        if (this.d == this.c) {
            this.d = this.b;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void prepare(PrepareData prepareData) {
        if (prepareData == null) {
            SimRadar.errorScan(this, "prepare", new StartFailed("PrepareData-NULL"), new Object[0]);
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-DataNull1");
            return;
        }
        this.p = prepareData;
        this.e = prepareData.LJI;
        this.i = prepareData.LJJLIIIJL;
        if (this.g) {
            if (prepareData.LJJIIZI < this.o) {
                this.l = 0;
            } else if (prepareData.LJJIIZI >= this.o) {
                this.l = 2;
            }
        }
        prepare(prepareData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIL(PrepareData prepareData) {
        String str;
        Looper looperLIZIZ;
        if (prepareData == null) {
            SimRadar.errorScan(this, "prepareMidRoll", new StartFailed("PrepareData-NULL"), new Object[0]);
            SimRadar.analyzer().getClass();
            C13XM.LIZIZ("SF-DataNull1");
            return;
        }
        PrepareData prepareData2 = this.q;
        if (prepareData2 != null && prepareData2.LJI.equals(prepareData.LJI)) {
            SimRadar.keyScan(this, "prepareMidRollAd, same ad, ignore, adSourceId: ", prepareData.LJI, "surface: ", prepareData.LJIJI, "mMidrollSurface: ", this.B);
            Surface surface = prepareData.LJIJI;
            if (surface != this.B) {
                this.B = surface;
                this.q.LJIJI = surface;
                LJJIJLIJ(prepareData.LJIJI);
                return;
            }
            return;
        }
        if (this.v == null) {
            InterfaceC20109613fX interfaceC20109613fXLIZ = C20110113fc.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.u.getName());
            sb.append("_subPlayer");
            InterfaceC20110413ff interfaceC20110413ffLIZIZ = interfaceC20109613fXLIZ.LIZIZ(StringBuilderCache.release(sb));
            this.v = interfaceC20110413ffLIZIZ;
            if (interfaceC20110413ffLIZIZ == null) {
                looperLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            } else {
                looperLIZIZ = interfaceC20110413ffLIZIZ.LIZIZ();
            }
            TransmitHandler transmitHandler = new TransmitHandler(looperLIZIZ);
            QmiHandler.setName2(transmitHandler, "SimplifyPlayerGroupController_prepareMidRollAd_mSubPlayerPlayThreadHandler");
            this.y = transmitHandler;
        }
        if (prepareData.LLFII) {
            this.g = true;
            if (this.c == null) {
                this.c = new SimplifyPlayerImpl(this.A, 0);
            }
            this.c.setOnUIPlayListener(this.s);
            this.q = prepareData;
            this.f = prepareData.LJI;
            this.j = prepareData.LJJLIIIJL;
            this.o = prepareData.LLIFFJFJJ;
            this.B = prepareData.LJIJI;
            if (!prepareData.LJIJ) {
                prepareData.LJIJ = true;
            }
            PrepareData prepareData3 = this.p;
            if (prepareData3 != null) {
                str = prepareData3.LJI;
            } else {
                str = "";
            }
            prepareData.LLI = str;
            SimRadar.keyScan(this, "prepareMidRollAd, start to prepare", new Object[0]);
            this.c.prepare(this.q);
            return;
        }
        SimRadar.keyScan(this, "prepareMidRollAd, video is not MidRollAd", new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void seekTo(float f) {
        long j;
        float f2;
        if (LJJJLL()) {
            seekTo(f);
            return;
        }
        SimplifyPlayerImpl simplifyPlayerImplLJJJJZ = LJJJJZ();
        SimplifyPlayerImpl simplifyPlayerImplLJJJLIIL = LJJJLIIL(f);
        long j2 = (long) (f * 0.01f * this.h);
        long j3 = this.o;
        if (j2 < j3) {
            f2 = (j2 / this.i) * 100.0f;
            this.l = 0;
            j = j2;
        } else {
            long j4 = this.j;
            if (j2 < j3 + j4) {
                j = j2 - j3;
                f2 = (j / j4) * 100.0f;
                this.l = 1;
            } else {
                j = j2 - j4;
                f2 = (j / this.i) * 100.0f;
                this.l = 2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h);
        sb.append(", mMidrollAdInsertPosition=");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.o);
        sb2.append(", mMidrollAdDuration=");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.j);
        sb3.append(", mCurrentPosition=");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.k);
        sb4.append("mMainPlayerCurrentPosition=");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.f4100m);
        sb5.append(", mSubPlayerCurrentPosition=");
        SimRadar.keyScan(this, "seekTo, seek happend, mDuration=", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5), Long.valueOf(this.n));
        if (simplifyPlayerImplLJJJLIIL != null && simplifyPlayerImplLJJJJZ != simplifyPlayerImplLJJJLIIL) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(j2);
            sb6.append(", adjustedProgress=");
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(f2);
            sb7.append(", seekTargetPosition=");
            SimRadar.keyScan(this, "seekTo, need to change to next player, seekTarget=", StringBuilderCache.release(sb6), StringBuilderCache.release(sb7), Long.valueOf(j));
            LJJJJLI(2, j, true);
            return;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(j2);
        sb8.append(", adjustedProgress=");
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(f2);
        sb9.append(", seekTargetPosition=");
        SimRadar.keyScan(this, "seekTo, don't change to next player, directly seek, seekTarget=", StringBuilderCache.release(sb8), StringBuilderCache.release(sb9), Long.valueOf(j));
        if (simplifyPlayerImplLJJJJZ == null) {
            return;
        }
        if (simplifyPlayerImplLJJJJZ == this.c) {
            this.y.post(new ARunnableS15S0100001_40(simplifyPlayerImplLJJJJZ, f2, 1));
        } else {
            if (simplifyPlayerImplLJJJJZ != this.b) {
                return;
            }
            simplifyPlayerImplLJJJJZ.seekTo(f2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final boolean LJJIIJ(String str, String str2) {
        return LJJIIJ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIFFI(int i, int i2) {
        LJJIFFI(i, i2);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.LJJIFFI(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configCropParams(boolean z, Bundle bundle) {
        configCropParams(z, bundle);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.configCropParams(z, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void configLayoutParams(int i, Bundle bundle) {
        configLayoutParams(i, bundle);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.configLayoutParams(i, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void setVolume(float f, float f2) {
        setVolume(f, f2);
        SimplifyPlayerImpl simplifyPlayerImpl = this.c;
        if (simplifyPlayerImpl != null) {
            simplifyPlayerImpl.setVolume(f, f2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final void LJJIIZ(int i, String str) {
        ISimplifyPlayer iSimplifyPlayer;
        if (str != null) {
            if (str.equals(this.e)) {
                iSimplifyPlayer = this.b;
            } else if (!str.equals(this.f)) {
                return;
            } else {
                iSimplifyPlayer = this.c;
            }
            if (iSimplifyPlayer != null) {
                iSimplifyPlayer.LJIJJLI(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final float LJIIIZ(int i, String str) {
        if (LJJJLL()) {
            return LJJI(i);
        }
        if (this.b != null && str != null && str.equals(this.e)) {
            return LJJI(i);
        }
        if (this.c != null && str != null && str.equals(this.f)) {
            return this.c.LJJI(i);
        }
        return LJJI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer
    public final <T> T execCommand(String str, PlayerCommand<T> playerCommand) {
        if (LJJJLL()) {
            return (T) execCommand(playerCommand);
        }
        if (this.c != null && TextUtils.equals(str, this.f)) {
            return (T) this.c.execCommand(playerCommand);
        }
        return (T) execCommand(playerCommand);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(final int r24, final long r25, boolean r27) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZJ.LJJJJLI(int, long, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.13aa, com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl] */
    public C13ZJ(final PlayerConfig.Type type, final int i, InterfaceC20110413ff interfaceC20110413ff, boolean z) {
        Looper looperLIZIZ;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(C20080213an.LIZ, C20080213an.LIZIZ), C20080213an.LIZJ), C20080213an.LIZLLL), C20080213an.LJ);
        C20080213an.LIZ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplifyPlayerGroupController#");
        sb.append(C20080213an.LIZ(iCoerceAtLeast));
        this.z = StringBuilderCache.release(sb);
        this.A = type;
        InterfaceC20093713cy.L2.getClass();
        this.w = C20073113Ze.a;
        this.u = interfaceC20110413ff;
        if (interfaceC20110413ff == null) {
            looperLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperLIZIZ = interfaceC20110413ff.LIZIZ();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZIZ);
        QmiHandler.setName2(transmitHandler, "SimplifyPlayerGroupController_<init>_mMainPlayerThreadHandler");
        this.x = transmitHandler;
        ?? r2 = new SimplifyPlayerImpl(type, i) { // from class: X.13aa
            @Override // com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl
            public final void LJJLIIIJL(int i2) {
                C20092113ci c20092113ci = (C20092113ci) this.v1.r;
                c20092113ci.getClass();
                if (PlayerSettingCenter.INSTANCE.getENGINE_REUSE_OPT_CODEC_ADJUST_V3()) {
                    c20092113ci.LIZ.LJIILIIL = i2;
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl
            public final void LJJLIIIJLJLI(boolean z2) {
                String str;
                ((C20092113ci) this.v1.r).LIZ.LJIILJJIL = z2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("codec hs updated：");
                if (z2) {
                    str = "<hardware decode>";
                } else {
                    str = "<software decode>";
                }
                sb2.append(str);
                StringBuilderCache.release(sb2);
            }
        };
        this.b = r2;
        if (z) {
            this.g = true;
        }
        this.c = new SimplifyPlayerImpl(type, 0);
        this.d = r2;
        C1689800txv c1689800txv = new C1689800txv(this);
        this.s = c1689800txv;
        r2.setOnUIPlayListener(c1689800txv);
        this.c.setOnUIPlayListener(this.s);
    }
}
