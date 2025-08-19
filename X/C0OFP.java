package X;

import android.content.Context;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter;
import com.bytedance.android.shopping.api.playback.IECPlaybackVideoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OFP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFP {
    public final Context LIZ;
    public final IECPlaybackVideoView LIZIZ;
    public ExplainPlaybackVideoInfo LIZJ;
    public ECReplayVideo LIZLLL;
    public final boolean LJ;

    public final void LIZIZ() {
        C620210OEe.LIZIZ("VideoPlayBackPlayController", "pauseVideo");
        this.LIZIZ.pauseVideo();
    }

    public final void LIZLLL() {
        C620210OEe.LIZIZ("VideoPlayBackPlayController", "resumeVideo");
        this.LIZIZ.resumeVideo();
    }

    public final boolean LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPlaying:");
        sb.append(this.LIZIZ.isPlaying());
        C620210OEe.LIZIZ("VideoPlayBackPlayController", StringBuilderCache.release(sb));
        return this.LIZIZ.isPlaying();
    }

    public final void LIZJ(boolean z) {
        C620210OEe.LIZIZ("VideoPlayBackPlayController", BuildConfig.BUILD_TYPE);
        this.LIZIZ.release(z);
    }

    public final void LJ(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek:");
        sb.append(f);
        C620210OEe.LIZIZ("VideoPlayBackPlayController", StringBuilderCache.release(sb));
        this.LIZIZ.seek(f);
    }

    public final void LJFF(ExplainPlaybackVideoPresenter explainPlaybackVideoPresenter) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setECVideoListener:");
        sb.append(explainPlaybackVideoPresenter);
        C620210OEe.LIZIZ("VideoPlayBackPlayController", StringBuilderCache.release(sb));
        this.LIZIZ.setECVideoListener(explainPlaybackVideoPresenter);
    }

    public C0OFP(Context context, IECPlaybackVideoView playbackVideoView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playbackVideoView, "playbackVideoView");
        this.LIZ = context;
        this.LIZIZ = playbackVideoView;
        this.LJ = C620680OFz.LIZ();
    }
}
