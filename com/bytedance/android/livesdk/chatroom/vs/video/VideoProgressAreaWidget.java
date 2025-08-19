package com.bytedance.android.livesdk.chatroom.vs.video;

import X.C1750706mc;
import X.InterfaceC1828106z6;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.vs.video.VideoProgressAreaWidget;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VideoProgressAreaWidget extends LiveRecyclableWidget {
    public VideoContext a;
    public long e;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 307));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 308));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 309));
    public long f = -1;
    public final C1750706mc g = new IVideoPlayListener.Stub() { // from class: X.06mc
        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
            if (videoStateInquirer != null) {
                i = videoStateInquirer.getCurrentPosition();
            }
            VideoProgressAreaWidget videoProgressAreaWidget = this.a;
            if (videoStateInquirer != null) {
                i2 = videoStateInquirer.getDuration();
            }
            videoProgressAreaWidget.e = i2;
            VideoProgressAreaWidget videoProgressAreaWidget2 = this.a;
            videoProgressAreaWidget2.Ig(i, Long.valueOf(videoProgressAreaWidget2.e));
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4168;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        VideoContext videoContext = this.a;
        if (videoContext != null) {
            videoContext.unregisterVideoPlayListener(this.g);
        }
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        this.a = videoContext;
        if (videoContext != null) {
            videoContext.registerVideoPlayListener(this.g);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((PlayerSeekBar) value).setOnSSSeekBarChangeListener(new InterfaceC1828106z6() { // from class: X.06mb
            @Override // X.InterfaceC1828106z6
            public final void E2(PlayerSeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            }

            @Override // X.InterfaceC1828106z6
            public final void LLLIIII() {
            }

            @Override // X.InterfaceC1828106z6
            public final void i5(PlayerSeekBar seekBar, C1827406yz vsSeekBarMark) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                Intrinsics.checkNotNullParameter(vsSeekBarMark, "vsSeekBarMark");
            }

            @Override // X.InterfaceC1828106z6
            public final void q7(PlayerSeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                C06ZM.LIZIZ(this.a.dataCenter, "livesdk_vs_right_video_progress_bar_slide", null);
            }

            @Override // X.InterfaceC1828106z6
            public final void t0(PlayerSeekBar seekBar, C1827406yz c1827406yz) {
                VideoContext videoContext;
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                VideoContext videoContext2 = this.a.a;
                if (videoContext2 != null && videoContext2.isPlayCompleted() && (videoContext = this.a.a) != null) {
                    videoContext.play();
                }
                VideoProgressAreaWidget videoProgressAreaWidget = this.a;
                VideoContext videoContext3 = videoProgressAreaWidget.a;
                if (videoContext3 != null) {
                    videoContext3.seekTo(videoProgressAreaWidget.f);
                }
                this.a.f = -1L;
            }

            @Override // X.InterfaceC1828106z6
            public final void sc(PlayerSeekBar seekBar, boolean z, C1827406yz c1827406yz) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            }

            @Override // X.InterfaceC1828106z6
            public final void P0(PlayerSeekBar seekBar, float f, boolean z, float f2) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                if (z) {
                    VideoProgressAreaWidget videoProgressAreaWidget = this.a;
                    long j = (long) ((videoProgressAreaWidget.e * f) / 100);
                    videoProgressAreaWidget.f = j;
                    videoProgressAreaWidget.Ig(j, null);
                }
            }
        });
    }

    public final void Ig(long j, Long l) {
        boolean z;
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(TimeUtil.milliSecondsToHours(j, false));
        if (l != null) {
            l.longValue();
            if (this.containerView.getAlpha() > 0.0f) {
                z = true;
            } else {
                z = false;
            }
            Object value2 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((PlayerSeekBar) value2).LJIIJJI(j, l.longValue(), false, 0L, z);
            if (l.longValue() > 0) {
                Object value3 = this.d.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((TextView) value3).setText(TimeUtil.milliSecondsToHours(l.longValue(), false));
            }
        }
    }
}
