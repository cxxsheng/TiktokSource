package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.CopyBitmapFromSurfaceListener;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.VideoModelConvertor;
import com.ss.android.videoshop.api.IVideoPlayListener;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14BO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14BO extends IVideoPlayListener.Stub implements IPlayAbility, InterfaceC330010Cpw {
    public ViewGroup a;
    public final C329630CpK b;
    public final AVScene c;
    public ECPlayerOptions d;
    public final Set<PlayListener> e;
    public final C15VS f;
    public final Lazy g;

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final int abilityVersion() {
        return 2;
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void setTextureCropStrategy(int i, Double d, Double d2, Double d3, Double d4) {
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void setVideoSize(int i, int i2) {
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final ViewGroup getCurrentParent() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void attachParentAndPlay() {
        attachParent();
        play();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void detachParent() {
        LJ(true);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final Set<PlayListener> getListeners() {
        return CollectionsKt___CollectionsKt.toMutableSet(this.e);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void pause() {
        LJFF().pause();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void play() {
        LJFF().play();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void release() {
        LJFF().release();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void resume() {
        LJFF().resume();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final View view() {
        return LJFF();
    }

    @Override // X.InterfaceC330010Cpw
    public final void LIZJ() {
        LJFF().removePlayerListener(this.f);
    }

    public final ECVideoPlayerView LJFF() {
        return (ECVideoPlayerView) this.g.getValue();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final int getCurrentPosition() {
        return (int) LJFF().getCurPosition();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final int getDuration() {
        return (int) LJFF().getDuration();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final Object getPlayer() {
        return LJFF().obtainPlayer();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final boolean isMute() {
        return LJFF().isMute();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final boolean isPlaying() {
        return LJFF().isPlaying();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void attachParent() {
        C14BP c14bp;
        ViewGroup viewGroup = this.a;
        if (viewGroup.indexOfChild(LJFF()) == -1 && 1 != 0) {
            viewGroup.addView(LJFF(), -1, -1);
            if ((viewGroup instanceof C14BP) && (c14bp = (C14BP) viewGroup) != null) {
                c14bp.LIZ(this);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void toggleAudio(boolean z) {
        LJFF().mute(z);
    }

    public final void LJI(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        IECVideoView.DefaultImpls.setScaleType$default(LJFF(), scaleType, null, 2, null);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void addListener(PlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        this.e.add(playListener);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void removeListener(PlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        this.e.remove(playListener);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void seek(float f) {
        LJFF().seekTo(f * 100);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void swapParentAndPlay(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LJ(true);
        this.a = parentView;
        attachParentAndPlay();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void getFrame(final Function1<? super Bitmap, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        LJFF().getBitmap(new CopyBitmapFromSurfaceListener() { // from class: X.0ODH
            @Override // com.bytedance.android.shopping.api.video.CopyBitmapFromSurfaceListener
            public final void onFinish(Bitmap bitmap) {
                cb.invoke(bitmap);
            }
        });
    }

    @Override // X.InterfaceC330010Cpw
    public final void LIZIZ(IECVideoPlayer iECVideoPlayer) {
        if (iECVideoPlayer == null) {
            return;
        }
        LJFF().bindExternalPlayer(iECVideoPlayer);
        LJI(ScaleType.FIT_CENTER);
        LJFF().removePlayerListener(this.f);
        LJFF().registerPlayerListener(this.f);
    }

    public final void LJ(boolean z) {
        C14BP c14bp;
        if (z) {
            LJFF().pause();
        }
        if (this.a.indexOfChild(LJFF()) >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, LJFF());
            ViewParent viewParent = this.a;
            if ((viewParent instanceof C14BP) && (c14bp = (C14BP) viewParent) != null) {
                c14bp.LIZIZ(this);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void swapParent(ViewGroup parentView, boolean z) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LJ(z);
        this.a = parentView;
        attachParent();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void bindVideoData(Object obj, ECPlayerOptions eCPlayerOptions) {
        ECPlayerOptions eCPlayerOptions2;
        if (obj instanceof C329630CpK) {
            ECVideoPlayerView eCVideoPlayerViewLJFF = LJFF();
            C329630CpK c329630CpK = (C329630CpK) obj;
            if (eCPlayerOptions == null) {
                eCPlayerOptions2 = this.d;
            } else {
                eCPlayerOptions2 = eCPlayerOptions;
            }
            LIZLLL(eCVideoPlayerViewLJFF, c329630CpK, eCPlayerOptions2);
            if (eCPlayerOptions != null) {
                this.d = eCPlayerOptions;
            }
        }
    }

    public static boolean LIZLLL(ECVideoPlayerView eCVideoPlayerView, C329630CpK c329630CpK, ECPlayerOptions eCPlayerOptions) {
        ECVideoModel eCVideoModelBuild;
        PlayInfo playInfo = c329630CpK.LIZ;
        ECPDPBaseVideo eCPDPBaseVideo = c329630CpK.LIZIZ;
        if (eCPDPBaseVideo != null) {
            Long lValueOf = Long.valueOf(eCPDPBaseVideo.getInitialStartTimeMs());
            long jLongValue = lValueOf.longValue();
            if (0 <= jLongValue && jLongValue <= eCPDPBaseVideo.getDuration()) {
                lValueOf.longValue();
                eCPlayerOptions.setInitialStartTimeMs((int) eCPDPBaseVideo.getInitialStartTimeMs());
            }
        } else if (playInfo != null) {
            eCPlayerOptions.setInitialStartTimeMs((int) playInfo.getInitialStartTimeMs());
        }
        if (ECSettingKeys.getHEAD_VIDEO_OPT_SWITCH()) {
            Bundle bundle = new Bundle();
            bundle.putFloat("aspect_ratio", 0.5f);
            bundle.putFloat("edge_size", 0.2f);
            bundle.putFloat("strength", 10.0f);
            bundle.putFloat("scale", 1.0f);
            bundle.putInt("repeat_type", 2);
            eCPlayerOptions.setGaussianParams(bundle);
        }
        if (eCPDPBaseVideo != null) {
            VideoModelConvertor.INSTANCE.getClass();
            eCVideoModelBuild = VideoModelConvertor.LIZIZ(eCPDPBaseVideo, eCPlayerOptions, null, null);
        } else {
            if (playInfo != null) {
                PlayItemBuilder playItemBuilder = new PlayItemBuilder();
                String videoId = playInfo.getVideoId();
                String str = "";
                if (videoId == null) {
                    videoId = "";
                }
                playItemBuilder.setVideoKey(videoId);
                String videoId2 = playInfo.getVideoId();
                if (videoId2 == null) {
                    videoId2 = "";
                }
                playItemBuilder.setKey(videoId2);
                String playAddress = playInfo.getPlayAddress();
                if (playAddress == null) {
                    playAddress = "";
                }
                playItemBuilder.addUrl(playAddress);
                String backupUrl = playInfo.getBackupUrl();
                if (backupUrl == null) {
                    backupUrl = "";
                }
                playItemBuilder.addUrl(backupUrl);
                playItemBuilder.setSize(playInfo.getHeight() * playInfo.getWidth());
                playItemBuilder.setDuration(playInfo.getDuration());
                ECPlayItem eCPlayItemBuild = playItemBuilder.build();
                if (eCPlayItemBuild != null) {
                    ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
                    String videoId3 = playInfo.getVideoId();
                    if (videoId3 != null) {
                        str = videoId3;
                    }
                    eCVideoModelBuilder.setVid(str);
                    eCVideoModelBuilder.setPlayerOptions(eCPlayerOptions);
                    eCVideoModelBuilder.setVideoSize((int) playInfo.getHeight(), (int) playInfo.getWidth());
                    eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
                    eCVideoModelBuild = eCVideoModelBuilder.build();
                }
            }
            return false;
        }
        if (eCVideoModelBuild != null) {
            eCVideoPlayerView.bindVideoModel(eCVideoModelBuild);
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.15VS] */
    public C14BO(ViewGroup parentView, C329630CpK compatModel, AVScene scene, ECPlayerOptions playerOptions) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(compatModel, "compatModel");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playerOptions, "playerOptions");
        this.a = parentView;
        this.b = compatModel;
        this.c = scene;
        this.d = playerOptions;
        this.e = new LinkedHashSet();
        this.f = new IECPlayListener() { // from class: X.15VS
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
            public final void onRenderFirstFrameFromResume(String str) {
                IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onRenderReady(String str) {
                IECPlayListener.DefaultImpls.onRenderReady(this, str);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            @Deprecated(message = "")
            public final void onRetryOnError(Integer num) {
                IECPlayListener.DefaultImpls.onRetryOnError(this, num);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPausePlay(String str) {
                IECPlayListener.DefaultImpls.onPausePlay(this, str);
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onPausePlay(str, false);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompletedFirstTime(str);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayProgressChange(float f) {
                IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onPlayProgressChange(f);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onRenderFirstFrame(String str) {
                IECPlayListener.DefaultImpls.onRenderFirstFrame(this, str);
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onRenderFirstFrame("");
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onResumePlay(String str) {
                IECPlayListener.DefaultImpls.onResumePlay(this, str);
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onResumePlay(str);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayCompleted(String str) {
                IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                if (!this.a.d.getLoop()) {
                    this.a.pause();
                }
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompleted(str);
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
            public final void onSeekEnd(String str, boolean z) {
                IECPlayListener.DefaultImpls.onSeekEnd(this, str, z);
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
            public final void onPlayStop(String str, JSONObject jSONObject) {
                IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onRetryOnError(String str, Integer num) {
                IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onBuffering(String str, boolean z) {
                IECPlayListener.DefaultImpls.onBuffering(this, str, z);
                Iterator<PlayListener> it = this.a.e.iterator();
                while (it.hasNext()) {
                    it.next().onBuffering(z);
                }
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
                IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i);
            }

            @Override // com.bytedance.android.shopping.api.video.IECPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j, j2);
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
        };
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 4));
    }
}
