package X;

import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.player.sdk.api.IPublishByCurrentUser;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.13Oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20044913Oi extends C20049813Qf {
    public static final IPublishByCurrentUser e = (IPublishByCurrentUser) InjectedConfigManager.getConfig(IPublishByCurrentUser.class);
    public static final IEventBusinessParamsSupplier f;
    public Map<String, ? extends Object> c;
    public final ConcurrentHashMap<String, Object> d;

    static {
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
        if (iEventBusinessParamsSupplier == null) {
            iEventBusinessParamsSupplier = IEventBusinessParamsSupplier.DEF;
        }
        f = iEventBusinessParamsSupplier;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.LIZ(new VideoEngineCallback() { // from class: X.13Xh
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
                public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                    VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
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
                public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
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
                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                    int iIntValue;
                    List<SimBitRate> bitRate;
                    String gearName;
                    SimVideoUrlModel simVideoUrlModelLIZIZ = C1232350i46.LIZ.LIZIZ();
                    C20044913Oi c20044913Oi = this.a;
                    ConcurrentHashMap<String, Object> concurrentHashMap = c20044913Oi.d;
                    if (simVideoUrlModelLIZIZ == null || !simVideoUrlModelLIZIZ.hasValidDash() || PlayerSettingCenter.getReportAllMediaType()) {
                        Object objLIZ = C20049913Qg.LIZ("gear_name", c20044913Oi.c);
                        if (objLIZ == null) {
                            objLIZ = "";
                        }
                        concurrentHashMap.put("initial_quality", objLIZ);
                        Integer num = (Integer) C20049913Qg.LIZ("quality_type", c20044913Oi.c);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        concurrentHashMap.put("initial_quality_type", Integer.valueOf(iIntValue));
                        JSONArray jSONArray = new JSONArray();
                        if (simVideoUrlModelLIZIZ != null && (bitRate = simVideoUrlModelLIZIZ.getBitRate()) != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(bitRate, 10));
                            for (SimBitRate simBitRate : bitRate) {
                                if (simBitRate == null || (gearName = simBitRate.getGearName()) == null) {
                                    gearName = "";
                                }
                                arrayList.add(gearName);
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next());
                            }
                        }
                        concurrentHashMap.put("gear_info_list", jSONArray);
                    }
                }
            });
        }
        C13XJ player2 = this.b.getPlayer();
        if (player2 != null) {
            player2.setVideoEngineGetInfoListener(new C0IM4() { // from class: X.13Oj
                @Override // X.C0IM4
                public final /* synthetic */ void getInfo() {
                }

                @Override // X.C0IM4
                public final Map LIZ() {
                    return this.LIZ.d;
                }
            });
        }
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIL() throws JSONException {
        Object obj;
        SimPlayOption simPlayOption;
        Map<String, String> mapLJFF = LJFF();
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = f;
        String sourceId = this.b.getSourceId();
        PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", this.c);
        if (prepareData != null && (simPlayOption = prepareData.LJZL) != null) {
            obj = simPlayOption.LJII;
        } else {
            obj = null;
        }
        Map<String, String> videoPlayEndInfo = iEventBusinessParamsSupplier.getVideoPlayEndInfo(sourceId, obj);
        Intrinsics.checkNotNullExpressionValue(videoPlayEndInfo, "getVideoPlayEndInfo(...)");
        ((HashMap) mapLJFF).putAll(videoPlayEndInfo);
        return mapLJFF;
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIIIZZ() throws JSONException {
        Object obj;
        String str;
        SimPlayOption simPlayOption;
        Map<String, String> mapLJFF = LJFF();
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = f;
        String sourceId = this.b.getSourceId();
        PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", this.c);
        Boolean boolValueOf = null;
        if (prepareData != null && (simPlayOption = prepareData.LJZL) != null) {
            obj = simPlayOption.LJII;
        } else {
            obj = null;
        }
        Map<String, String> videoPlayBlockInfo = iEventBusinessParamsSupplier.getVideoPlayBlockInfo(sourceId, obj);
        Intrinsics.checkNotNullExpressionValue(videoPlayBlockInfo, "getVideoPlayBlockInfo(...)");
        HashMap map = (HashMap) mapLJFF;
        map.putAll(videoPlayBlockInfo);
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            boolValueOf = Boolean.valueOf(player.isplaybackUsedSR());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_super_resolution", str);
        return mapLJFF;
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJJJJJ() throws JSONException {
        Object obj;
        String str;
        SimPlayOption simPlayOption;
        Map<String, String> mapLJFF = LJFF();
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = f;
        String sourceId = this.b.getSourceId();
        PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", this.c);
        Boolean boolValueOf = null;
        if (prepareData != null && (simPlayOption = prepareData.LJZL) != null) {
            obj = simPlayOption.LJII;
        } else {
            obj = null;
        }
        Map<String, String> videoPlayFail = iEventBusinessParamsSupplier.getVideoPlayFail(sourceId, obj);
        Intrinsics.checkNotNullExpressionValue(videoPlayFail, "getVideoPlayFail(...)");
        HashMap map = (HashMap) mapLJFF;
        map.putAll(videoPlayFail);
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            boolValueOf = Boolean.valueOf(player.isplaybackUsedSR());
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_super_resolution", str);
        return mapLJFF;
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIJ() throws JSONException {
        Object obj;
        C13OH c13oh;
        SimPlayOption simPlayOption;
        boolean z;
        Map<String, String> mapLJFF = LJFF();
        SessionManager sessionManager = SessionManager.LJJIIZ;
        String sourceId = this.b.getSourceId();
        synchronized (sessionManager) {
            obj = null;
            if (!TextUtils.isEmpty(sourceId)) {
                c13oh = sessionManager.LJIILLIIL.get(sourceId);
            } else {
                c13oh = null;
            }
        }
        if (c13oh != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = c13oh.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("mpc_event_info", str);
            String str3 = c13oh.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            linkedHashMap.put("medialist_portrait", str2);
            linkedHashMap.put("vision_quality_weight", String.valueOf(c13oh.LIZJ));
            linkedHashMap.put("vision_business_weight", String.valueOf(c13oh.LIZLLL));
            linkedHashMap.put("vision_smooth_weight", String.valueOf(c13oh.LJ));
            linkedHashMap.put("vision_light_score", String.valueOf(c13oh.LJFF));
            linkedHashMap.put("vision_quality_score", String.valueOf(c13oh.LJI));
            linkedHashMap.put("vision_smooth_score", String.valueOf(c13oh.LJII));
            linkedHashMap.put("vision_error_code", String.valueOf(c13oh.LJIIIIZZ));
            linkedHashMap.put("vision_reason", String.valueOf(c13oh.LJIIIZ));
            linkedHashMap.put("select_algo_type", String.valueOf(c13oh.LJIIJ));
            linkedHashMap.put("select_bitrate_type", String.valueOf(c13oh.LJIIJJI));
            linkedHashMap.put("user_choose_quality_mode", String.valueOf(c13oh.LJIIL));
            linkedHashMap.put("select_net_speed", String.valueOf(c13oh.LJIILIIL));
            linkedHashMap.put("vision_max_reward", String.valueOf(c13oh.LJIILJJIL));
            linkedHashMap.put("select_highest_bitrate", String.valueOf(c13oh.LJIILL));
            linkedHashMap.put("idx_offset_current", String.valueOf(c13oh.LJIILLIIL));
            linkedHashMap.put("vision_playlist_len", String.valueOf(c13oh.LJIIZILJ));
            if (c13oh.LJIJ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put("vision_select_message", c13oh.LJIJ);
            }
            ((HashMap) mapLJFF).putAll(linkedHashMap);
        }
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = f;
        String sourceId2 = this.b.getSourceId();
        PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", this.c);
        if (prepareData != null && (simPlayOption = prepareData.LJZL) != null) {
            obj = simPlayOption.LJII;
        }
        Map<String, String> videoPlayQualityInfo = iEventBusinessParamsSupplier.getVideoPlayQualityInfo(sourceId2, obj);
        Intrinsics.checkNotNullExpressionValue(videoPlayQualityInfo, "getVideoPlayQualityInfo(...)");
        ((HashMap) mapLJFF).putAll(videoPlayQualityInfo);
        return mapLJFF;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJFF() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20044913Oi.LJFF():java.util.Map");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20044913Oi(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
        this.d = new ConcurrentHashMap<>();
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.c = headers;
        this.d.clear();
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIIZILJ(Surface surface) {
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.k = false;
        }
        C13XJ player2 = this.b.getPlayer();
        if (player2 != null) {
            player2.l = false;
        }
    }
}
