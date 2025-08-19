package X;

import com.bytedance.android.format.player.task.PlayerTaskQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343820kxt extends AbstractC2278851E1o {
    public final C1662270tFW LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Function0<InterfaceC2278951E1y> LJI;
    public boolean LJII;
    public final InterfaceC20076613aD LJIIIIZZ;
    public final C1322370kPI LJIIIZ;

    @Override // X.AbstractC2278851E1o
    public final boolean LIZIZ() {
        if (this.LJFF) {
            return false;
        }
        return this.LJII;
    }

    @Override // X.AbstractC2278851E1o
    public final void LJFF() {
        super.LJFF();
        C1662270tFW c1662270tFW = this.LIZLLL;
        C1322370kPI listener = this.LJIIIZ;
        c1662270tFW.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        c1662270tFW.LIZIZ.remove(listener);
    }

    @Override // X.AbstractC2278851E1o
    public final void LJII() {
        InterfaceC2278951E1y interfaceC2278951E1yInvoke;
        if (this.LJIIIIZZ == null) {
            this.LIZLLL.stop();
            this.LJII = true;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying call play ");
        sb.append(this.LJ);
        C1322350kPG.LIZIZ("BG_PLAYER", StringBuilderCache.release(sb));
        this.LJII = false;
        Function0<InterfaceC2278951E1y> function0 = this.LJI;
        if (function0 != null && (interfaceC2278951E1yInvoke = function0.invoke()) != null) {
            interfaceC2278951E1yInvoke.updateBackground(this.LJ, 2);
        }
        this.LIZLLL.LIZ(this.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kPI, java.lang.Object] */
    public C1343820kxt(C1662270tFW player, String str, boolean z, Function0<? extends InterfaceC2278951E1y> function0) {
        InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest;
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZLLL = player;
        this.LJ = str;
        this.LJFF = z;
        this.LJI = function0;
        if (str != null) {
            SimDataBuilder simDataBuilder = new SimDataBuilder();
            simDataBuilder.setSourceID(str);
            C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
            c20121713hUCreatePlayItem.LIZIZ(str);
            PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
            playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
            playerOptionsBuilderPlayerOptions.setLoop(z);
            interfaceC20076613aDBuildIPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
        } else {
            interfaceC20076613aDBuildIPlayRequest = null;
        }
        this.LJIIIIZZ = interfaceC20076613aDBuildIPlayRequest;
        ?? r1 = new IPlayListener() { // from class: X.0kPI
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedPercent(String str2, long j, int i) {
                IPlayListener.CC.$default$onBufferedPercent(this, str2, j, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str2, long j) {
                IPlayListener.CC.$default$onBufferedTimeMs(this, str2, j);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z2) {
                IPlayListener.CC.$default$onBuffering(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onBuffering(boolean z2) {
                IPlayListener.CC.$default$onBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str2, boolean z2) {
                IPlayListener.CC.$default$onCompleteLoaded(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z2) {
                IPlayListener.CC.$default$onDecoderBuffering(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                IPlayListener.CC.$default$onDecoderBuffering(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPausePlay(String str2) {
                IPlayListener.CC.$default$onPausePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompleted(String str2, int i) {
                IPlayListener.CC.$default$onPlayCompleted(this, str2, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                IPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                IPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPause(String str2) {
                IPlayListener.CC.$default$onPlayPause(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayPrepare(String str2) {
                IPlayListener.CC.$default$onPlayPrepare(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                IPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2) {
                IPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayRelease(String str2) {
                IPlayListener.CC.$default$onPlayRelease(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str2) {
                IPlayListener.CC.$default$onPlayStop(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                IPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPlaying(String str2) {
                IPlayListener.CC.$default$onPlaying(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final /* synthetic */ void onPreRenderReady(String str2) {
                OnPreRenderListener.CC.$default$onPreRenderReady(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onPreparePlay(String str2) {
                IPlayListener.CC.$default$onPreparePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                IPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                IPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onResumePlay(String str2) {
                IPlayListener.CC.$default$onResumePlay(this, str2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                IPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekEnd(String str2, boolean z2) {
                IPlayListener.CC.$default$onSeekEnd(this, str2, z2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onSeekStart(String str2, int i, float f) {
                IPlayListener.CC.$default$onSeekStart(this, str2, i, f);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                IPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str2, int i, int i2) {
                IPlayListener.CC.$default$onVideoSizeChanged(this, str2, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayCompleted ");
                sb.append(str2);
                sb.append('}');
                C1322350kPG.LIZIZ("BG_PLAYER", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(str2, this.a.LJ)) {
                    C1343820kxt c1343820kxt = this.a;
                    c1343820kxt.LJII = true;
                    PlayerTaskQueue playerTaskQueue = c1343820kxt.LIZJ;
                    if (playerTaskQueue != null) {
                        playerTaskQueue.LIZJ();
                    }
                }
            }
        };
        this.LJIIIZ = r1;
        player.getClass();
        player.LIZIZ.add(r1);
    }
}
