package X;

import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.PlayerState;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15VR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VR implements IECPlayListener {
    public final InterfaceC1662260tFV a;
    public volatile PlayerState b;

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
        IECPlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onDecoderBuffering(boolean z) {
        IECPlayListener.DefaultImpls.onDecoderBuffering(this, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPausePlay(String str) {
        IECPlayListener.DefaultImpls.onPausePlay(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayCompleted(String str) {
        IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(Integer num) {
        IECPlayListener.DefaultImpls.onPlayFailed(this, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayPause(String str) {
        IECPlayListener.DefaultImpls.onPlayPause(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayPrepare(String str) {
        IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
        IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayRelease(String str) {
        IECPlayListener.DefaultImpls.onPlayRelease(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayStop(String str) {
        IECPlayListener.DefaultImpls.onPlayStop(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlaying(String str) {
        IECPlayListener.DefaultImpls.onPlaying(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPreparePlay(String str) {
        IECPlayListener.DefaultImpls.onPreparePlay(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrame(String str) {
        IECPlayListener.DefaultImpls.onRenderFirstFrame(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
        IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRenderReady(String str) {
        IECPlayListener.DefaultImpls.onRenderReady(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onResumePlay(String str) {
        IECPlayListener.DefaultImpls.onResumePlay(this, str);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(Integer num) {
        IECPlayListener.DefaultImpls.onRetryOnError(this, num);
    }

    public C15VR(InterfaceC1662260tFV player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.a = player;
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onSeekEnd(String str, boolean z) {
        IECPlayListener.DefaultImpls.onSeekEnd(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onBuffering(String str, boolean z) {
        IECPlayListener.DefaultImpls.onBuffering(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        IECPlayListener.DefaultImpls.onDecoderBuffering(this, str, z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayCompleted(String str, int i) {
        IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayFailed(String str, Integer num) {
        IECPlayListener.DefaultImpls.onPlayFailed(this, str, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onRetryOnError(String str, Integer num) {
        IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
        if (this.b == PlayerState.NEED_RELEASE) {
            if (ABManager.getInstance().getBooleanValue(true, "ec_player_listener_release_fix", 31744, false)) {
                this.a.LJIIIZ(null);
            }
            this.a.release();
            this.b = null;
            return;
        }
        this.b = PlayerState.STOPPED;
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onSeekStart(String str, int i, float f) {
        IECPlayListener.DefaultImpls.onSeekStart(this, str, i, f);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onVideoBitrateChanged(String str, String str2, int i) {
        IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str, i, i2);
    }

    @Override // com.bytedance.android.shopping.api.video.IECPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j, j2);
    }
}
