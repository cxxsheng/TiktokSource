package X;

import X.C21453918qs;
import X.C2351041Gtn;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.VideoPlayModel;
import com.ss.android.excitingvideo.monitor.ExcitingAdMonitorConstants;
import com.ss.android.excitingvideo.monitor.MonitorParams;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS135S0201000_51;
import kotlin.jvm.internal.ALambdaS175S1200000_51;
import kotlin.jvm.internal.ALambdaS193S0101000_51;
import kotlin.jvm.internal.ALambdaS22S0202000_51;
import kotlin.jvm.internal.ALambdaS24S0102000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18u6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21473918u6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(VideoAd videoAd, String subTag) {
        String adFrom;
        MonitorParams monitorParams;
        MonitorParams monitorParams2;
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        List<String> list = ExcitingAdMonitorConstants.VideoTag.SUBTAG_REWARD_LIST;
        if (list != null && list.contains(subTag)) {
            List<String> list2 = ExcitingAdMonitorConstants.VideoTag.MAIN_AD_FROM_LIST;
            String adFrom2 = null;
            if (list2 != null) {
                if (videoAd != null && (monitorParams2 = videoAd.getMonitorParams()) != null) {
                    adFrom = monitorParams2.getAdFrom();
                } else {
                    adFrom = null;
                }
                if (list2.contains(adFrom)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(subTag);
                    sb.append('_');
                    if (videoAd != null && (monitorParams = videoAd.getMonitorParams()) != null) {
                        adFrom2 = monitorParams.getAdFrom();
                    }
                    sb.append(adFrom2);
                    return StringBuilderCache.release(sb);
                }
                return subTag;
            }
            return subTag;
        }
        return subTag;
    }

    public static void LIZJ(Context context, final VideoCacheModel videoCacheModel) {
        VideoAd videoAd;
        SdkAbTestParams sdkAbTestParams;
        C283570AxE<Boolean> c283570AxELJIL;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        VideoAd videoAd2 = null;
        if (videoCacheModel != null && (videoAd = videoCacheModel.getVideoAd()) != null && (sdkAbTestParams = videoAd.getSdkAbTestParams()) != null && (c283570AxELJIL = sdkAbTestParams.LJIL()) != null && Intrinsics.areEqual(ExtensionsKt.getValue(c283570AxELJIL, videoAd), Boolean.TRUE)) {
            if (videoCacheModel != null) {
                videoAd2 = videoCacheModel.getVideoAd();
            }
            String strLIZIZ = LIZIZ(videoAd, "reward_pre_render");
            if (videoAd != null && videoAd.isHorizonVideo()) {
                z = true;
            } else {
                z = false;
            }
            TTVideoEngine tTVideoEngineLIZ = LIZ(context, videoAd2, strLIZIZ, !z, 1);
            tTVideoEngineLIZ.setVideoEngineSimpleCallback(new C2351041Gtn() { // from class: com.ss.android.excitingvideo.video.VideoEngineManager$setVideoEngineCallback$1
                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onBufferEnd(int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onBufferEnd() called with: code = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS193S0101000_51(preRenderVideoEngineBean, i, 5));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onCompletion(TTVideoEngine tTVideoEngine) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onCompletion() called with: engine = ");
                    sb.append(tTVideoEngine);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS576S0200000_51(preRenderVideoEngineBean, tTVideoEngine, 50));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onError(Error error) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onError() called with: error = ");
                    sb.append(error);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS576S0200000_51(preRenderVideoEngineBean, error, 51));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onPrepare(TTVideoEngine tTVideoEngine) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onPrepare() called with: engine = ");
                    sb.append(tTVideoEngine);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS576S0200000_51(preRenderVideoEngineBean, tTVideoEngine, 52));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onPrepared(TTVideoEngine tTVideoEngine) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onPrepared() called with: engine = ");
                    sb.append(tTVideoEngine);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS576S0200000_51(preRenderVideoEngineBean, tTVideoEngine, 53));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onRenderStart() called with: engine = ");
                    sb.append(tTVideoEngine);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS576S0200000_51(preRenderVideoEngineBean, tTVideoEngine, 54));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onVideoStatusException(int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onVideoStatusException() called with: status = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS193S0101000_51(preRenderVideoEngineBean, i, 6));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onABRPredictBitrate(int i, int i2) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onABRPredictBitrate() called with: mediaType = ");
                    sb.append(i);
                    sb.append(", bitrate = ");
                    sb.append(i2);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS24S0102000_51(preRenderVideoEngineBean, i, i2, 1));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onBufferingUpdate() called with: engine = ");
                    sb.append(tTVideoEngine);
                    sb.append(", percent = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS135S0201000_51(preRenderVideoEngineBean, tTVideoEngine, i, 5));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onFrameDraw(int i, Map<Object, Object> map) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onFrameDraw() called with: frameCount = ");
                    sb.append(i);
                    sb.append(", map = ");
                    sb.append(map);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS135S0201000_51(preRenderVideoEngineBean, (C21453918qs) i, (int) map, (Map<Object, Object>) 6));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onLoadStateChanged() called with: engine = ");
                    sb.append(tTVideoEngine);
                    sb.append(", loadState = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS135S0201000_51(preRenderVideoEngineBean, tTVideoEngine, i, 7));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onPlaybackStateChanged() called with: engine = ");
                    sb.append(tTVideoEngine);
                    sb.append(", playbackState = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS135S0201000_51(preRenderVideoEngineBean, tTVideoEngine, i, 8));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onSARChanged(int i, int i2) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onSARChanged() called with: num = ");
                    sb.append(i);
                    sb.append(", den = ");
                    sb.append(i2);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS24S0102000_51(preRenderVideoEngineBean, i, i2, 2));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onStreamChanged() called with: engine = ");
                    sb.append(tTVideoEngine);
                    sb.append(", type = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS135S0201000_51(preRenderVideoEngineBean, tTVideoEngine, i, 9));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onVideoStreamBitrateChanged() called with: resolution = ");
                    sb.append(resolution);
                    sb.append(", bitrate = ");
                    sb.append(i);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS135S0201000_51(preRenderVideoEngineBean, resolution, i, 10));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onVideoURLRouteFailed(Error error, String str) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onVideoURLRouteFailed() called with: error = ");
                    sb.append(error);
                    sb.append(", url = ");
                    sb.append(str);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS175S1200000_51(preRenderVideoEngineBean, error, str, 4));
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onBufferStart(final int i, final int i2, final int i3) {
                    final C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onBufferStart() called with: reason = ");
                    sb.append(i);
                    sb.append(", afterFirstFrame = ");
                    sb.append(i2);
                    sb.append(", action = ");
                    sb.append(i3);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new Function0<Unit>() { // from class: com.ss.android.excitingvideo.video.VideoEngineManager$setVideoEngineCallback$1$onBufferStart$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C2351041Gtn c2351041Gtn = preRenderVideoEngineBean.LIZJ;
                                if (c2351041Gtn != null) {
                                    c2351041Gtn.onBufferStart(i, i2, i3);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }

                @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
                public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                    C21453918qs preRenderVideoEngineBean;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoEngineManager onVideoSizeChanged() called with: engine = ");
                    sb.append(tTVideoEngine);
                    sb.append(", width = ");
                    sb.append(i);
                    sb.append(", height = ");
                    sb.append(i2);
                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                    VideoCacheModel videoCacheModel2 = videoCacheModel;
                    if (videoCacheModel2 != null && (preRenderVideoEngineBean = videoCacheModel2.getPreRenderVideoEngineBean()) != null) {
                        preRenderVideoEngineBean.LIZ(new ALambdaS22S0202000_51(preRenderVideoEngineBean, tTVideoEngine, i, i2, 1));
                    }
                }
            });
            tTVideoEngineLIZ.setVideoInfoListener(new VideoInfoListener() { // from class: X.18ut
                @Override // com.ss.ttvideoengine.VideoInfoListener
                public final boolean onFetchedVideoInfo(VideoModel videoModel) {
                    return false;
                }
            });
            VideoPlayModel videoPlayModelFrom = VideoPlayModel.Companion.from(videoAd);
            Intrinsics.checkNotNull(videoPlayModelFrom);
            LIZLLL(tTVideoEngineLIZ, videoPlayModelFrom);
            C21475418uL.LIZIZ(tTVideoEngineLIZ, videoAd);
            tTVideoEngineLIZ.setSurface(new Surface(new SurfaceTexture(0)));
            tTVideoEngineLIZ.prepare();
            if (videoCacheModel != null) {
                videoCacheModel.setPreRenderVideoEngineBean(new C21453918qs(tTVideoEngineLIZ));
            }
        }
    }

    public static C21475918uQ LIZLLL(TTVideoEngine videoEngine, VideoPlayModel videoPlayModel) {
        Intrinsics.checkNotNullParameter(videoEngine, "videoEngine");
        Intrinsics.checkNotNullParameter(videoPlayModel, "videoPlayModel");
        C21475918uQ c21475918uQ = new C21475918uQ(videoEngine, videoPlayModel);
        ((ArrayList) c21475918uQ.LIZLLL).clear();
        List<C0IQ0> list = c21475918uQ.LIZLLL;
        final TTVideoEngine tTVideoEngine = c21475918uQ.LIZ;
        final String videoModel = c21475918uQ.LIZIZ.getVideoModel();
        ((ArrayList) list).add(new C0IQ0(videoModel, tTVideoEngine) { // from class: X.0IPy
            public final TTVideoEngine LIZ;
            public final String LIZIZ;

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoModelSourceHandler(");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0IQ0
            public final boolean LIZ() {
                String str = this.LIZIZ;
                if (str != null && str.length() > 0) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.LIZIZ);
                        VideoModel videoModel2 = new VideoModel();
                        VideoRef videoRef = new VideoRef();
                        videoRef.extractFields(jSONObject);
                        videoModel2.setVideoRef(videoRef);
                        String strOptString = jSONObject.optString("video_id");
                        this.LIZ.setVideoModel(videoModel2);
                        this.LIZ.setDataSource(new C19829712bU(strOptString));
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.VideoModelSourceHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(tTVideoEngine, "engine");
                this.LIZ = tTVideoEngine;
                this.LIZIZ = videoModel;
            }
        });
        List<C0IQ0> list2 = c21475918uQ.LIZLLL;
        final TTVideoEngine tTVideoEngine2 = c21475918uQ.LIZ;
        final String videoId = c21475918uQ.LIZIZ.getVideoId();
        ((ArrayList) list2).add(new C0IQ0(videoId, tTVideoEngine2) { // from class: X.0IPz
            public final TTVideoEngine LIZ;
            public final String LIZIZ;

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoIdSourceHandler(");
                sb.append(this.LIZIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C0IQ0
            public final boolean LIZ() {
                String str = this.LIZIZ;
                if (str == null || str.length() <= 0) {
                    return false;
                }
                this.LIZ.setVideoID(this.LIZIZ);
                this.LIZ.setDataSource(new C19829712bU(this.LIZIZ));
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(tTVideoEngine2, "engine");
                this.LIZ = tTVideoEngine2;
                this.LIZIZ = videoId;
            }
        });
        c21475918uQ.LIZ();
        return c21475918uQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0091 A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:20:0x0069, B:21:0x006c, B:23:0x007e, B:25:0x0084, B:27:0x008a, B:29:0x0091, B:31:0x0097, B:33:0x009e, B:38:0x00a8, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:60:0x00ec, B:65:0x00f7, B:67:0x00fd, B:68:0x0101, B:70:0x010c, B:72:0x0112, B:81:0x0124, B:83:0x0129, B:85:0x012f, B:87:0x0135, B:45:0x00c6, B:47:0x00cc, B:49:0x00d2, B:53:0x00db, B:55:0x00e1, B:15:0x005c, B:19:0x0065), top: B:92:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:20:0x0069, B:21:0x006c, B:23:0x007e, B:25:0x0084, B:27:0x008a, B:29:0x0091, B:31:0x0097, B:33:0x009e, B:38:0x00a8, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:60:0x00ec, B:65:0x00f7, B:67:0x00fd, B:68:0x0101, B:70:0x010c, B:72:0x0112, B:81:0x0124, B:83:0x0129, B:85:0x012f, B:87:0x0135, B:45:0x00c6, B:47:0x00cc, B:49:0x00d2, B:53:0x00db, B:55:0x00e1, B:15:0x005c, B:19:0x0065), top: B:92:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6 A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:20:0x0069, B:21:0x006c, B:23:0x007e, B:25:0x0084, B:27:0x008a, B:29:0x0091, B:31:0x0097, B:33:0x009e, B:38:0x00a8, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:60:0x00ec, B:65:0x00f7, B:67:0x00fd, B:68:0x0101, B:70:0x010c, B:72:0x0112, B:81:0x0124, B:83:0x0129, B:85:0x012f, B:87:0x0135, B:45:0x00c6, B:47:0x00cc, B:49:0x00d2, B:53:0x00db, B:55:0x00e1, B:15:0x005c, B:19:0x0065), top: B:92:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:20:0x0069, B:21:0x006c, B:23:0x007e, B:25:0x0084, B:27:0x008a, B:29:0x0091, B:31:0x0097, B:33:0x009e, B:38:0x00a8, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:60:0x00ec, B:65:0x00f7, B:67:0x00fd, B:68:0x0101, B:70:0x010c, B:72:0x0112, B:81:0x0124, B:83:0x0129, B:85:0x012f, B:87:0x0135, B:45:0x00c6, B:47:0x00cc, B:49:0x00d2, B:53:0x00db, B:55:0x00e1, B:15:0x005c, B:19:0x0065), top: B:92:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f7 A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:20:0x0069, B:21:0x006c, B:23:0x007e, B:25:0x0084, B:27:0x008a, B:29:0x0091, B:31:0x0097, B:33:0x009e, B:38:0x00a8, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:60:0x00ec, B:65:0x00f7, B:67:0x00fd, B:68:0x0101, B:70:0x010c, B:72:0x0112, B:81:0x0124, B:83:0x0129, B:85:0x012f, B:87:0x0135, B:45:0x00c6, B:47:0x00cc, B:49:0x00d2, B:53:0x00db, B:55:0x00e1, B:15:0x005c, B:19:0x0065), top: B:92:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:20:0x0069, B:21:0x006c, B:23:0x007e, B:25:0x0084, B:27:0x008a, B:29:0x0091, B:31:0x0097, B:33:0x009e, B:38:0x00a8, B:40:0x00af, B:42:0x00b5, B:44:0x00bb, B:60:0x00ec, B:65:0x00f7, B:67:0x00fd, B:68:0x0101, B:70:0x010c, B:72:0x0112, B:81:0x0124, B:83:0x0129, B:85:0x012f, B:87:0x0135, B:45:0x00c6, B:47:0x00cc, B:49:0x00d2, B:53:0x00db, B:55:0x00e1, B:15:0x005c, B:19:0x0065), top: B:92:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttvideoengine.TTVideoEngine LIZ(android.content.Context r6, com.ss.android.excitingvideo.model.VideoAd r7, java.lang.String r8, boolean r9, int r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21473918u6.LIZ(android.content.Context, com.ss.android.excitingvideo.model.VideoAd, java.lang.String, boolean, int):com.ss.ttvideoengine.TTVideoEngine");
    }
}
