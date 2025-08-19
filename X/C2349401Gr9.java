package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.video.pro.LynxVideoState;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.videoshop.api.AttachListener;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.push.BuildConfig;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Gr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349401Gr9 extends FrameLayout {
    public final SimpleMediaView a;
    public final C04EP b;
    public final C2349451GrE c;
    public float[] d;

    public final int getDuration() {
        return this.a.getDuration();
    }

    public final LynxVideoState LIZ() {
        if (!this.a.isPaused() && !this.a.isReleased() && !this.a.isPlayCompleted()) {
            if (this.a.isPlaying()) {
                return LynxVideoState.PLAYING;
            }
            return LynxVideoState.READY;
        }
        return LynxVideoState.STOP;
    }

    public final void LIZIZ() {
        Activity activityLIZJ = LIZJ(getContext());
        if (activityLIZJ != null) {
            int rotation = activityLIZJ.getWindowManager().getDefaultDisplay().getRotation();
            int i = 1;
            if (rotation != 0) {
                if (rotation != 1) {
                    if (rotation != 2) {
                        if (rotation == 3) {
                            i = 8;
                        }
                    } else {
                        i = 9;
                    }
                } else {
                    i = 0;
                }
            }
            VideoContext.getVideoContext(getContext()).setScreenOrientation(i);
        }
    }

    public final void setBorderRadius(float[] fArr) {
        this.d = fArr;
        invalidate();
    }

    public final void setMuted(boolean z) {
        this.a.setMute(z);
    }

    public final void setUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        this.a.setPlayUrlConstructor(iPlayUrlConstructor);
    }

    public final void setEngineFactory(IVideoEngineFactory engineFactory) {
        Intrinsics.checkNotNullParameter(engineFactory, "engineFactory");
        this.a.setVideoEngineFactory(engineFactory);
    }

    public final void setPlayEntity(PlayEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.a.setPlayEntity(entity);
    }

    public static Activity LIZJ(Context context) {
        if (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                return LIZJ(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.pro95.LynxVideoView", "com_bytedance_ies_xelement_video_pro_LynxVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (canvas != null && this.d != null) {
            canvas.saveLayer(new RectF(0.0f, 0.0f, getWidth(), getHeight()), null, 31);
            Path path = new Path();
            RectF rectF = new RectF(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            float[] fArr = this.d;
            Intrinsics.checkNotNull(fArr);
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1GrE, com.ss.android.videoshop.api.IVideoPlayListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.04EP, android.view.View] */
    public C2349401Gr9(final LynxVideoUI videoUI, final Context context) {
        Intrinsics.checkNotNullParameter(videoUI, "videoUI");
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        SimpleMediaView simpleMediaView = new SimpleMediaView(context);
        this.a = simpleMediaView;
        ?? r3 = new SimpleDraweeView(context) { // from class: X.04EP
            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                ImageStopLossLanect.clearImage(this);
            }

            @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xe.vi.pro95.RemoteImageView", "com_bytedance_ies_xelement_video_pro_RemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.b = r3;
        ?? r2 = new IVideoPlayListener.Stub(videoUI, this) { // from class: X.1GrE
            public final LynxVideoUI a;
            public final C2349401Gr9 b;
            public final String c;

            {
                Intrinsics.checkNotNullParameter(videoUI, "videoUI");
                Intrinsics.checkNotNullParameter(this, "videoView");
                this.a = videoUI;
                this.b = this;
                this.c = "LynxVideoPlayListener";
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPreRelease(videoStateInquirer, playEntity);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent(BuildConfig.BUILD_TYPE, new HashMap());
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoPreRelease: ");
                    sb.append(playEntity);
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    C2349401Gr9 c2349401Gr9 = this.b;
                    if (c2349401Gr9.b.getVisibility() != 8) {
                        c2349401Gr9.b.setVisibility(8);
                    }
                    this.a.sendEvent("firstframe", new HashMap());
                    this.a.setState(LynxVideoState.PLAYING);
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderStart: url: ");
                    sb.append(playEntity.getVideoUrl());
                    sb.append(", vid: ");
                    sb.append(playEntity.getVideoId());
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("ended", new HashMap());
                    this.a.setState(LynxVideoState.STOP);
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoCompleted: url: ");
                    sb.append(playEntity.getVideoUrl());
                    sb.append(", vid: ");
                    sb.append(playEntity.getVideoId());
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("pause", new HashMap());
                    this.a.setState(LynxVideoState.STOP);
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoPause: url: ");
                    sb.append(playEntity.getVideoUrl());
                    sb.append(", vid: ");
                    sb.append(playEntity.getVideoId());
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPlay(videoStateInquirer, playEntity);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.setState(LynxVideoState.PLAYING);
                    this.a.sendEvent("play", new HashMap());
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoPlay: url: ");
                    sb.append(playEntity.getVideoUrl());
                    sb.append(", vid: ");
                    sb.append(playEntity.getVideoId());
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onVideoSeekComplete(videoStateInquirer, playEntity, z);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("seek", MapsKt__MapsKt.hashMapOf(TuplesKt.to("success", Boolean.valueOf(z))));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
                super.onBufferingUpdate(videoStateInquirer, playEntity, i);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("bufferingchange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("percent", Integer.valueOf(i))));
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBufferingUpdate: url: ");
                    sb.append(playEntity.getVideoUrl());
                    sb.append(", vid: ");
                    sb.append(playEntity.getVideoId());
                    sb.append(", percent: ");
                    sb.append(i);
                    LLog.v(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                HashMap map;
                super.onError(videoStateInquirer, playEntity, error);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    if (error != null) {
                        map = MapsKt__MapsKt.hashMapOf(TuplesKt.to("errorCode", Integer.valueOf(error.code)), TuplesKt.to("errorMsg", error.description), TuplesKt.to("url", playEntity.getVideoUrl()));
                    } else {
                        map = new HashMap();
                    }
                    this.a.sendEvent("error", map);
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError: url: ");
                    sb.append(playEntity.getVideoUrl());
                    sb.append(", vid: ");
                    sb.append(playEntity.getVideoId());
                    sb.append(", error: ");
                    sb.append(error);
                    LLog.e(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
                super.onLoadStateChanged(videoStateInquirer, playEntity, i);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("loadstatechange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("loadState", Integer.valueOf(i))));
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OnLoadStateChange: loadState ");
                    sb.append(i);
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
                String preloadTaskKey;
                super.onVideoEngineInfos(videoStateInquirer, playEntity, videoEngineInfos);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity()) && videoEngineInfos != null) {
                    String key = videoEngineInfos.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "videoEngineInfos.key");
                    if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "mdlhitcachesize", false, 2, (Object) null)) {
                        LynxVideoUI lynxVideoUI = this.a;
                        Pair[] pairArr = new Pair[2];
                        String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
                        if (usingMDLPlayTaskKey != null && usingMDLPlayTaskKey.length() > 0) {
                            preloadTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
                        } else {
                            preloadTaskKey = playEntity.getPreloadTaskKey();
                        }
                        pairArr[0] = TuplesKt.to("key", preloadTaskKey);
                        pairArr[1] = TuplesKt.to("cacheSize", Long.valueOf(videoEngineInfos.getUsingMDLHitCacheSize()));
                        lynxVideoUI.sendEvent("videoinfos", MapsKt__MapsKt.hashMapOf(pairArr));
                    }
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("current", Integer.valueOf(i)), TuplesKt.to("total", Integer.valueOf(i2))));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
            public final void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
                super.onFullScreen(videoStateInquirer, playEntity, z, i, z2, z3);
                if (playEntity != null && Intrinsics.areEqual(playEntity, this.a.getVideoEntity())) {
                    this.a.sendEvent("fullscreenchange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("fullscreen", Integer.valueOf(z ? 1 : 0))));
                    String str = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFullScreen: fullscreen: ");
                    sb.append(z);
                    LLog.i(str, StringBuilderCache.release(sb));
                }
            }
        };
        this.c = r2;
        addView(simpleMediaView, -1, -1);
        simpleMediaView.setAttachListener(new AttachListener() { // from class: X.1GNy
            @Override // com.ss.android.videoshop.api.AttachListener
            public final void attachCurrent(SimpleMediaView simpleMediaView2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(simpleMediaView2);
                sb.append(" is attach");
                LLog.i("LynxVideoAttachListener", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.videoshop.api.AttachListener
            public final void detachCurrent(SimpleMediaView simpleMediaView2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(simpleMediaView2);
                sb.append(" is detach");
                LLog.i("LynxVideoAttachListener", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.videoshop.api.AttachListener
            public final void onScrollVisibilityChange(SimpleMediaView simpleMediaView2, boolean z) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(simpleMediaView2);
                    sb.append(" is visible");
                    LLog.i("LynxVideoAttachListener", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(simpleMediaView2);
                sb2.append(" is invisible");
                LLog.i("LynxVideoAttachListener", StringBuilderCache.release(sb2));
            }
        });
        simpleMediaView.setAsyncRelease(true);
        simpleMediaView.registerVideoPlayListener(r2);
        addView((View) r3, -1, -1);
    }

    public final void LIZLLL(long j, boolean z) {
        this.a.seekTo(j);
        if (z) {
            if (this.a.isPaused()) {
                this.a.play();
            }
        } else {
            if (!this.a.isPlaying()) {
                return;
            }
            this.a.pause();
        }
    }
}
