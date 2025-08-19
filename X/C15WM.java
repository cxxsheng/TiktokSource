package X;

import X.C15WM;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.widget.CropStrategy;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15WM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WM extends IVideoPlayListener.Stub implements IPlayAbility {
    public ViewGroup a;
    public final PlayInfo b;
    public int c;
    public final AVScene d;
    public TTVideoEngine e;
    public final Lazy f;
    public final Set<PlayListener> g;

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final int abilityVersion() {
        return 1;
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final ViewGroup getCurrentParent() {
        return this.a;
    }

    static {
        new Object() { // from class: X.0CQc
        };
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void attachParentAndPlay() {
        attachParent();
        play();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void detachParent() {
        LIZLLL(true);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final Set<PlayListener> getListeners() {
        return CollectionsKt___CollectionsKt.toMutableSet(this.g);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final Object getPlayer() {
        return LJ();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void pause() {
        LJ().pause();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void play() {
        LJ().play();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void release() {
        LJ().release();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void resume() {
        LJ().play();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final View view() {
        return LJ();
    }

    public final VideoPatchLayout LJ() {
        return (VideoPatchLayout) this.f.getValue();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final int getCurrentPosition() {
        return LJ().getCurrentPosition();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final int getDuration() {
        return LJ().getDuration();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final boolean isMute() {
        return LJ().isMute();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final boolean isPlaying() {
        return LJ().isPlaying();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void attachParent() {
        C14BP c14bp;
        ViewGroup viewGroup = this.a;
        if (viewGroup.indexOfChild(LJ()) == -1 && 1 != 0) {
            viewGroup.addView(LJ(), -1, -1);
            if ((viewGroup instanceof C14BP) && (c14bp = (C14BP) viewGroup) != null) {
                c14bp.LIZ(this);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void toggleAudio(boolean z) {
        LJ().setMute(z);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void addListener(PlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        this.g.add(playListener);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void removeListener(PlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        this.g.remove(playListener);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void swapParentAndPlay(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LIZLLL(true);
        this.a = parentView;
        attachParentAndPlay();
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void getFrame(final Function1<? super Bitmap, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        LJ().getVideoFrame(new C1HTI() { // from class: X.11HZ
            @Override // X.C1HTI
            public final void LIZ(Bitmap bitmap) {
                cb.invoke(bitmap);
            }
        });
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void seek(float f) {
        LJ().seekTo((long) (f * LJ().getDuration()));
    }

    public final void LIZLLL(boolean z) {
        C14BP c14bp;
        if (z) {
            LJ().pause();
        }
        if (this.a.indexOfChild(LJ()) >= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, LJ());
            ViewParent viewParent = this.a;
            if ((viewParent instanceof C14BP) && (c14bp = (C14BP) viewParent) != null) {
                c14bp.LIZIZ(this);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void bindVideoData(Object obj, ECPlayerOptions eCPlayerOptions) {
        IPlayAbility.DefaultImpls.bindVideoData(this, obj, eCPlayerOptions);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void setVideoSize(int i, int i2) {
        LJ().setVideoSize(i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void swapParent(ViewGroup parentView, boolean z) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        LIZLLL(z);
        this.a = parentView;
        attachParent();
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onBufferEnd(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(false);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onBufferStart(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(true);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onRenderStart(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame("");
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoPause(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay("", false);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoPlay(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay("");
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoReplay(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay("");
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoCompleted(videoStateInquirer, playEntity);
        super.onVideoPause(videoStateInquirer, playEntity);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay("", true);
        }
        int i = this.c;
        this.c = i + 1;
        if (i == 0) {
            Iterator<PlayListener> it2 = this.g.iterator();
            while (it2.hasNext()) {
                it2.next().onPlayCompletedFirstTime("");
            }
        } else {
            Iterator<PlayListener> it3 = this.g.iterator();
            while (it3.hasNext()) {
                it3.next().onPlayCompleted("");
            }
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        super.onError(videoStateInquirer, playEntity, error);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed("", null);
        }
    }

    public C15WM(ViewGroup parentView, PlayInfo playInfo, AVScene scene) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = parentView;
        this.b = playInfo;
        this.c = 0;
        this.d = scene;
        VideoShop.setAppContext(ApplicationUtil.INSTANCE.getApplication());
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<VideoPatchLayout>() { // from class: com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbility$playerView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ VideoPatchLayout invoke() {
                int i;
                VideoPatchLayout videoPatchLayout = new VideoPatchLayout(this.this$0.a.getContext());
                final C15WM c15wm = this.this$0;
                c15wm.getClass();
                if (ECSettingKeys.getVIDEO_LIVE_REPLAY_MDL_SWITCH() == 1 && ECSettingKeys.getPDP_OPT_REPLAY_VIDEO() == 0 && c15wm.d == AVScene.CONTENT_PD_LIVE_REPLAY_WINDOW) {
                    videoPatchLayout.setVideoEngineFactory(new IVideoEngineFactory() { // from class: X.15WN
                        @Override // com.ss.android.videoshop.api.IVideoEngineFactory
                        public final TTVideoEngine newVideoEngine(Context context, int i2, PlayEntity playEntity, IVideoContext iVideoContext) {
                            C15WM c15wm2 = c15wm;
                            Intrinsics.checkNotNull(context);
                            TTVideoEngine tTVideoEngine = c15wm2.e;
                            if (tTVideoEngine == null) {
                                TTVideoEngine tTVideoEngine2 = new TTVideoEngine(context, i2);
                                c15wm2.e = tTVideoEngine2;
                                tTVideoEngine2.setIntOption(BalanceExecutionNormalLow.ID, 1);
                                return tTVideoEngine2;
                            }
                            return tTVideoEngine;
                        }
                    });
                }
                long initialStartTimeMs = 0;
                if (c15wm.b.getInitialStartTimeMs() >= 0 && c15wm.b.getInitialStartTimeMs() <= c15wm.b.getDuration()) {
                    initialStartTimeMs = c15wm.b.getInitialStartTimeMs();
                }
                PlayEntity playEntity = new PlayEntity();
                playEntity.setStartPosition(initialStartTimeMs);
                if (ECSettingKeys.getVIDEO_LIVE_REPLAY_MDL_SWITCH() == 1 && ECSettingKeys.getPDP_OPT_REPLAY_VIDEO() == 0 && c15wm.d == AVScene.CONTENT_PD_LIVE_REPLAY_WINDOW) {
                    playEntity.setDirectUrlUseDataLoader(c15wm.b.getPlayAddress());
                    playEntity.setPreloadTaskKey(c15wm.b.getVideoId());
                }
                playEntity.setVideoUrl(c15wm.b.getPlayAddress());
                playEntity.setTag(c15wm.d.getTag());
                playEntity.setSubTag(c15wm.d.getSubTag());
                if (ECSettingKeys.getCOMMENT_ADD_COOKIE() && c15wm.b.getNeedAddCookie()) {
                    HashMap map = new HashMap();
                    String cookie = CookieManager.getInstance().getCookie(c15wm.b.getPlayAddress());
                    if (cookie != null) {
                        map.put("Cookie", cookie);
                    }
                    String userToken = ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().getUserToken();
                    if (userToken != null) {
                        map.put("X-Tt-Token", userToken);
                    }
                    playEntity.setCustomHeaders(map);
                }
                PlaySettings.Builder builder = new PlaySettings.Builder();
                builder.keepPosition(c15wm.b.getKeepPosition());
                int i2 = 2;
                if (c15wm.b.getNeedCenterCorp()) {
                    i = 2;
                } else {
                    i = 0;
                }
                builder.renderMode(i);
                if (!c15wm.b.getNeedCenterCorp()) {
                    i2 = 0;
                }
                builder.textureLayout(i2);
                builder.progressUpdateInterval(30);
                builder.loop(c15wm.b.getRepeat());
                builder.setBackgroundColor(0);
                playEntity.setPlaySettings(builder.build());
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("PlayAbility");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init tag: ");
                sb.append(c15wm.d.getTag());
                sb.append(", subTag: ");
                sb.append(c15wm.d.getSubTag());
                eCLoggerTag.i(StringBuilderCache.release(sb));
                videoPatchLayout.setPlayEntity(playEntity);
                videoPatchLayout.registerVideoPlayListener(c15wm);
                return videoPatchLayout;
            }
        });
        this.g = new LinkedHashSet();
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
        Iterator<PlayListener> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange((i * 100.0f) / i2);
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.IPlayAbility
    public final void setTextureCropStrategy(int i, Double d, Double d2, Double d3, Double d4) throws JSONException {
        LJ().setTextureLayout(i);
        VideoPatchLayout videoPatchLayoutLJ = LJ();
        CropStrategy cropStrategy = new CropStrategy();
        JSONObject jSONObject = new JSONObject();
        if (d != null) {
            jSONObject.put("min_x", d.doubleValue());
        }
        if (d2 != null) {
            jSONObject.put("max_x", d2.doubleValue());
        }
        if (d3 != null) {
            jSONObject.put("min_y", d3.doubleValue());
        }
        if (d4 != null) {
            jSONObject.put("max_y", d4.doubleValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        cropStrategy.extractFields(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        videoPatchLayoutLJ.setTextureCropStrategy(cropStrategy);
    }
}
