package com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress;

import X.C06YB;
import X.C12IP;
import X.C1718006hL;
import X.C1830406zT;
import X.InterfaceC1716706h8;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ThumbProcessWidget extends LiveRecyclableWidget implements InterfaceC1716706h8 {
    public IReplayInnerProgressService a;
    public C1718006hL b;
    public C06YB c;
    public ThumbProcessViewHolder e;
    public ReplayDataContext h;
    public C1830406zT d = new C1830406zT(new C12IP());
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 170));
    public CompositeDisposable g = new CompositeDisposable();

    @Override // X.InterfaceC1716706h8
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1716706h8
    public final void LJJIJL() {
    }

    @Override // X.InterfaceC1716706h8
    public final void LLIILZL() {
    }

    @Override // X.InterfaceC1716706h8
    public final void N9(boolean z) {
    }

    @Override // X.InterfaceC1716706h8
    public final void S() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4113;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.InterfaceC1716706h8
    public final void onPlayPause() {
    }

    @Override // X.InterfaceC1716706h8
    public final void onSeekStart() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        C1830406zT c1830406zT = this.d;
        if (c1830406zT != null) {
            c1830406zT.LIZ = null;
        }
        this.d = null;
    }

    @Override // X.InterfaceC1716706h8
    public final void onRenderStart() {
        VideoModel videoModel;
        TTVideoEngine videoEngine;
        VideoContext videoContext = VideoContext.getVideoContext(this.context);
        if (videoContext != null && (videoEngine = videoContext.getVideoEngine()) != null) {
            videoModel = videoEngine.getVideoModel();
        } else {
            videoModel = null;
        }
        ThumbProcessViewHolder thumbProcessViewHolder = this.e;
        if (thumbProcessViewHolder != null) {
            thumbProcessViewHolder.LJIILLIIL = videoModel;
            thumbProcessViewHolder.LJIIIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IReplayInnerProgressService iReplayInnerProgressService = this.a;
        if (iReplayInnerProgressService != null) {
            iReplayInnerProgressService.removeProgressChangeListener(this);
        }
        ThumbProcessViewHolder thumbProcessViewHolder = this.e;
        if (thumbProcessViewHolder != null) {
            ViewGroup viewGroup = thumbProcessViewHolder.LIZLLL;
            View view = thumbProcessViewHolder.LJFF;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            thumbProcessViewHolder.LJJI.dispose();
        }
        ThumbProcessViewHolder thumbProcessViewHolder2 = this.e;
        if (thumbProcessViewHolder2 != null) {
            View view2 = thumbProcessViewHolder2.LJFF;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                view2 = null;
            }
            UtilityKotlinExtentionsKt.LJII(view2);
        }
        IReplayInnerProgressService iReplayInnerProgressService2 = this.a;
        if (iReplayInnerProgressService2 != null) {
            iReplayInnerProgressService2.hideThumbProcessView();
        }
        this.e = null;
        this.g.dispose();
    }

    @Override // X.InterfaceC1716706h8
    public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
        Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r11) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress.ThumbProcessWidget.onLoad(java.lang.Object[]):void");
    }

    @Override // X.InterfaceC1716706h8
    public final void ye(float f, long j, boolean z) {
        TTVideoEngine videoEngine;
        ThumbProcessViewHolder thumbProcessViewHolder = this.e;
        VideoModel videoModel = null;
        if (thumbProcessViewHolder == null || thumbProcessViewHolder.LJIILLIIL == null) {
            VideoContext videoContext = VideoContext.getVideoContext(this.context);
            if (videoContext != null && (videoEngine = videoContext.getVideoEngine()) != null) {
                videoModel = videoEngine.getVideoModel();
            }
            ThumbProcessViewHolder thumbProcessViewHolder2 = this.e;
            if (thumbProcessViewHolder2 != null) {
                thumbProcessViewHolder2.LJIILLIIL = videoModel;
                thumbProcessViewHolder2.LJIIIZ();
            }
        }
    }
}
