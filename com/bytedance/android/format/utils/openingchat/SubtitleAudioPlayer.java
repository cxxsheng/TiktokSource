package com.bytedance.android.format.utils.openingchat;

import X.AbstractC20181913rC;
import X.C1322380kPJ;
import X.C1681040tjn;
import X.C20121713hU;
import X.InterfaceC1343810kxs;
import X.InterfaceC1662260tFV;
import X.InterfaceC1664750tJW;
import X.InterfaceC20076613aD;
import X.InterfaceC20181713rA;
import X.InterfaceC20181813rB;
import Y.AComparatorS809S0100000_28;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.utils.openingchat.SubtitleAudioPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SubtitleAudioPlayer extends AbstractC20181913rC {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LIZJ;
    public final List<InterfaceC20181713rA> LIZLLL;
    public final String LJ;
    public final InterfaceC20076613aD LJFF;
    public final PriorityQueue<InterfaceC20181713rA> LJI;
    public InterfaceC1662260tFV LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final int LJIIJJI;

    @Override // X.AbstractC20181913rC
    public final void LIZ() {
        InterfaceC1664750tJW configSetter;
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJII;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.setVolume(0.0f, 0.0f);
        }
    }

    @Override // X.AbstractC20181913rC
    public final void LIZIZ() {
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJII;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.pause();
        }
        LIZ();
        C1322380kPJ.LIZ("call paused");
        QmiHandler.removeMessages2(this.LJIIJ, this.LJIIJJI);
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prev-audio-");
        sb.append(this.LIZJ);
        sb.append('-');
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC20181913rC
    public final void LIZJ() {
        QmiHandler.removeMessages2(this.LJIIJ, this.LJIIJJI);
        LIZ();
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJII;
        if (interfaceC1662260tFV != null) {
            interfaceC1662260tFV.release();
        }
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        String strLJ = LJ();
        c1681040tjn.getClass();
        C1681040tjn.LIZJ(strLJ);
        this.LJII = null;
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Override // X.AbstractC20181913rC
    public final void LIZLLL() {
        InterfaceC1343810kxs playState;
        Integer numValueOf;
        InterfaceC1662260tFV interfaceC1662260tFV;
        InterfaceC1664750tJW configSetter;
        if (this.LJIIIIZZ) {
            return;
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.LJII;
        if (interfaceC1662260tFV2 != null && (configSetter = interfaceC1662260tFV2.getConfigSetter()) != null) {
            configSetter.setVolume(1.0f, 1.0f);
        }
        InterfaceC1662260tFV interfaceC1662260tFV3 = this.LJII;
        if (interfaceC1662260tFV3 != null && (playState = interfaceC1662260tFV3.getPlayState()) != null && (numValueOf = Integer.valueOf(playState.getState())) != null) {
            if (numValueOf.intValue() == 0) {
                InterfaceC1662260tFV interfaceC1662260tFV4 = this.LJII;
                if (interfaceC1662260tFV4 != null) {
                    interfaceC1662260tFV4.LIZ(this.LJFF);
                }
            } else if (numValueOf.intValue() == 2) {
                InterfaceC1662260tFV interfaceC1662260tFV5 = this.LJII;
                if (interfaceC1662260tFV5 != null) {
                    interfaceC1662260tFV5.resume();
                }
            } else if (numValueOf.intValue() == 5 && (interfaceC1662260tFV = this.LJII) != null) {
                interfaceC1662260tFV.resume();
            }
        }
        Message messageObtainMessage = this.LJIIJ.obtainMessage(this.LJIIJJI);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        this.LJIIJ.sendMessageDelayed(messageObtainMessage, 50L);
    }

    public final synchronized void LJFF(long j) {
        String text;
        String text2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerSubtitleCallback ");
        sb.append(j);
        C1322380kPJ.LIZ(StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(this.LJIIJ, this.LJIIJJI);
        while ((!this.LJI.isEmpty()) && ((InterfaceC20181713rA) CollectionsKt___CollectionsKt.first(this.LJI)).getTimestamp() <= j) {
            InterfaceC20181713rA interfaceC20181713rAPoll = this.LJI.poll();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("append item ");
            if (interfaceC20181713rAPoll == null) {
                text = null;
            } else {
                text = interfaceC20181713rAPoll.getText();
            }
            sb2.append(text);
            C1322380kPJ.LIZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LJIIIZ);
            if (interfaceC20181713rAPoll == null || (text2 = interfaceC20181713rAPoll.getText()) == null) {
                text2 = "";
            }
            sb3.append(text2);
            this.LJIIIZ = StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("end ");
        sb4.append(j);
        C1322380kPJ.LIZ(StringBuilderCache.release(sb4));
        InterfaceC20181813rB interfaceC20181813rB = this.LIZ;
        if (interfaceC20181813rB != null) {
            interfaceC20181813rB.LIZ(this.LJIIIZ);
        }
        if ((!this.LJI.isEmpty()) && !this.LJIIIIZZ) {
            Message messageObtainMessage = this.LJIIJ.obtainMessage(this.LJIIJJI);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            this.LJIIJ.sendMessageDelayed(messageObtainMessage, 50L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubtitleAudioPlayer(String url, List<? extends InterfaceC20181713rA> subtitles, String id) {
        InterfaceC1664750tJW configSetter;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZJ = url;
        this.LIZLLL = subtitles;
        this.LJ = id;
        SimDataBuilder simDataBuilder = new SimDataBuilder();
        simDataBuilder.setSourceID(url);
        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
        c20121713hUCreatePlayItem.LIZIZ(url);
        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
        playerOptionsBuilderPlayerOptions.setMediaType(MediaType.AUDIO);
        playerOptionsBuilderPlayerOptions.setLoop(false);
        InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
        this.LJFF = interfaceC20076613aDBuildIPlayRequest;
        PriorityQueue<InterfaceC20181713rA> priorityQueue = new PriorityQueue<>(new AComparatorS809S0100000_28(AFLambdaS454S0000000_40.get$arr$(0), 0));
        this.LJI = priorityQueue;
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        String strLJ = LJ();
        c1681040tjn.getClass();
        InterfaceC1662260tFV interfaceC1662260tFVLIZIZ = C1681040tjn.LIZIZ(strLJ);
        this.LJII = interfaceC1662260tFVLIZIZ;
        if (interfaceC1662260tFVLIZIZ != null) {
            interfaceC1662260tFVLIZIZ.LJIIIZ(new IPlayListener() { // from class: X.0kPL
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

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final /* synthetic */ void onPlaying(String str) {
                    IPlayListener.CC.$default$onPlaying(this, str);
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
                public final void onPausePlay(String str) {
                    InterfaceC1322410kPM interfaceC1322410kPM = this.a.LIZIZ;
                    if (interfaceC1322410kPM != null) {
                        interfaceC1322410kPM.LJJIFFI();
                    }
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onResumePlay(String str) {
                    InterfaceC1322410kPM interfaceC1322410kPM = this.a.LIZIZ;
                    if (interfaceC1322410kPM != null) {
                        interfaceC1322410kPM.LJJIJIL();
                    }
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayCompleted(String str) {
                    C1322380kPJ.LIZ("call onPlayCompleted");
                    InterfaceC1322410kPM interfaceC1322410kPM = this.a.LIZIZ;
                    if (interfaceC1322410kPM != null) {
                        interfaceC1322410kPM.LJJIJL();
                    }
                    this.a.LJFF(Long.MAX_VALUE);
                    this.a.LJIIIIZZ = true;
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayFailed(String str, MediaError mediaError) {
                    IPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    InterfaceC1322410kPM interfaceC1322410kPM = this.a.LIZIZ;
                    if (interfaceC1322410kPM != null) {
                        interfaceC1322410kPM.LJ();
                    }
                    SubtitleAudioPlayer subtitleAudioPlayer = this.a;
                    Message messageObtainMessage = subtitleAudioPlayer.LJIIJ.obtainMessage(subtitleAudioPlayer.LJIIJJI);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    subtitleAudioPlayer.LJIIJ.sendMessageDelayed(messageObtainMessage, 400L);
                }

                @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    C1322380kPJ.LIZ("call onPlayProgressChange");
                    this.a.LJFF(j);
                }
            });
        }
        priorityQueue.addAll(subtitles);
        InterfaceC1662260tFV interfaceC1662260tFV = this.LJII;
        if (interfaceC1662260tFV != null && (configSetter = interfaceC1662260tFV.getConfigSetter()) != null) {
            configSetter.setVolume(1.0f, 1.0f);
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.LJII;
        if (interfaceC1662260tFV2 != null) {
            interfaceC1662260tFV2.LJIIJ(interfaceC20076613aDBuildIPlayRequest);
        }
        this.LJIIIZ = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.13r9
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message it) {
                long currentPosition;
                InterfaceC1662260tFV interfaceC1662260tFV3;
                InterfaceC1343810kxs playState;
                InterfaceC20180213qv videoInfoProvider;
                Intrinsics.checkNotNullParameter(it, "it");
                int i = it.what;
                SubtitleAudioPlayer subtitleAudioPlayer = this.a;
                if (i != subtitleAudioPlayer.LJIIJJI) {
                    return false;
                }
                InterfaceC1662260tFV interfaceC1662260tFV4 = subtitleAudioPlayer.LJII;
                if (interfaceC1662260tFV4 != null && (videoInfoProvider = interfaceC1662260tFV4.getVideoInfoProvider()) != null) {
                    currentPosition = videoInfoProvider.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                SubtitleAudioPlayer subtitleAudioPlayer2 = this.a;
                if (!subtitleAudioPlayer2.LJIIIIZZ && (interfaceC1662260tFV3 = subtitleAudioPlayer2.LJII) != null && (playState = interfaceC1662260tFV3.getPlayState()) != null && playState.isPlaying() && currentPosition > 0) {
                    this.a.LJFF(currentPosition);
                }
                return true;
            }
        });
        QmiHandler.setName2(transmitHandler, "SubtitleAudioPlayer_<init>_mainHandler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = 11280102;
    }
}
