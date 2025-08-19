package X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674120tYd extends BaseFeedPlayerView {
    public final ViewGroup a;
    public final InterfaceC20176913qO b;
    public final VideoViewHolderProducerParams c;
    public final boolean d;
    public VideoSurfaceHolder e;
    public boolean f;
    public boolean g;
    public final List<String> h;

    @Override // X.InterfaceC1653220t0v
    public final IPlayer.VideoMediaMeta LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final int getContentType() {
        return 1;
    }

    @Override // X.InterfaceC1653220t0v
    public final long getCurrentPosition() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void onFeedResumePlay() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void pause() {
    }

    @Override // X.InterfaceC1653220t0v
    public final void resume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void resumeFeedPlay(Aweme aweme) {
    }

    @Override // X.InterfaceC1653220t0v
    public final void stopSamplePlayProgress() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final VideoSurfaceHolder LJ() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIJJ() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.onScrollEnd();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIJJLI() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.onScrolling();
        }
    }

    @Override // X.InterfaceC1653220t0v
    public final void release() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.release();
        }
    }

    static {
        new Object() { // from class: X.0tYf
        };
        new WeakHashMap();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final ImageView LJI() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJJIFFI();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final FrameLayout LJII() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.LJJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Surface getSurface() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.getSurface();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final View getVideoView() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.getView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final boolean isTextureAvailable() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.isTextureAvailable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final ImageView LJIIJ() {
        Object parent;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            parent = viewGroup.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof VideoViewHolderRootView)) {
            return null;
        }
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.ifq);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final boolean LJIIL() {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null && videoSurfaceHolder.LIZIZ() == 1) {
            return true;
        }
        VideoSurfaceHolder videoSurfaceHolder2 = this.e;
        if (videoSurfaceHolder2 != null && videoSurfaceHolder2.LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJI() {
        Object next;
        Iterator<T> it = ViewKt.getChildren(this.a).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if ((next instanceof SurfaceView) || (next instanceof TextureView)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        View view = (View) next;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, view);
        }
        LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Integer getVideoViewBackGroundColor() {
        Object parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ColorDrawable colorDrawable;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            parent = viewGroup.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof VideoViewHolderRootView) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.ifq)) == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
            return null;
        }
        Drawable background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
        if (!(background instanceof ColorDrawable) || (colorDrawable = (ColorDrawable) background) == null) {
            return null;
        }
        return Integer.valueOf(colorDrawable.getColor());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ() {
        /*
            r10 = this;
            android.view.ViewGroup r0 = r10.a
            r1 = 2131376865(0x7f0a3ae1, float:1.8373918E38)
            java.lang.Object r0 = r0.getTag(r1)
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L19
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder r0 = (com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder) r0
            r10.e = r0
            android.view.ViewGroup r0 = r10.a
            r0.setTag(r1, r5)
            r10.f = r3
            return
        L19:
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r10.c
            r6 = 0
            if (r0 == 0) goto Lbd
            X.0t0r r0 = r0.LJIIJJI
            if (r0 == 0) goto Lbd
            boolean r0 = r0.LIZJ
            if (r0 != r3) goto Lbd
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r0 = r0.getFamiliarStoryService()
            boolean r0 = r0.LJIIJJI()
            if (r0 != 0) goto Lbd
            r9 = 1
        L33:
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r10.c
            if (r0 == 0) goto Lba
            java.lang.String r0 = r0.LJIIIIZZ
        L39:
            boolean r8 = com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp.LIZ(r0)
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isDisableSurfaceViewWhenRelatedEntryOn()
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = r0.get()
            r0.LJJIJIL()
            X.19Np r0 = X.C21571819Np.LIZ
            boolean r0 = r0.LJIIL()
            if (r0 == 0) goto Lb8
            r7 = 1
        L55:
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isEnableSurfaceviewForHeJiNeiLiu()
            if (r0 == 0) goto Lb6
            java.util.List<java.lang.String> r1 = r10.h
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r10.c
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.LJIIIIZZ
        L63:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto Lb6
            r4 = 1
        L6a:
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r10.c
            if (r0 == 0) goto Lb2
            java.lang.String r1 = r0.LJIIIIZZ
        L70:
            java.lang.String r0 = "playlet_center_page_stream"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L80
            java.lang.String r0 = "homepage_playlet_stream"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L8f
        L80:
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "playlet_tab_center_surface_view_enable"
            r0 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r2.getBooleanValue(r3, r1, r0, r6)
            if (r0 == 0) goto L8f
            r4 = 1
        L8f:
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r0 = r10.c
            if (r0 == 0) goto L95
            java.lang.String r5 = r0.LJIIIIZZ
        L95:
            boolean r0 = com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp.LIZ(r5)
            if (r0 != 0) goto L9f
            if (r8 != 0) goto L9f
            if (r4 == 0) goto Lb0
        L9f:
            boolean r0 = r10.d
            if (r0 != 0) goto Lb0
            if (r9 != 0) goto Lb0
            if (r7 != 0) goto Lb0
        La7:
            android.view.ViewGroup r0 = r10.a
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r0 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.LJIIJ(r0, r3)
            r10.e = r0
            return
        Lb0:
            r3 = 0
            goto La7
        Lb2:
            r1 = r5
            goto L70
        Lb4:
            r0 = r5
            goto L63
        Lb6:
            r4 = 0
            goto L6a
        Lb8:
            r7 = 0
            goto L55
        Lba:
            r0 = r5
            goto L39
        Lbd:
            r9 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1674120tYd.LJJIIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIJI(boolean z) {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJI(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIFFI(InterfaceC20176913qO interfaceC20176913qO) {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJII(interfaceC20176913qO);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void onSelected(boolean z) {
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.onSelected(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LIZ(final InterfaceC20176913qO interfaceC20176913qO) {
        if (this.f && this.g) {
            this.g = false;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0tYe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC20176913qO interfaceC20176913qO2 = interfaceC20176913qO;
                    if (interfaceC20176913qO2 != null) {
                        interfaceC20176913qO2.onSurfaceAvailable(0, 0);
                    }
                }
            });
        }
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJ(interfaceC20176913qO);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIIZILJ(View videoViewHolderRootView) {
        Intrinsics.checkNotNullParameter(videoViewHolderRootView, "videoViewHolderRootView");
        VideoSurfaceHolder videoSurfaceHolder = this.e;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIL(videoViewHolderRootView);
        }
        VideoSurfaceHolder videoSurfaceHolder2 = this.e;
        if (videoSurfaceHolder2 != null) {
            videoSurfaceHolder2.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView, com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final Boolean isCopyRightLongVideoAndNeedShowBackground(Aweme aweme) {
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJIILL(aweme)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void makeTexturePaused(boolean z) {
        if (z) {
            VideoSurfaceHolder videoSurfaceHolder = this.e;
            if (videoSurfaceHolder != null) {
                videoSurfaceHolder.LIZJ();
                return;
            }
            return;
        }
        VideoSurfaceHolder videoSurfaceHolder2 = this.e;
        if (videoSurfaceHolder2 == null) {
            return;
        }
        videoSurfaceHolder2.LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[PHI: r1
      0x001f: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:12:0x001d, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(android.view.View r6, com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r5 = this;
            java.lang.String r0 = "videoViewHolderRootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder r0 = r5.e
            if (r0 == 0) goto Lc
            r0.LJIIZILJ(r6)
        Lc:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder r4 = r5.e
            if (r4 == 0) goto L3c
            X.0f9H r3 = new X.0f9H
            java.lang.String r2 = ""
            if (r7 == 0) goto L1c
            java.lang.String r1 = r7.getAid()
            if (r1 != 0) goto L1f
        L1c:
            r1 = r2
            if (r7 == 0) goto L32
        L1f:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r7.getVideo()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r0.getPlayAddr()
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.getOriginUri()
            if (r0 == 0) goto L32
            r2 = r0
        L32:
            boolean r0 = X.C21629519e6.LJJJJL(r7)
            r3.<init>(r1, r2, r0)
            r4.LJIIIIZZ(r3)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1674120tYd.LJIILLIIL(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public C1674120tYd(ViewGroup rootView, InterfaceC20176913qO listener, VideoViewHolderProducerParams videoViewHolderProducerParams, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = rootView;
        this.b = listener;
        this.c = videoViewHolderProducerParams;
        this.d = z;
        rootView.getContext();
        this.g = true;
        this.h = CollectionsKt__CollectionsKt.mutableListOf("compilation_play", "playlet");
        LJJIIZ();
    }
}
