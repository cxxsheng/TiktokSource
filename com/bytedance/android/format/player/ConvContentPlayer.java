package com.bytedance.android.format.player;

import X.AbstractC2278851E1o;
import X.C1322350kPG;
import X.C1343830kxu;
import X.C1662270tFW;
import X.C1681040tjn;
import X.C1E01;
import X.C1E22;
import X.C1E23;
import X.C1E26;
import X.C2277551DyY;
import X.C2277561DyZ;
import X.C2277581Dyb;
import X.C2277641Dyh;
import X.C2277671Dyk;
import X.C2277701Dyn;
import X.C2278751E1e;
import X.C2278761E1f;
import X.C2278771E1g;
import X.C2278791E1i;
import X.InterfaceC1322340kPF;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664750tJW;
import X.InterfaceC20091213cZ;
import X.InterfaceC2277611Dye;
import X.InterfaceC2278951E1y;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.player.ConvContentPlayer;
import com.bytedance.android.format.player.task.PlayerTaskQueue;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ConvContentPlayer implements InterfaceC2277611Dye {
    public final String LIZ;
    public volatile C2278761E1f LIZIZ;
    public C2278791E1i LIZJ;
    public final PlayerTaskQueue LIZLLL;
    public final InterfaceC1662260tFV LJ;
    public final C1662270tFW LJFF;
    public final Function0<InterfaceC2278951E1y> LJI;
    public boolean LJII;
    public WeakReference<InterfaceC2278951E1y> LJIIIIZZ;
    public boolean LJIIIZ;
    public InterfaceC1322340kPF LJIIJ;

    @Override // X.InterfaceC2277611Dye
    public final void LJFF(C2277671Dyk logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZLLL() {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LJI.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            openingChatView.setVisible(false);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvPlayer_");
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2277611Dye
    public final void pause() {
        if (this.LIZIZ.LIZ == 0) {
            return;
        }
        if (this.LJIIIZ) {
            this.LJIIIZ = false;
            return;
        }
        this.LIZIZ.LIZ = 0;
        final PlayerTaskQueue playerTaskQueue = this.LIZLLL;
        playerTaskQueue.LIZIZ().post(new Runnable() { // from class: X.1E1v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                playerTaskQueue.LJFF = true;
                PlayerTaskQueue playerTaskQueue2 = playerTaskQueue;
                for (AbstractC2278851E1o abstractC2278851E1o : playerTaskQueue2.LIZ) {
                    if (playerTaskQueue2.LIZIZ.contains(abstractC2278851E1o) && !abstractC2278851E1o.LIZIZ()) {
                        abstractC2278851E1o.LJ();
                    }
                }
            }
        });
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJ;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.pause();
        }
        C1662270tFW c1662270tFW = this.LJFF;
        if (c1662270tFW != null) {
            c1662270tFW.pause();
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void resume() {
        InterfaceC1662260tFV interfaceC1662260tFV;
        if (this.LIZIZ.LIZ == 1) {
            return;
        }
        this.LIZIZ.LIZ = 1;
        final PlayerTaskQueue playerTaskQueue = this.LIZLLL;
        playerTaskQueue.LIZIZ().post(new Runnable() { // from class: X.1E1p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                playerTaskQueue.LJFF = false;
                playerTaskQueue.LIZJ();
                PlayerTaskQueue playerTaskQueue2 = playerTaskQueue;
                for (AbstractC2278851E1o abstractC2278851E1o : playerTaskQueue2.LIZ) {
                    if (playerTaskQueue2.LIZIZ.contains(abstractC2278851E1o) && !abstractC2278851E1o.LIZIZ()) {
                        abstractC2278851E1o.LJI();
                    }
                }
            }
        });
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.LJ;
        if (interfaceC1662260tFV2 != null) {
            interfaceC1662260tFV2.resume();
        }
        if (this.LJII && (interfaceC1662260tFV = this.LJ) != null) {
            interfaceC1662260tFV.stop();
        }
        C1662270tFW c1662270tFW = this.LJFF;
        if (c1662270tFW != null) {
            c1662270tFW.resume();
        }
    }

    public final void LJIIL() {
        final PlayerTaskQueue playerTaskQueue = this.LIZLLL;
        playerTaskQueue.LJFF = true;
        playerTaskQueue.LJ = true;
        playerTaskQueue.LIZIZ().post(new Runnable() { // from class: X.1E1u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<AbstractC2278851E1o> it = playerTaskQueue.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
                ((ArrayList) playerTaskQueue.LIZ).clear();
                playerTaskQueue.LIZIZ.clear();
            }
        });
        while (true) {
            if (!(!playerTaskQueue.LIZIZ.isEmpty()) && !(!((ArrayList) playerTaskQueue.LIZ).isEmpty()) && playerTaskQueue.LIZJ.quitSafely()) {
                C1322350kPG.LIZIZ("PlayerTaskQueue", "task queue released");
                C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bgm_player_");
                sb.append(this.LIZ);
                String strRelease = StringBuilderCache.release(sb);
                c1681040tjn.getClass();
                C1681040tjn.LIZJ(strRelease);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bgv_player_");
                sb2.append(this.LIZ);
                C1681040tjn.LIZJ(StringBuilderCache.release(sb2));
                this.LJIIJ = null;
                C1322350kPG.LIZIZ("PlayerTaskQueue", "player released");
                return;
            }
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void dismissVolatileComponent() {
        C2277701Dyn c2277701DynLIZIZ;
        List<C2277641Dyh> listLIZIZ;
        C1E22 cover;
        if (this.LIZIZ.LJIILLIIL) {
            return;
        }
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LJI.invoke();
        if (interfaceC2278951E1yInvoke != null && (cover = interfaceC2278951E1yInvoke.getCover()) != null) {
            cover.setVisible(false, true);
        }
        InterfaceC2278951E1y interfaceC2278951E1yInvoke2 = this.LJI.invoke();
        if (interfaceC2278951E1yInvoke2 != null) {
            interfaceC2278951E1yInvoke2.LIZJ("");
        }
        final PlayerTaskQueue playerTaskQueue = this.LIZLLL;
        final C2277641Dyh c2277641Dyh = null;
        playerTaskQueue.LIZIZ().post(new Runnable() { // from class: X.1E1z
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 1;

            @Override // java.lang.Runnable
            public final void run() {
                List<AbstractC2278851E1o> list = playerTaskQueue.LIZ;
                int i = this.b;
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((AbstractC2278851E1o) it.next()).LIZLLL(i);
                }
            }
        });
        if (this.LIZIZ.LIZJ == 0) {
            PlayerTaskQueue playerTaskQueue2 = this.LIZLLL;
            C2277581Dyb c2277581Dyb = this.LIZIZ.LIZLLL;
            if (c2277581Dyb != null && (c2277701DynLIZIZ = c2277581Dyb.LIZIZ()) != null && (listLIZIZ = c2277701DynLIZIZ.LIZIZ()) != null) {
                c2277641Dyh = (C2277641Dyh) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ);
            }
            playerTaskQueue2.LIZ(C2278751E1e.LIZ(c2277641Dyh, this.LJFF, this.LJI));
        }
        this.LIZIZ.LJIILLIIL = true;
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZ(InterfaceC1322340kPF interfaceC1322340kPF) {
        this.LJIIJ = interfaceC1322340kPF;
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIIIZZ(C2277641Dyh c2277641Dyh) {
        C1662270tFW c1662270tFW = this.LJFF;
        if (c1662270tFW != null) {
            this.LIZLLL.LIZ(C2278751E1e.LIZ(c2277641Dyh, c1662270tFW, this.LJI));
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIIZ(int i) {
        if (i != this.LIZIZ.LIZIZ && this.LIZIZ.LIZLLL != null) {
            this.LJIIIZ = true;
            this.LIZIZ.LIZIZ = i;
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZIZ(C1E01 c1e01) {
        boolean zAreEqual;
        C1662270tFW c1662270tFW;
        C2278791E1i c2278791E1i = this.LIZJ;
        if (c2278791E1i instanceof C2278791E1i) {
            zAreEqual = Intrinsics.areEqual(c1e01, c2278791E1i.LIZIZ);
        } else {
            zAreEqual = Intrinsics.areEqual(c1e01, c2278791E1i);
        }
        if (zAreEqual) {
            InterfaceC20091213cZ interfaceC20091213cZLIZ = this.LIZJ.LIZ();
            if (interfaceC20091213cZLIZ != null && (c1662270tFW = this.LJFF) != null) {
                c1662270tFW.LIZIZ(interfaceC20091213cZLIZ);
            }
            this.LIZJ = new C2278791E1i(this.LIZIZ, null);
            C1322350kPG.LIZIZ("BIND_VIEW_TAG", "unbind success");
            return;
        }
        C1322350kPG.LIZIZ("BIND_VIEW_TAG", "unbind failed");
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZJ(String str) {
        boolean z;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJ;
        if (interfaceC1662260tFV != null) {
            final PlayerTaskQueue playerTaskQueue = this.LIZLLL;
            final C1343830kxu c1343830kxu = new C1343830kxu(str, interfaceC1662260tFV);
            playerTaskQueue.getClass();
            if (!playerTaskQueue.LJ) {
                playerTaskQueue.LIZIZ().post(new Runnable() { // from class: X.1E20
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC2278851E1o abstractC2278851E1o = c1343830kxu;
                        PlayerTaskQueue queue = playerTaskQueue;
                        abstractC2278851E1o.getClass();
                        Intrinsics.checkNotNullParameter(queue, "queue");
                        abstractC2278851E1o.LIZJ = queue;
                        ((ArrayList) playerTaskQueue.LIZ).add(c1343830kxu);
                        playerTaskQueue.LIZJ();
                    }
                });
            }
            if (str == null) {
                z = true;
            } else {
                z = false;
            }
            this.LJII = z;
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void changeBGMVolume(float f) {
        InterfaceC1664750tJW configSetter;
        C2277551DyY c2277551DyYLIZJ;
        C2277641Dyh c2277641DyhLIZ;
        C2277581Dyb c2277581Dyb = this.LIZIZ.LIZLLL;
        if (c2277581Dyb != null && (c2277551DyYLIZJ = c2277581Dyb.LIZJ()) != null && (c2277641DyhLIZ = c2277551DyYLIZJ.LIZ()) != null) {
            c2277641DyhLIZ.LJII(Double.valueOf(f));
        }
        float f2 = this.LIZIZ.LJIIIIZZ * f;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJ;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.setVolume(f2, f2);
        }
    }

    public ConvContentPlayer(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = new C2278761E1f();
        this.LIZJ = new C2278791E1i(this.LIZIZ, null);
        this.LIZLLL = new PlayerTaskQueue(id);
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bgm_player_");
        sb.append(id);
        String strRelease = StringBuilderCache.release(sb);
        c1681040tjn.getClass();
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(strRelease);
        this.LJ = interfaceC1662260tFVLIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bgv_player_");
        sb2.append(id);
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ2 = C1681040tjn.LIZIZ(StringBuilderCache.release(sb2));
        C1662270tFW c1662270tFW = interfaceC1662260tFVLIZIZ2 != null ? new C1662270tFW(interfaceC1662260tFVLIZIZ2) : null;
        this.LJFF = c1662270tFW;
        IPlayListener iPlayListener = new IPlayListener() { // from class: X.0kPE
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                IPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                IPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                IPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                IPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                IPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                IPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                IPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                IPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                IPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                IPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final /* synthetic */ void onPreRenderReady(String str) {
                OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                IPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                IPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                IPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                IPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                IPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlaying(String str) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPlaying ");
                sb3.append(str);
                C1322350kPG.LIZIZ("BG_PLAYER", StringBuilderCache.release(sb3));
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPlayFailed ");
                sb3.append(mediaError);
                C1322350kPG.LIZ("BG_PLAYER", StringBuilderCache.release(sb3));
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                InterfaceC1322340kPF interfaceC1322340kPF = this.a.LJIIJ;
                if (interfaceC1322340kPF != null) {
                    interfaceC1322340kPF.LIZ();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onRenderFirstFrame ");
                sb3.append(str);
                C1322350kPG.LIZIZ("BG_PLAYER", StringBuilderCache.release(sb3));
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                IPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }
        };
        IPlayListener iPlayListener2 = new IPlayListener() { // from class: X.0kPH
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                IPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                IPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                IPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                IPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str) {
                IPlayListener.CC.$default$onPlayCompleted(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                IPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                IPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                IPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                IPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                IPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final /* synthetic */ void onPreRenderReady(String str) {
                OnPreRenderListener.CC.$default$onPreRenderReady(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                IPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                IPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                IPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                IPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlaying(String str) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPlaying ");
                sb3.append(str);
                C1322350kPG.LIZIZ("BGMTask", StringBuilderCache.release(sb3));
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPreparePlay(String str) {
                IPlayListener.CC.$default$onPreparePlay(this, str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPreparePlay ");
                sb3.append(str);
                C1322350kPG.LIZIZ("BGMTask", StringBuilderCache.release(sb3));
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPrepare(String str) {
                IPlayListener.CC.$default$onPlayPrepare(this, str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPlayPrepare ");
                sb3.append(str);
                C1322350kPG.LIZIZ("BGMTask", StringBuilderCache.release(sb3));
                ConvContentPlayer convContentPlayer = this.a;
                convContentPlayer.LJIIJ(convContentPlayer.LIZIZ.LJIIIIZZ);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onPlayFailed e:");
                sb3.append(mediaError);
                C1322350kPG.LIZ("BGMTask", StringBuilderCache.release(sb3));
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onRenderFirstFrame ");
                sb3.append(str);
                C1322350kPG.LIZIZ("BGMTask", StringBuilderCache.release(sb3));
            }
        };
        this.LJI = new ALambdaS880S0100000_49(this, 67);
        if (c1662270tFW != null) {
            c1662270tFW.LIZIZ.add(iPlayListener);
        }
        if (interfaceC1662260tFVLIZIZ != null) {
            interfaceC1662260tFVLIZIZ.LJIIIZ(iPlayListener2);
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIJ(float f) {
        C2277581Dyb c2277581Dyb;
        Number numberLJ;
        C2277701Dyn c2277701DynLIZIZ;
        C2277641Dyh c2277641DyhLIZ;
        InterfaceC1664750tJW configSetter;
        C2277551DyY c2277551DyYLIZJ;
        C2277641Dyh c2277641DyhLIZ2;
        this.LIZIZ.LJIIIIZZ = f;
        C2277581Dyb c2277581Dyb2 = this.LIZIZ.LIZLLL;
        if ((c2277581Dyb2 == null || (c2277551DyYLIZJ = c2277581Dyb2.LIZJ()) == null || (c2277641DyhLIZ2 = c2277551DyYLIZJ.LIZ()) == null || (numberLJ = c2277641DyhLIZ2.LJ()) == null) && ((c2277581Dyb = this.LIZIZ.LIZLLL) == null || (c2277701DynLIZIZ = c2277581Dyb.LIZIZ()) == null || (c2277641DyhLIZ = c2277701DynLIZIZ.LIZ()) == null || (numberLJ = c2277641DyhLIZ.LJ()) == null)) {
            numberLJ = 0;
        }
        float fFloatValue = this.LIZIZ.LJIIIIZZ * numberLJ.floatValue();
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJ;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.setVolume(fFloatValue, fFloatValue);
        }
    }

    public final void LJIIJJI(C2277581Dyb c2277581Dyb) {
        InterfaceC1664750tJW configSetter;
        C2277551DyY c2277551DyYLIZJ;
        C2277561DyZ c2277561DyZLIZIZ;
        C2277641Dyh c2277641DyhLIZ;
        Map<String, ? extends Object> mapLJ;
        if (this.LIZIZ.LIZJ == 0) {
            C2278791E1i c2278791E1i = this.LIZJ;
            c2278791E1i.getClass();
            C2278771E1g c2278771E1g = new C2278771E1g(c2278791E1i);
            C2277701Dyn c2277701DynLIZIZ = c2277581Dyb.LIZIZ();
            if (c2277701DynLIZIZ != null) {
                mapLJ = c2277701DynLIZIZ.LJ();
            } else {
                mapLJ = null;
            }
            c2278771E1g.LIZ(mapLJ);
        }
        if (this.LIZIZ.LIZJ == 1 && (c2277551DyYLIZJ = c2277581Dyb.LIZJ()) != null && (c2277561DyZLIZIZ = c2277551DyYLIZJ.LIZIZ()) != null && (c2277641DyhLIZ = c2277561DyZLIZIZ.LIZ()) != null && c2277641DyhLIZ.LIZ() == 3) {
            this.LIZJ.updateBackground(c2277641DyhLIZ.LIZIZ(), 3);
        }
        float fLIZ = this.LIZIZ.LJIIIIZZ * this.LIZIZ.LIZ();
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJ;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.setVolume(fLIZ, fLIZ);
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJI(InterfaceC2278951E1y viewImpl) {
        C1E22 cover;
        C1E22 cover2;
        C1E26 c1e26LIZIZ;
        C1E23 openingChatView;
        C1E23 openingChatView2;
        C1662270tFW c1662270tFW;
        Intrinsics.checkNotNullParameter(viewImpl, "viewImpl");
        if (this.LIZJ.LIZIZ == null) {
            C1322350kPG.LIZIZ("BIND_VIEW_TAG", "first bind");
            this.LIZJ = new C2278791E1i(this.LIZIZ, viewImpl);
        } else {
            C1322350kPG.LIZIZ("BIND_VIEW_TAG", "rebind");
            this.LJIIIIZZ = new WeakReference<>(this.LIZJ.LIZIZ);
            this.LIZJ = new C2278791E1i(this.LIZIZ, viewImpl);
        }
        C2278761E1f state = this.LIZIZ;
        InterfaceC20091213cZ interfaceC20091213cZLIZ = viewImpl.LIZ();
        if (interfaceC20091213cZLIZ != null && (c1662270tFW = this.LJFF) != null) {
            c1662270tFW.LJ(interfaceC20091213cZLIZ);
        }
        Intrinsics.checkNotNullParameter(state, "state");
        viewImpl.updateBackground(state.LJIILIIL, state.LJIILJJIL);
        if (state.LJ) {
            viewImpl.LIZIZ();
        }
        viewImpl.LIZJ(state.LJIIL);
        if (state.LJFF && (openingChatView2 = viewImpl.getOpeningChatView()) != null) {
            openingChatView2.LIZJ();
        }
        if (state.LJI && (openingChatView = viewImpl.getOpeningChatView()) != null) {
            openingChatView.LJFF();
        }
        C1E23 openingChatView3 = viewImpl.getOpeningChatView();
        if (openingChatView3 != null) {
            openingChatView3.setVisible(state.LJII);
        }
        if (state.LJIIJJI.length() > 0) {
            C1E23 openingChatView4 = viewImpl.getOpeningChatView();
            if (openingChatView4 != null) {
                openingChatView4.LJI(state.LJIIJJI);
            }
            C1E23 openingChatView5 = viewImpl.getOpeningChatView();
            if (openingChatView5 != null && (c1e26LIZIZ = openingChatView5.LIZIZ()) != null) {
                c1e26LIZIZ.setVisibility(0);
            }
        }
        C1E23 openingChatView6 = viewImpl.getOpeningChatView();
        if (openingChatView6 != null) {
            openingChatView6.LIZLLL(state.LJIIIIZZ);
        }
        C1E22 cover3 = viewImpl.getCover();
        if ((cover3 == null || state.LJIIIZ != cover3.isVisible()) && (cover = viewImpl.getCover()) != null) {
            cover.setVisible(state.LJIIIZ, false);
        }
        Map<String, ? extends Object> map = state.LJIIJ;
        if (map != null && (cover2 = viewImpl.getCover()) != null) {
            cover2.LIZ(map);
        }
    }

    @Override // X.InterfaceC2277611Dye
    public final boolean LJ(C2277641Dyh c2277641Dyh, int i) {
        if (i < this.LIZIZ.LJIILL) {
            ALogger.i("ContentPlayer", "can not switch to previous chapter!!");
            return false;
        }
        LJIIIIZZ(c2277641Dyh);
        this.LIZIZ.LJIILL = i;
        return true;
    }

    @Override // X.InterfaceC2277611Dye
    public final synchronized void LJII(C2277581Dyb playerContent, int i) {
        List<? extends AbstractC2278851E1o> listEmptyList;
        Intrinsics.checkNotNullParameter(playerContent, "playerContent");
        int i2 = 1;
        if (this.LIZIZ.LIZLLL == null) {
            this.LIZIZ.LIZLLL = playerContent;
            this.LIZIZ.LIZIZ = i;
            C2278761E1f c2278761E1f = this.LIZIZ;
            if (playerContent.LIZJ() == null) {
                if (playerContent.LIZIZ() != null) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
            }
            c2278761E1f.LIZJ = i2;
            LJIIJJI(playerContent);
            if (playerContent.LIZJ() != null) {
                listEmptyList = C2278751E1e.LIZJ(this.LIZ, playerContent, this.LIZIZ, this.LJ, this.LJFF, this.LJI);
            } else if (playerContent.LIZIZ() != null) {
                listEmptyList = C2278751E1e.LIZIZ(this.LIZ, playerContent, this.LIZIZ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
            } else {
                AFLambdaS347S0000000_49 run = AFLambdaS347S0000000_49.get$arr$(32);
                Intrinsics.checkNotNullParameter(run, "run");
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.LIZLLL.LIZ(listEmptyList);
            return;
        }
        AFLambdaS347S0000000_49 run2 = AFLambdaS347S0000000_49.get$arr$(31);
        Intrinsics.checkNotNullParameter(run2, "run");
    }
}
