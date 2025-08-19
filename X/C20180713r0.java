package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20180713r0 implements IPlayListener {
    public final String a;
    public final InterfaceC1662220tFR b;
    public final Map<String, IPlayListener> c;

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        IPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onPlayPause(String str) {
        IPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onPlayStop(String str) {
        IPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* synthetic */ void onPreparePlay(String str) {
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
    public void onPausePlay(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPausePlay: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayCompleted(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompleted: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayCompletedFirstTime(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayCompletedFirstTime: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlaying(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayPrepare(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayPrepare: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayRelease(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayRelease: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlayRelease(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlaying(String str) {
        boolean zIsLoading;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying: ");
        sb.append(str);
        sb.append(", loading: ");
        InterfaceC1662220tFR interfaceC1662220tFR = this.b;
        if (interfaceC1662220tFR != null) {
            zIsLoading = interfaceC1662220tFR.isLoading();
        } else {
            zIsLoading = false;
        }
        sb.append(zIsLoading);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlaying(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public void onPreRenderReady(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreRenderReady: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPreRenderReady(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onResumePlay(String str) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResumePlay: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onResumePlay(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20180713r0(InterfaceC1662220tFR interfaceC1662220tFR, Map<String, ? extends IPlayListener> listenerMap) {
        Intrinsics.checkNotNullParameter(listenerMap, "listenerMap");
        this.b = interfaceC1662220tFR;
        this.c = listenerMap;
        this.a = "HorizonPlayListener";
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onBuffering(String str, boolean z) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBuffering: ");
        sb.append(str);
        sb.append(", ");
        sb.append(z);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayFailed(String str, MediaError mediaError) {
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFailed: ");
        sb.append(str);
        sb.append(", ");
        sb.append(mediaError);
        String strRelease = StringBuilderCache.release(sb);
        C1664120tIV.LIZ.getClass();
        ALog.w(str2, strRelease);
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlayFailed(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayStop(String str, JSONObject jSONObject) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStop: ");
        sb.append(str);
        sb.append(", ");
        sb.append(jSONObject);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onPlayStop(str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        boolean zIsLoading;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderFirstFrame: ");
        sb.append(str);
        sb.append(", loading: ");
        InterfaceC1662220tFR interfaceC1662220tFR = this.b;
        if (interfaceC1662220tFR != null) {
            zIsLoading = interfaceC1662220tFR.isLoading();
        } else {
            zIsLoading = false;
        }
        sb.append(zIsLoading);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onRetryOnError(String str, MediaError mediaError) {
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetryOnError: ");
        sb.append(str);
        sb.append(", ");
        sb.append(mediaError);
        String strRelease = StringBuilderCache.release(sb);
        C1664120tIV.LIZ.getClass();
        ALog.w(str2, strRelease);
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onRetryOnError(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onSeekEnd(String str, boolean z) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekEnd: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onPlayProgressChange(String str, long j, long j2) {
        IPlayListener iPlayListener;
        if (j >= 0 && (iPlayListener = this.c.get(str)) != null) {
            iPlayListener.onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onSeekStart(String str, int i, float f) {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSeekStart: ");
        sb.append(str);
        c1664120tIV.LIZ(str2, StringBuilderCache.release(sb));
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onSeekStart(str, i, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoBitrateChanged: ");
        sb.append(str);
        sb.append(", ");
        sb.append(iResolution);
        sb.append(' ');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        C1664120tIV.LIZ.getClass();
        ALog.w(str2, strRelease);
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onVideoBitrateChanged(str, iResolution, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public void onVideoSizeChanged(String str, int i, int i2) {
        String str2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged: ");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        C1664120tIV.LIZ.getClass();
        ALog.w(str2, strRelease);
        IPlayListener iPlayListener = this.c.get(str);
        if (iPlayListener != null) {
            iPlayListener.onVideoSizeChanged(str, i, i2);
        }
    }
}
