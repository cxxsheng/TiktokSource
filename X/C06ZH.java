package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.view.PlayPauseView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.06ZH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06ZH extends LiveRecyclableWidget {
    public PlayPauseView a;
    public VideoContext c;
    public CompositeDisposable b = new CompositeDisposable();
    public final C1679106b4 d = new IVideoPlayListener.Stub() { // from class: X.06b4
        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            this.a.Ig(false);
        }

        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            this.a.Ig(false);
        }

        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            this.a.Ig(true);
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d41ec;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.b.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        VideoContext videoContext = this.c;
        if (videoContext != null) {
            videoContext.unregisterVideoPlayListener(this.d);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yct);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.a = (PlayPauseView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        this.c = videoContext;
        if (videoContext != null) {
            videoContext.registerVideoPlayListener(this.d);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.b = new CompositeDisposable();
        PlayPauseView playPauseView = this.a;
        if (playPauseView != null) {
            playPauseView.LIZ();
            playPauseView.setProgress(0.0f);
            playPauseView.f6370m = true;
        }
        VideoContext videoContext = this.c;
        if (videoContext != null && !videoContext.isPlaying()) {
            Ig(false);
        }
    }

    public final void Ig(boolean z) {
        PlayPauseView playPauseView;
        PlayPauseView playPauseView2;
        if (z) {
            LiveAccessibilityHelper.LIZIZ(this.a, "暂停", true);
            PlayPauseView playPauseView3 = this.a;
            if (playPauseView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playPauseView3, new ACListenerS41S0100000_3(this, 161));
            }
            PlayPauseView playPauseView4 = this.a;
            if (playPauseView4 != null && !playPauseView4.getPlayStatus() && (playPauseView2 = this.a) != null) {
                playPauseView2.LIZJ();
                return;
            }
            return;
        }
        LiveAccessibilityHelper.LIZIZ(this.a, "播放", true);
        PlayPauseView playPauseView5 = this.a;
        if (playPauseView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playPauseView5, new ACListenerS41S0100000_3(this, 162));
        }
        PlayPauseView playPauseView6 = this.a;
        if (playPauseView6 == null || !playPauseView6.getPlayStatus() || (playPauseView = this.a) == null) {
            return;
        }
        playPauseView.LIZIZ();
    }
}
