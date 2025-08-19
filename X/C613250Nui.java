package X;

import android.graphics.Rect;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613250Nui extends AbstractC611490Nrs<ECVideoModel> {
    public final ECVideoPlayerView c;
    public boolean d;
    public final InterfaceC613480Nv5 e;
    public ECVideoModel f;
    public Long g;
    public InterfaceC611610Ns4 h;
    public final C15VQ i;

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.h;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        this.c.stop();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        if (!this.c.isPaused()) {
            this.c.pause();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        boolean zS = s();
        if (zS) {
            this.c.resume();
        }
        return zS;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return C337620D5h.LJIIIIZZ(Boolean.valueOf(this.c.isPaused()));
    }

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        if (C613310Nuo.LIZ(this.c)) {
            return null;
        }
        Rect rect = new Rect();
        if (!this.c.getGlobalVisibleRect(rect)) {
            return null;
        }
        return rect;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        if (!this.c.isPlaying() && !this.c.isLoading() && !this.c.isPreparing()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        ECVideoModel eCVideoModel = this.f;
        if (eCVideoModel != null) {
            ECVideoPlayerView eCVideoPlayerView = this.c;
            eCVideoPlayerView.ensurePlayerReady();
            eCVideoPlayerView.loop(this.d);
            eCVideoPlayerView.registerPlayerListener(this.i);
            eCVideoPlayerView.stop();
            eCVideoPlayerView.bindVideoModel(eCVideoModel);
            if (this.a != null) {
                eCVideoPlayerView.mute(!r0.invoke().booleanValue());
            }
            eCVideoPlayerView.play();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.h = c611450Nro;
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        if (!C596670NLq.LIZ(visibleArea, this.c)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.15VQ] */
    public C613250Nui(ECVideoPlayerView videoView, Function0 function0, C613300Nun coverVisibilityListener) {
        super(function0);
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(coverVisibilityListener, "coverVisibilityListener");
        this.c = videoView;
        this.d = true;
        this.e = coverVisibilityListener;
        this.i = new IECPlayListener() { // from class: X.15VQ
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

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayStop(String str) {
                IECPlayListener.DefaultImpls.onPlayStop(this, str);
                this.a.e.LL(0);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlaying(String str) {
                IECPlayListener.DefaultImpls.onPlaying(this, str);
                this.a.e.LL(8);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayCompleted(String str) {
                InterfaceC611610Ns4 interfaceC611610Ns4;
                IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                this.a.e.LL(0);
                C613250Nui c613250Nui = this.a;
                if (!c613250Nui.d && (interfaceC611610Ns4 = c613250Nui.h) != null) {
                    interfaceC611610Ns4.LIZLLL(c613250Nui);
                }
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
            public final void onPlayCompleted(String str, int i) {
                IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
                IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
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
            public final void onPlayFailed(String str, Integer num) {
                IECPlayListener.DefaultImpls.onPlayFailed(this, str, num);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onRetryOnError(String str, Integer num) {
                IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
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
                this.a.g = Long.valueOf(j);
                InterfaceC613340Nur interfaceC613340Nur = this.a.b;
                if (interfaceC613340Nur != null) {
                    interfaceC613340Nur.LIZ(j, j2);
                }
            }
        };
    }
}
