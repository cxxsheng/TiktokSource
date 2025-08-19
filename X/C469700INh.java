package X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0INh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469700INh {
    public C1HSQ LIZ = new C2351041Gtn() { // from class: X.1HSQ
        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onCompletion(TTVideoEngine tTVideoEngine) {
            super.onCompletion(tTVideoEngine);
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseCompleted();
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onPrepare(TTVideoEngine tTVideoEngine) {
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responsePrepare();
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onVideoStatusException(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoStatusException:");
            sb.append(i);
            StringBuilderCache.release(sb);
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseVideoStatusException(i);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onError(Error error) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError:");
            sb.append(error.description);
            sb.append(" errorCode:");
            sb.append(error.code);
            sb.append(" internalCode:");
            sb.append(error.internalCode);
            StringBuilderCache.release(sb);
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseError(error);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onPrepared(TTVideoEngine tTVideoEngine) {
            String str;
            C2362261HSj videoSourceInfo;
            C2362261HSj videoSourceInfo2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPrepared:");
            C469700INh c469700INh = this.a;
            C1HSR c1hsr = c469700INh.LJI;
            String str2 = null;
            if (c1hsr != null && c1hsr.getVideoSourceInfo() != null && (videoSourceInfo2 = c469700INh.LJI.getVideoSourceInfo()) != null) {
                str = videoSourceInfo2.LIZIZ;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(" title:");
            C469700INh c469700INh2 = this.a;
            C1HSR c1hsr2 = c469700INh2.LJI;
            if (c1hsr2 != null && c1hsr2.getVideoSourceInfo() != null && (videoSourceInfo = c469700INh2.LJI.getVideoSourceInfo()) != null) {
                str2 = videoSourceInfo.LJI;
            }
            sb.append(str2);
            sb.append(" hashCode:");
            sb.append(hashCode());
            StringBuilderCache.release(sb);
            C1HSR c1hsr3 = this.a.LJI;
            if (c1hsr3 != null) {
                c1hsr3.responsePrepared();
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onRenderStart(TTVideoEngine tTVideoEngine) {
            String str;
            C2362261HSj videoSourceInfo;
            C2362261HSj videoSourceInfo2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRenderStart:");
            C469700INh c469700INh = this.a;
            C1HSR c1hsr = c469700INh.LJI;
            String str2 = null;
            if (c1hsr != null && c1hsr.getVideoSourceInfo() != null && (videoSourceInfo2 = c469700INh.LJI.getVideoSourceInfo()) != null) {
                str = videoSourceInfo2.LIZIZ;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(" title:");
            C469700INh c469700INh2 = this.a;
            C1HSR c1hsr2 = c469700INh2.LJI;
            if (c1hsr2 != null && c1hsr2.getVideoSourceInfo() != null && (videoSourceInfo = c469700INh2.LJI.getVideoSourceInfo()) != null) {
                str2 = videoSourceInfo.LJI;
            }
            sb.append(str2);
            sb.append(" hashCode:");
            sb.append(hashCode());
            StringBuilderCache.release(sb);
            C1HSR c1hsr3 = this.a.LJI;
            if (c1hsr3 != null) {
                c1hsr3.responseRenderStart();
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseBufferingUpdate(i);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onFrameDraw(int i, Map map) {
            this.a.LIZJ(1001, i, null, map);
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseLoadStateChanged(i);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStreamChanged type:");
            sb.append(i);
            StringBuilderCache.release(sb);
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseStreamChanged(i);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoStreamBitrateChanged resolution:");
            sb.append(resolution.toString());
            StringBuilderCache.release(sb);
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseVideoStreamBitrateChanged(resolution, i);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
            C1HSR c1hsr;
            if (i != 1) {
                if (i == 2 && (c1hsr = this.a.LJI) != null) {
                    c1hsr.responseOnVideoPause();
                }
            } else {
                C1HSR c1hsr2 = this.a.LJI;
                if (c1hsr2 != null) {
                    c1hsr2.responseOnVideoPlay();
                }
            }
            C1HSR c1hsr3 = this.a.LJI;
            if (c1hsr3 != null) {
                c1hsr3.responsePlaybackStateChanged(i);
            }
        }

        @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
        public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null) {
                c1hsr.responseVideoSizeChanged(i, i2);
            }
        }
    };
    public C469640INb LIZIZ = new C0IM8() { // from class: X.0INb
        @Override // X.C0IM8
        public final void LIZIZ(int i, int i2, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("pts", i2);
            bundle.putString("info", str);
            this.LIZ.LIZJ(1002, 0, bundle, 0);
        }
    };
    public C469650INc LIZJ = new C469410IMe() { // from class: X.0INc
        @Override // X.C469410IMe
        public final void LIZLLL(int i, int i2) {
            Bundle bundle = new Bundle();
            bundle.putInt("success", i);
            bundle.putInt("subId", i2);
            this.LIZ.LIZJ(1005, 0, bundle, 0);
        }

        @Override // X.C469410IMe
        public final void LIZ(int i, String str) {
            Bundle bundle = new Bundle();
            bundle.putInt("code", i);
            try {
                bundle.putString("info", new JSONObject(str).optString("info"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.EngineCallback$3", "onSubInfoCallback", "java/lang/Exception", ProfileManager.VERSION);
            }
            this.LIZ.LIZJ(1004, 0, bundle, 0);
        }

        @Override // X.C469410IMe
        public final void LIZJ(Error error, String str) {
            C1HSR c1hsr = this.LIZ.LJI;
            if (c1hsr != null && c1hsr.getVideoInfoBean() != null) {
                C469670INe videoInfoBean = this.LIZ.LJI.getVideoInfoBean();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("list");
                        if (jSONArrayOptJSONArray != null) {
                            jSONArrayOptJSONArray.length();
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i).optInt("language_id");
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.inf7.VideoSubtitleInfo", "generateVideoSubtitleInfo", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                videoInfoBean.LIZIZ = new C469660INd(str);
            }
            this.LIZ.LIZJ(1003, 0, null, null);
        }
    };
    public C469710INi LIZLLL = new VideoInfoListener() { // from class: X.0INi
        @Override // com.ss.ttvideoengine.VideoInfoListener
        public final boolean onFetchedVideoInfo(VideoModel videoModel) {
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null && c1hsr.responseFetchedVideoModel(videoModel)) {
                return true;
            }
            return false;
        }
    };
    public C0INZ LJ = new VideoEngineInfoListener() { // from class: X.0INZ
        @Override // com.ss.ttvideoengine.VideoEngineInfoListener
        public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
            C1HSR c1hsr = this.a.LJI;
            if (c1hsr != null && c1hsr.getVideoInfoBean() != null) {
                C469670INe videoInfoBean = this.a.LJI.getVideoInfoBean();
                VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                HashMap map = new HashMap();
                videoEngineInfos2.setKey(videoEngineInfos.getKey());
                videoEngineInfos2.setUrlInfos(videoEngineInfos.getUrlInfos());
                videoEngineInfos2.setObject(videoEngineInfos.getObject());
                videoEngineInfos2.setUsingMDLHitCacheSize(videoEngineInfos.getUsingMDLHitCacheSize());
                String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
                if (!TextUtils.isEmpty(usingMDLPlayTaskKey)) {
                    videoEngineInfos2.setUsingMDLPlayTaskKey(usingMDLPlayTaskKey);
                }
                map.put(videoEngineInfos2.getKey(), videoEngineInfos2);
                videoInfoBean.LIZJ = new C469630INa(map);
            }
            C1HSR c1hsr2 = this.a.LJI;
            if (c1hsr2 != null) {
                c1hsr2.responseVideoEngineInfos(videoEngineInfos);
            }
        }
    };
    public TTVideoEngine LJFF;
    public C1HSR LJI;
    public Handler LJII;

    public final void LIZIZ() {
        TTVideoEngine tTVideoEngine = this.LJFF;
        if (tTVideoEngine != null) {
            tTVideoEngine.setVideoEngineSimpleCallback(null);
            this.LJFF.setVideoInfoListener(null);
            this.LJFF.setVideoEngineInfoListener(null);
            this.LJFF.setMaskInfoListener(null);
            this.LJFF.setSubInfoCallBack(null);
            this.LJFF.setABRListener(null);
        }
        this.LJFF = null;
    }

    public final void LIZ(TTVideoEngine tTVideoEngine) {
        this.LJFF = tTVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setVideoEngineSimpleCallback(this.LIZ);
            this.LJFF.setVideoInfoListener(this.LIZLLL);
            this.LJFF.setVideoEngineInfoListener(this.LJ);
            this.LJFF.setMaskInfoListener(this.LIZIZ);
            this.LJFF.setSubInfoCallBack(this.LIZJ);
        }
    }

    public final void LIZJ(int i, int i2, Bundle bundle, Object obj) {
        Handler handler = this.LJII;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(i);
            messageObtainMessage.arg1 = i2;
            messageObtainMessage.obj = obj;
            messageObtainMessage.setData(bundle);
            this.LJII.sendMessage(messageObtainMessage);
        }
    }
}
