package X;

import android.R;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.controller.RefactorVideoController;
import com.ss.android.videoshop.controller.VideoController;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.net.TTVNetClient;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* renamed from: X.1HSH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HSH {
    public TTVNetClient LJFF;
    public InterfaceC2362341HSr LJI;
    public IPlayUrlConstructor LJII;
    public IVideoPlayListener LJIIIIZZ;
    public VideoContext LJIIIZ;
    public final TransmitHandler LJIIJJI;
    public final Map<PlayEntity, C1HSJ> LIZ = new HashMap();
    public final Map<PlayEntity, C2350721GtH> LIZIZ = new HashMap();
    public final Queue<PlayEntity> LIZJ = new LinkedList();
    public final C1HTM LIZLLL = new C1HTM();
    public IVideoEngineFactory LJ = new C2362381HSv();
    public int LJIIJ = 2;

    public C1HSH() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoPrepareManager_<init>_handler");
        this.LJIIJJI = transmitHandler;
    }

    public final C2350721GtH LIZLLL(PlayEntity playEntity) {
        if (playEntity != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("retrieveTextureVideoView vid:");
            sb.append(playEntity.getVideoId());
            sb.append(" title:");
            sb.append(playEntity.getTitle());
            StringBuilderCache.release(sb);
        }
        ((LinkedList) this.LIZJ).remove(playEntity);
        return (C2350721GtH) ((HashMap) this.LIZIZ).remove(playEntity);
    }

    public final C1HSJ LJ(PlayEntity playEntity) {
        if (playEntity != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("retrieveVideoController vid:");
            sb.append(playEntity.getVideoId());
            sb.append(" title:");
            sb.append(playEntity.getTitle());
            StringBuilderCache.release(sb);
        }
        ((LinkedList) this.LIZJ).remove(playEntity);
        return (C1HSJ) ((HashMap) this.LIZ).remove(playEntity);
    }

    public final void LIZJ(PlayEntity playEntity) {
        if (playEntity != null) {
            final C2350721GtH c2350721GtHLIZLLL = LIZLLL(playEntity);
            if (c2350721GtHLIZLLL != null) {
                c2350721GtHLIZLLL.setSurfaceTextureListener(null);
            }
            this.LJIIJJI.post(new Runnable() { // from class: X.1HSG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    UIUtils.detachFromParent(c2350721GtHLIZLLL);
                }
            });
            C1HSJ c1hsjLJ = LJ(playEntity);
            ((LinkedList) this.LIZJ).remove(playEntity);
            if (c1hsjLJ != null) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("releasePreparedVideoController vid:");
                    sb.append(playEntity.getVideoId());
                    sb.append(" title:");
                    sb.append(playEntity.getTitle());
                    sb.append(" size:");
                    sb.append(((LinkedList) this.LIZJ).size());
                    sb.append(" context:");
                    sb.append(this.LJIIIZ.getContext().getClass().getSimpleName());
                    StringBuilderCache.release(sb);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con5.VideoPrepareManager", "releasePreparedVideoController", "java/lang/Exception", ProfileManager.VERSION);
                }
                c1hsjLJ.release();
            }
        }
    }

    public final void LIZIZ(final PlayEntity playEntity, boolean z) {
        Activity activityLIZ;
        ViewGroup viewGroup;
        final C1HSJ videoController;
        if (playEntity == null || ((HashMap) this.LIZ).containsKey(playEntity) || ((HashMap) this.LIZIZ).containsKey(playEntity) || (activityLIZ = C21600619Yr.LIZ(this.LJIIIZ.getContext())) == null || (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) == null) {
            return;
        }
        VideoContext videoContext = this.LJIIIZ;
        if (videoContext != null && videoContext.isCurrentSource(playEntity) && !this.LJIIIZ.isReleased()) {
            return;
        }
        if (((LinkedList) this.LIZJ).size() >= this.LJIIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareQueue over maxsize release first one. prepareQueue.size:");
            sb.append(((LinkedList) this.LIZJ).size());
            StringBuilderCache.release(sb);
            LIZJ((PlayEntity) ((LinkedList) this.LIZJ).peek());
        }
        ((LinkedList) this.LIZJ).offer(playEntity);
        C1HTM c1htm = this.LIZLLL;
        VideoContext videoContext2 = this.LJIIIZ;
        c1htm.getClass();
        if (VideoShop.isUseRefControllerEnable()) {
            videoController = new RefactorVideoController(videoContext2);
        } else {
            videoController = new VideoController(videoContext2);
        }
        ((HashMap) this.LIZ).put(playEntity, videoController);
        videoController.setVideoEngineFactory(this.LJ);
        videoController.setTtvNetClient(this.LJFF);
        videoController.setVideoPlayConfiger(this.LJI);
        IPlayUrlConstructor iPlayUrlConstructor = this.LJII;
        if (iPlayUrlConstructor != null) {
            videoController.setPlayUrlConstructor(iPlayUrlConstructor);
        }
        videoController.setPlayEntity(playEntity);
        PlaySettings playSettings = playEntity.getPlaySettings();
        if (playSettings != null) {
            videoController.setRememberVideoPosition(playSettings.isKeepPosition());
        }
        videoController.setVideoPlayListener(this.LJIIIIZZ);
        VideoContext videoContext3 = this.LJIIIZ;
        int i = 1;
        if ((videoContext3 != null && videoContext3.getLayerHostMediaLayout() != null && this.LJIIIZ.getLayerHostMediaLayout().isVideoShouldUseSurfaceView(playEntity)) || z) {
            if (Build.VERSION.SDK_INT < 24) {
                i = 2;
            }
            videoController.setVideoViewType(i);
            videoController.prepare();
        } else {
            final C2350721GtH c2350721GtH = new C2350721GtH(this.LJIIIZ.getContext());
            c2350721GtH.setReuseSurfaceTexture(true);
            ((HashMap) this.LIZIZ).put(playEntity, c2350721GtH);
            c2350721GtH.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.1Guv
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    return false;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                    if (!((HashMap) this.d.LIZIZ).containsValue(c2350721GtH)) {
                        return;
                    }
                    Surface surface = c2350721GtH.getSurface();
                    if (surface != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onSurfaceTextureAvailable prepare vid:");
                        sb2.append(playEntity.getVideoId());
                        sb2.append(" title:");
                        sb2.append(playEntity.getTitle());
                        sb2.append(" surface hash:");
                        sb2.append(surface.hashCode());
                        StringBuilderCache.release(sb2);
                        videoController.setSurface(surface);
                    }
                    videoController.prepare();
                }
            });
            viewGroup.addView(c2350721GtH, new ViewGroup.LayoutParams(0, 0));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("prepare vid:");
        sb2.append(playEntity.getVideoId());
        sb2.append(" title:");
        sb2.append(playEntity.getTitle());
        StringBuilderCache.release(sb2);
    }

    public final VideoInfo LIZ(VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        VideoInfo videoInfoSelectVideoInfoToPlayV2;
        InterfaceC2362341HSr interfaceC2362341HSr = this.LJI;
        if (!(interfaceC2362341HSr instanceof InterfaceC2362361HSt) || (videoInfoSelectVideoInfoToPlayV2 = ((InterfaceC2362361HSt) interfaceC2362341HSr).selectVideoInfoToPlayV2(videoStateInquirer, videoModel, playEntity)) == null) {
            VideoInfo videoInfoSelectVideoInfoToPlay = this.LJI.selectVideoInfoToPlay(videoModel);
            if (videoInfoSelectVideoInfoToPlay == null) {
                return this.LJI.selectVideoInfoToPlay(videoModel.getVideoRef());
            }
            return videoInfoSelectVideoInfoToPlay;
        }
        return videoInfoSelectVideoInfoToPlayV2;
    }
}
