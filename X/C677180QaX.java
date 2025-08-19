package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0QaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677180QaX extends C20049813Qf {
    public static boolean j = true;
    public boolean c;
    public long d;
    public String e;
    public Map<String, Object> f;
    public long g;
    public boolean h;
    public INorPrepareEventTimeListener i;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJ() {
        this.c = true;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJL() {
        this.h = false;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIIIZ() {
        this.c = false;
        j = false;
        this.h = false;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        player.LIZ(new VideoEngineCallback() { // from class: X.0QaW
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onError(Error error) {
                VideoEngineCallback.CC.$default$onError(this, error);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j2, long j3, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j2, j3, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                if (C677180QaX.j) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C677180QaX c677180QaX = this.a;
                    long j2 = jElapsedRealtime - c677180QaX.d;
                    INorPrepareEventTimeListener iNorPrepareEventTimeListener = c677180QaX.i;
                    if (iNorPrepareEventTimeListener != null) {
                        iNorPrepareEventTimeListener.LIZIZ(j2);
                    }
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                if (C677180QaX.j) {
                    C677180QaX.j = false;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C677180QaX c677180QaX = this.a;
                    long j2 = jElapsedRealtime - c677180QaX.d;
                    INorPrepareEventTimeListener iNorPrepareEventTimeListener = c677180QaX.i;
                    if (iNorPrepareEventTimeListener != null) {
                        iNorPrepareEventTimeListener.LIZ(j2);
                    }
                }
                this.a.h = true;
            }
        });
        player.b.LJFF(new VideoEngineInfoListener() { // from class: X.0QaY
            @Override // com.ss.ttvideoengine.VideoEngineInfoListener
            public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                int iIntValue;
                long jLongValue;
                String sourceId = this.a.b.getSourceId();
                if (this.a.i != null && videoEngineInfos != null && "firstframe_split".equals(videoEngineInfos.getKey())) {
                    String groupID = videoEngineInfos.getGroupID();
                    if (videoEngineInfos.getObject() != null && (videoEngineInfos.getObject() instanceof JSONObject)) {
                        this.a.i.LIZLLL(groupID, (JSONObject) videoEngineInfos.getObject());
                    }
                }
                if (this.a.i != null && videoEngineInfos != null && !TextUtils.isEmpty(sourceId)) {
                    if ("outsyncStartInfos".equals(videoEngineInfos.getKey()) || "outsyncEndInfos".equals(videoEngineInfos.getKey())) {
                        C677180QaX c677180QaX = this.a;
                        if (!c677180QaX.h) {
                            return;
                        }
                        if (!TextUtils.equals(c677180QaX.e, sourceId)) {
                            C677180QaX c677180QaX2 = this.a;
                            c677180QaX2.e = sourceId;
                            c677180QaX2.f = new HashMap();
                        }
                        if (this.a.f == null) {
                            return;
                        }
                        if ("outsyncStartInfos".equals(videoEngineInfos.getKey())) {
                            if (videoEngineInfos.getObject() != null && (videoEngineInfos.getObject() instanceof Map)) {
                                videoEngineInfos.getObject();
                                this.a.g = System.currentTimeMillis();
                                return;
                            }
                            return;
                        }
                        if (!"outsyncEndInfos".equals(videoEngineInfos.getKey()) || videoEngineInfos.getObject() == null || !(videoEngineInfos.getObject() instanceof Map)) {
                            return;
                        }
                        Map map = (Map) videoEngineInfos.getObject();
                        if (this.a.f.isEmpty()) {
                            this.a.f.put("min_out_sync_begin_pos", map.get("begin_pos"));
                        }
                        if (this.a.f.get("min_out_sync_end_pos") == null) {
                            this.a.f.put("min_out_sync_end_pos", map.get("end_pos"));
                        }
                        if (this.a.f.get("out_sync_video_origin_fps") == null) {
                            this.a.f.put("out_sync_video_origin_fps", map.get("container_fps"));
                        }
                        if (this.a.f.get("out_sync_video_render_fps") == null) {
                            this.a.f.put("out_sync_video_render_fps", map.get("video_out_fps"));
                        }
                        if (this.a.f.get("out_sync_total_count") instanceof Integer) {
                            iIntValue = ((Integer) this.a.f.get("out_sync_total_count")).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        this.a.f.put("out_sync_total_count", Integer.valueOf(iIntValue + 1));
                        C677180QaX c677180QaX3 = this.a;
                        if (c677180QaX3.g >= 0) {
                            if (c677180QaX3.f.get("out_sync_total_duration") instanceof Long) {
                                jLongValue = ((Long) this.a.f.get("out_sync_total_duration")).longValue();
                            } else {
                                jLongValue = 0;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C677180QaX c677180QaX4 = this.a;
                            long j2 = jCurrentTimeMillis - c677180QaX4.g;
                            c677180QaX4.g = -1L;
                            if (j2 > 0) {
                                c677180QaX4.f.put("out_sync_total_duration", Long.valueOf(jLongValue + j2));
                            }
                        }
                        if (this.a.f.get("out_sync_max_decode_time") == null && (map.get("decode_time") instanceof Long)) {
                            this.a.f.put("out_sync_max_decode_time", map.get("decode_time"));
                        } else if (this.a.f.get("out_sync_max_decode_time") instanceof Long) {
                            long jLongValue2 = ((Long) this.a.f.get("out_sync_max_decode_time")).longValue();
                            if ((map.get("decode_time") instanceof Long) && ((Long) map.get("decode_time")).longValue() > jLongValue2) {
                                this.a.f.put("out_sync_max_decode_time", map.get("decode_time"));
                            }
                        }
                        if (this.a.f.get("out_sync_clock_diff") == null && (map.get("clock_diff") instanceof Long)) {
                            this.a.f.put("out_sync_clock_diff", map.get("clock_diff"));
                        } else if (this.a.f.get("out_sync_clock_diff") instanceof Long) {
                            long jLongValue3 = ((Long) this.a.f.get("out_sync_clock_diff")).longValue();
                            if ((map.get("clock_diff") instanceof Long) && ((Long) map.get("clock_diff")).longValue() < jLongValue3) {
                                this.a.f.put("out_sync_clock_diff", map.get("clock_diff"));
                            }
                        }
                        if (this.a.f.get("out_sync_video_total_drop_count") == null && (map.get("render_drop_cnt") instanceof Integer)) {
                            this.a.f.put("out_sync_video_total_drop_count", map.get("render_drop_cnt"));
                        } else if (this.a.f.get("out_sync_video_total_drop_count") instanceof Integer) {
                            int iIntValue2 = ((Integer) this.a.f.get("out_sync_video_total_drop_count")).intValue();
                            if (map.get("render_drop_cnt") instanceof Integer) {
                                this.a.f.put("out_sync_video_total_drop_count", Integer.valueOf(iIntValue2 + ((Integer) map.get("render_drop_cnt")).intValue()));
                            }
                        }
                        C677180QaX c677180QaX5 = this.a;
                        c677180QaX5.i.LIZJ(sourceId, c677180QaX5.f);
                    }
                }
            }
        });
    }

    public C677180QaX(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        if (this.c) {
            j = false;
        }
        if (j) {
            this.d = SystemClock.elapsedRealtime();
        }
        this.c = false;
    }
}
