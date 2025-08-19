package com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui;

import X.C04YG;
import X.C06HH;
import X.C075T;
import X.C075V;
import X.C075W;
import X.C075Y;
import X.C07NN;
import X.C1641006Nx;
import X.C1768106pQ;
import X.C1784706s6;
import X.C1786206sL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1785106sA;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastOptionResolutionStrategyInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastGetPlayInfoCallback;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastLoadingView;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.utils.CastConstants;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveCastSourceUIDepend implements ILiveCastSourceUIDepend {
    public static String LJIIL = "";
    public static CastConstants.CastUrlType LJIILIIL = CastConstants.CastUrlType.NONE;
    public static final Map<Integer, Boolean> LJIILJJIL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(100000, Boolean.TRUE));
    public final WeakReference<DataCenter> LIZ;
    public final WeakReference<InterfaceC1785106sA> LIZIZ;
    public final Room LIZLLL;
    public Room LJ;
    public Room LJFF;
    public Room LJI;
    public boolean LJII;
    public final JSONObject LJIIJ;
    public final C075T LJIIJJI;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(77));
    public final Map<CastConstants.CastUrlType, List<LiveCoreSDKData.Quality>> LJIIIIZZ = new LinkedHashMap();
    public final Map<CastConstants.CastUrlType, Map<String, String>> LJIIIZ = new LinkedHashMap();

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean canLandscapeExpandControlView() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean customChangeEpisode() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean customChangeResolution() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean enableHalfControlViewGesture() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean enableLandscapeControlViewGesture() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String getAlbumId() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getHalfControlStyle() {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getSceneId() {
        return 104;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean isMatchRoom() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean needControlClickEventPassThrough() {
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ void onControlPageClose(Context context, boolean z, int i) {
        ILiveCastSourceUIDepend.CC.$default$onControlPageClose(this, context, z, i);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean searchNeedStartControl() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void showCastControlView() {
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean showHalfControlBackIcon() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean showHalfPlayController() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean showLandscapePlayController() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean showLandscapeSearchMaskBg() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final /* synthetic */ boolean supportChangeResolution() {
        return ILiveCastSourceUIDepend.CC.$default$supportChangeResolution(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean supportEpisode() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final ILiveCastMatchRoomLandScapeAnimCallback getMatchRoomLandScapeAnimCallback() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return LJIILJJIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x032c A[Catch: all -> 0x05ae, TryCatch #10 {all -> 0x05ae, blocks: (B:103:0x02d7, B:107:0x0315, B:111:0x0320, B:113:0x032c, B:114:0x0330, B:116:0x0336, B:121:0x0349, B:122:0x0354, B:124:0x035c), top: B:345:0x02d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0578 A[Catch: all -> 0x05ac, TryCatch #6 {all -> 0x05ac, blocks: (B:191:0x0506, B:193:0x0532, B:195:0x0538, B:198:0x0540, B:201:0x0548, B:202:0x054d, B:217:0x0572, B:219:0x0578, B:221:0x057e, B:223:0x0588, B:225:0x058c, B:227:0x059f, B:228:0x05a5), top: B:338:0x0506 }] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05a5 A[Catch: all -> 0x05ac, TRY_LEAVE, TryCatch #6 {all -> 0x05ac, blocks: (B:191:0x0506, B:193:0x0532, B:195:0x0538, B:198:0x0540, B:201:0x0548, B:202:0x054d, B:217:0x0572, B:219:0x0578, B:221:0x057e, B:223:0x0588, B:225:0x058c, B:227:0x059f, B:228:0x05a5), top: B:338:0x0506 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0629 A[PHI: r34
      0x0629: PHI (r34v2 java.lang.String) = (r34v1 java.lang.String), (r34v4 java.lang.String), (r34v4 java.lang.String) binds: [B:247:0x0627, B:58:0x0146, B:60:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x065a A[LOOP:2: B:254:0x0654->B:256:0x065a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0869 A[PHI: r1 r18 r19 r20
      0x0869: PHI (r1v65 int) = (r1v11 int), (r1v72 int) binds: [B:242:0x0615, B:260:0x068f] A[DONT_GENERATE, DONT_INLINE]
      0x0869: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v3 java.lang.String) binds: [B:242:0x0615, B:260:0x068f] A[DONT_GENERATE, DONT_INLINE]
      0x0869: PHI (r19v1 com.bytedance.android.livesdk.castscreen.utils.CastConstants$CastUrlType) = 
      (r19v0 com.bytedance.android.livesdk.castscreen.utils.CastConstants$CastUrlType)
      (r19v3 com.bytedance.android.livesdk.castscreen.utils.CastConstants$CastUrlType)
     binds: [B:242:0x0615, B:260:0x068f] A[DONT_GENERATE, DONT_INLINE]
      0x0869: PHI (r20v2 java.util.List<com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo>) = 
      (r20v5 java.util.List<com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo>)
      (r20v6 java.util.List<com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo>)
     binds: [B:242:0x0615, B:260:0x068f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0506 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0 A[Catch: all -> 0x062f, TryCatch #12 {all -> 0x062f, blocks: (B:31:0x00b4, B:33:0x00c0, B:35:0x00c5, B:37:0x00cb, B:39:0x00d3), top: B:349:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027d A[Catch: JSONException -> 0x02a2, TryCatch #0 {JSONException -> 0x02a2, blocks: (B:92:0x0270, B:94:0x027d, B:96:0x0283, B:98:0x0289), top: B:326:0x0270 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo LIZJ(java.lang.StringBuilder r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend.LIZJ(java.lang.StringBuilder):com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo");
    }

    public final IHostLiveByteCast LJI() {
        return (IHostLiveByteCast) this.LIZJ.getValue();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final LiveCastDanmakuSetting getDanmakuSetting() {
        return C1786206sL.LIZJ(this.LIZ.get());
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String getVideoId() {
        String idStr;
        Room room = this.LIZLLL;
        if (room == null || (idStr = room.getIdStr()) == null) {
            return "";
        }
        return idStr;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Boolean isPad() {
        return Boolean.valueOf(PadConfigUtils.LIZJ());
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean isPaidRoom() {
        return C07NN.LIZJ(this.LIZLLL).ch();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String playerResolution() {
        LiveCoreSDKData.Quality qualityLIZIZ = AudienceVideoResolutionManager.LIZIZ();
        if (qualityLIZIZ != null) {
            return qualityLIZIZ.sdkKey;
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Integer getControlViewParentHeight() {
        InterfaceC1785106sA interfaceC1785106sA = this.LIZIZ.get();
        if (interfaceC1785106sA != null) {
            return interfaceC1785106sA.LJII();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Integer getControlViewParentWidth() {
        InterfaceC1785106sA interfaceC1785106sA = this.LIZIZ.get();
        if (interfaceC1785106sA != null) {
            return interfaceC1785106sA.LJI();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final LiveCastLiveScreenMode getLiveScreenMode() {
        InterfaceC1785106sA interfaceC1785106sA = this.LIZIZ.get();
        if (interfaceC1785106sA != null) {
            return interfaceC1785106sA.LIZJ();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        Room room;
        String str = LiveByteCastUIManager.LIZ;
        DataCenter dataCenter = this.LIZ.get();
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        if (LiveByteCastUIManager.LJIILIIL(room)) {
            return 1;
        }
        return 2;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Long getSearchTimeoutPeriodWifiXsg() {
        IHostLiveByteCast iHostLiveByteCast;
        if (C075W.LIZ.getValue().booleanValue() || (iHostLiveByteCast = (IHostLiveByteCast) ServiceManager.getService(IHostLiveByteCast.class)) == null) {
            return null;
        }
        return iHostLiveByteCast.getSearchTimeoutPeriodWifiXsg();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Integer getSearchViewTargetHeight() {
        InterfaceC1785106sA interfaceC1785106sA = this.LIZIZ.get();
        if (interfaceC1785106sA == null) {
            return null;
        }
        Integer numLIZIZ = interfaceC1785106sA.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
            return null;
        }
        return numLIZIZ;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final String getUISettings() {
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        Room room = this.LIZLLL;
        if (room != null) {
            return LiveByteCastUIHelper.LIZIZ.get(Long.valueOf(room.getId()));
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean isReplayRoom() {
        Episode episode;
        DataCenter dataCenter = this.LIZ.get();
        if (dataCenter == null || (episode = DataCenterExtensionsKt.episode(dataCenter)) == null || !episode.isReplay()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final Boolean isXsgDeviceShowNotBDLink() {
        IHostLiveByteCast iHostLiveByteCast;
        if (C075W.LIZ.getValue().booleanValue() || (iHostLiveByteCast = (IHostLiveByteCast) ServiceManager.getService(IHostLiveByteCast.class)) == null) {
            return null;
        }
        return iHostLiveByteCast.isXsgDeviceShowNotBDLink();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onExitCasting() {
        InterfaceC1785106sA interfaceC1785106sA = this.LIZIZ.get();
        if (interfaceC1785106sA != null) {
            interfaceC1785106sA.LJ();
        }
        LiveByteCastManager.LJFF();
        LiveByteCastManager.LJ(this.LIZ.get());
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean supportFoldMode() {
        Room room;
        String str = LiveByteCastUIManager.LIZ;
        DataCenter dataCenter = this.LIZ.get();
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        if (LiveByteCastUIManager.LIZIZ(room)) {
            LiveByteCastUIManager.LJI(room);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final int getMaxRoomResolution() {
        List<LiveCoreSDKData.Quality> listLJIIIIZZ = LJIIIIZZ(LJ(), CastConstants.CastUrlType.H264);
        int iLJIIIIZZ = 0;
        if (listLJIIIIZZ != null && listLJIIIIZZ.size() > 0) {
            Lazy lazy = LiveByteCastUIHelper.LIZ;
            iLJIIIIZZ = LiveByteCastUIHelper.LJIIIIZZ(listLJIIIIZZ.get(0).resolution);
            int iLJIIIIZZ2 = LiveByteCastUIHelper.LJIIIIZZ(listLJIIIIZZ.get(listLJIIIIZZ.size() - 1).resolution);
            if (iLJIIIIZZ <= iLJIIIIZZ2) {
                return iLJIIIIZZ2;
            }
        }
        return iLJIIIIZZ;
    }

    public final long LJ() {
        Room room;
        EpisodeExtraInfo episodeComponentData;
        InterfaceC1162204Zt<Long> cameraId;
        Room room2;
        DataCenter dataCenter = this.LIZ.get();
        if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null && LiveByteCastUIManager.LJI.b == room2.getRoomId()) {
            return LiveByteCastUIManager.LJI.c;
        }
        long jLongValue = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZ.get(), 0L, 2);
        if (roomContextLIZLLL != null && (cameraId = roomContextLIZLLL.getCameraId()) != null) {
            jLongValue = cameraId.getValue().longValue();
        } else {
            DataCenter dataCenter2 = this.LIZ.get();
            if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && (episodeComponentData = room.getEpisodeComponentData()) != null) {
                jLongValue = episodeComponentData.defaultCameraId;
            }
        }
        LiveByteCastUIManager.LJI.bl1(this.LIZ.get());
        return jLongValue;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final LiveCastOptionResolutionStrategyInfo getResolutionStrategyInfo() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
        JSONObject castUISettings;
        String strOptString;
        StringBuilder sb = StringBuilderCache.get();
        String str = "鲜时光";
        if (LiveByteCastUIManager.LJIIZILJ() && (iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ()) != null && (castUISettings = iHostLiveByteCastLJIIIIZZ.getCastUISettings()) != null && (strOptString = castUISettings.optString("should_weaken", "鲜时光")) != null) {
            str = strOptString;
        }
        sb.append(str);
        sb.append("专享");
        LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfo = new LiveCastOptionResolutionStrategyInfo(true, 8294400, StringBuilderCache.release(sb), "享4K", "", "");
        LiveCastOptionResolutionStrategyInfo liveCastOptionResolutionStrategyInfoLJIIJJI = LiveByteCastUIManager.LJIIJJI();
        if (liveCastOptionResolutionStrategyInfoLJIIJJI != null) {
            return liveCastOptionResolutionStrategyInfoLJIIJJI;
        }
        return liveCastOptionResolutionStrategyInfo;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void changeLiveFlow() throws JSONException {
        CastConstants.CastUrlType castUrlType;
        if (LJIILIIL == CastConstants.CastUrlType.NONE) {
            LJIILIIL = CastConstants.CastUrlType.H264;
        }
        CastConstants.CastUrlType currentCastUrlType = LJIILIIL;
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        Room room = this.LIZLLL;
        Set types = ((LinkedHashMap) this.LJIIIZ).keySet();
        Intrinsics.checkNotNullParameter(currentCastUrlType, "currentCastUrlType");
        Intrinsics.checkNotNullParameter(types, "types");
        List listLJII = LiveByteCastUIHelper.LJII(room);
        int iIndexOf = listLJII.indexOf(currentCastUrlType);
        int size = listLJII.size();
        while (true) {
            int i = size - 1;
            if (size > 0) {
                iIndexOf = (iIndexOf + 1) % listLJII.size();
                if (types.contains(listLJII.get(iIndexOf))) {
                    castUrlType = (CastConstants.CastUrlType) listLJII.get(iIndexOf);
                    break;
                }
                size = i;
            } else {
                castUrlType = currentCastUrlType;
                break;
            }
        }
        LJIILIIL = castUrlType;
        LiveByteCastUIManager.LJII();
        ToastUtil.centerToast(R.string.__res_0x7f1192d8);
        Lazy lazy2 = LiveByteCastUIEventHelper.LIZ;
        DataCenter dataCenter = this.LIZ.get();
        String oldFlow = currentCastUrlType.getLogNameStr();
        String newFlow = LJIILIIL.getLogNameStr();
        Intrinsics.checkNotNullParameter(oldFlow, "oldFlow");
        Intrinsics.checkNotNullParameter(newFlow, "newFlow");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cast_status", LiveByteCastUIManager.LIZ);
        jSONObject.put("old_flow", oldFlow);
        jSONObject.put("new_flow", newFlow);
        LiveByteCastUIEventHelper.LJ("livesdk_castsdk_mobile_change_live_flow", dataCenter, jSONObject);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void LIZ(String toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        ToastUtil.centerToast(toast);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final ILiveCastLoadingView getHostLoadingView(Context context) {
        if (context == null) {
            return null;
        }
        return new LiveCastLoadingView(context);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onChangeResolution(LiveCastResolutionInfo liveCastResolutionInfo) {
        String showResolution;
        if (liveCastResolutionInfo == null || (showResolution = liveCastResolutionInfo.getShowResolution()) == null) {
            showResolution = "";
        }
        LJIIL = showResolution;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean onKeyEvent(KeyEvent keyEvent) {
        InterfaceC1785106sA interfaceC1785106sA = this.LIZIZ.get();
        if (interfaceC1785106sA != null) {
            interfaceC1785106sA.onKeyEvent(keyEvent);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onPlayStatus(int i) {
        ILivePlayerClient currentClient;
        ILivePlayerClient currentClient2;
        if (i == 1) {
            ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient3 != null && !currentClient3.isMute() && (currentClient2 = LivePlatformPlayerManager.getCurrentClient()) != null) {
                currentClient2.mute("LiveCastSourceUIDepend.onPlayStatus");
                return;
            }
            return;
        }
        ILivePlayerClient currentClient4 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient4 == null || !currentClient4.isMute() || (currentClient = LivePlatformPlayerManager.getCurrentClient()) == null) {
            return;
        }
        currentClient.unmute("LiveCastSourceUIDepend.onPlayStatus");
    }

    public final CastConstants.CastUrlType LJIIJJI(StringBuilder sb) {
        ILiveCastSourceUIDevice castingDevice;
        JSONObject jSONObjectCommonParams;
        JSONObject jSONObjectOptJSONObject;
        String videoId;
        String idStr;
        Room room;
        LiveCastPlayInfo castingPlayInfo;
        StringBuilder sb2 = new StringBuilder();
        Object obj = null;
        if (Intrinsics.areEqual(C075Y.LIZ.getValue(), Boolean.FALSE)) {
            IHostLiveByteCast iHostLiveByteCastLJI = LJI();
            if (iHostLiveByteCastLJI != null && (castingPlayInfo = iHostLiveByteCastLJI.getCastingPlayInfo()) != null) {
                videoId = castingPlayInfo.getVideoId();
            } else {
                videoId = null;
            }
            DataCenter dataCenter = this.LIZ.get();
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("1:");
            sb3.append(videoId);
            sb3.append('-');
            sb3.append(idStr);
            sb2.append(StringBuilderCache.release(sb3));
            if (videoId == null || !Intrinsics.areEqual(videoId, idStr)) {
                LJIILIIL = CastConstants.CastUrlType.NONE;
            }
        }
        if (((LinkedHashMap) this.LJIIIZ).get(LJIILIIL) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(",2:");
            sb4.append(LJIILIIL.getNameStr());
            sb2.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(",matchCastUrlType(");
            sb5.append((Object) sb2);
            sb5.append(')');
            sb.append(StringBuilderCache.release(sb5));
            return LJIILIIL;
        }
        ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) LiveByteCastUIHelper.LIZ.getValue();
        if (iLiveCastSourceUIManager != null && (castingDevice = iLiveCastSourceUIManager.getCastingDevice()) != null && (jSONObjectCommonParams = castingDevice.commonParams()) != null && (jSONObjectOptJSONObject = jSONObjectCommonParams.optJSONObject("player_config")) != null && jSONObjectOptJSONObject.optInt("h265_enable", 0) == 1) {
            Map<CastConstants.CastUrlType, Map<String, String>> map = this.LJIIIZ;
            CastConstants.CastUrlType castUrlType = CastConstants.CastUrlType.H265;
            if (map.containsKey(castUrlType)) {
                sb2.append(",3");
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(",matchCastUrlType(");
                sb6.append((Object) sb2);
                sb6.append(')');
                sb.append(StringBuilderCache.release(sb6));
                LJIILIIL = castUrlType;
                return castUrlType;
            }
        }
        Iterator it = LiveByteCastUIHelper.LJII(this.LIZLLL).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (this.LJIIIZ.containsKey(next)) {
                obj = next;
                break;
            }
        }
        CastConstants.CastUrlType castUrlType2 = (CastConstants.CastUrlType) obj;
        if (castUrlType2 != null && ((LinkedHashMap) this.LJIIIZ).get(castUrlType2) != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(",4:");
            sb7.append(castUrlType2);
            sb2.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(",matchCastUrlType(");
            sb8.append((Object) sb2);
            sb8.append(')');
            sb.append(StringBuilderCache.release(sb8));
            LJIILIIL = castUrlType2;
            return castUrlType2;
        }
        CastConstants.CastUrlType castUrlType3 = (CastConstants.CastUrlType) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.LJIIIZ).keySet());
        if (castUrlType3 == null) {
            castUrlType3 = CastConstants.CastUrlType.NONE;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(",5:");
        sb9.append(castUrlType3);
        sb2.append(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(",matchCastUrlType(");
        sb10.append((Object) sb2);
        sb10.append(')');
        sb.append(StringBuilderCache.release(sb10));
        LJIILIIL = castUrlType3;
        return castUrlType3;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0191  */
    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void appendLogExtra(org.json.JSONObject r9) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend.appendLogExtra(org.json.JSONObject):void");
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void getPlayInfo(final ILiveCastGetPlayInfoCallback callback) throws JSONException {
        String requestId;
        String idStr;
        String title;
        String nickName;
        LiveCastPlayInfo castingPlayInfo;
        LiveCastLiveInfo liveInfo;
        boolean z;
        User owner;
        Intrinsics.checkNotNullParameter(callback, "callback");
        final StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestId=");
        Room room = this.LIZLLL;
        Long lValueOf = null;
        if (room != null) {
            requestId = room.getRequestId();
        } else {
            requestId = null;
        }
        sb2.append(requestId);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(",roomId=");
        Room room2 = this.LIZLLL;
        if (room2 != null) {
            idStr = room2.getIdStr();
        } else {
            idStr = null;
        }
        sb3.append(idStr);
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(",title=");
        Room room3 = this.LIZLLL;
        if (room3 != null) {
            title = room3.getTitle();
        } else {
            title = null;
        }
        sb4.append(title);
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(",userName=");
        Room room4 = this.LIZLLL;
        if (room4 != null && (owner = room4.getOwner()) != null) {
            nickName = owner.getNickName();
        } else {
            nickName = null;
        }
        sb5.append(nickName);
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(",cameraId=");
        C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
        sb6.append(c1768106pQ.c);
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(",cameraIdFrom=");
        sb7.append(c1768106pQ.d);
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = new StringBuilder();
        boolean z2 = true;
        if (!this.LJII) {
            sb8.append("2");
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(",needFetchNewPlayInfo(");
            sb9.append((Object) sb8);
            sb9.append(')');
            sb.append(StringBuilderCache.release(sb9));
        } else if (c1768106pQ.f) {
            sb8.append("3");
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(",needFetchNewPlayInfo(");
            sb10.append((Object) sb8);
            sb10.append(')');
            sb.append(StringBuilderCache.release(sb10));
        } else {
            long j = c1768106pQ.c;
            IHostLiveByteCast iHostLiveByteCastLJI = LJI();
            if (iHostLiveByteCastLJI != null && (castingPlayInfo = iHostLiveByteCastLJI.getCastingPlayInfo()) != null && (liveInfo = castingPlayInfo.getLiveInfo()) != null && (lValueOf = Long.valueOf(liveInfo.getCameraId())) != null && j == lValueOf.longValue()) {
                sb8.append("5");
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(",needFetchNewPlayInfo(");
                sb11.append((Object) sb8);
                sb11.append(')');
                sb.append(StringBuilderCache.release(sb11));
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(",2:");
                if (this.LJFF != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb12.append(z);
                sb12.append('-');
                if (this.LJI == null) {
                    z2 = false;
                }
                sb12.append(z2);
                sb.append(StringBuilderCache.release(sb12));
                LJIIL(false, callback, sb);
                return;
            }
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("4:");
            sb13.append(j);
            sb13.append('-');
            sb13.append(lValueOf);
            sb8.append(StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(",needFetchNewPlayInfo(");
            sb14.append((Object) sb8);
            sb14.append(')');
            sb.append(StringBuilderCache.release(sb14));
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        LiveByteCastUIHelper.LIZJ(this.LIZLLL, "cast_stream_new", "cast_stream_origin", "get_play_info", true, Boolean.valueOf(c1768106pQ.f), new Function2<Room, Room, Unit>() { // from class: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend.getPlayInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Room room5, Room room6) throws JSONException {
                boolean z3;
                boolean z4;
                Room room7 = room5;
                Room room8 = room6;
                LiveCastSourceUIDepend liveCastSourceUIDepend = LiveCastSourceUIDepend.this;
                liveCastSourceUIDepend.LJFF = room7;
                liveCastSourceUIDepend.LJI = room8;
                boolean z5 = false;
                if (room7 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                liveCastSourceUIDepend.LJII = z3;
                StringBuilder sb15 = sb;
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(",1:");
                if (room7 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sb16.append(z4);
                sb16.append('-');
                if (room8 != null) {
                    z5 = true;
                }
                sb16.append(z5);
                sb15.append(StringBuilderCache.release(sb16));
                LiveCastSourceUIDepend.this.LJIIL(true, callback, sb);
                return Unit.INSTANCE;
            }
        });
    }

    public static String LJIIIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final StreamUrl LJIIJ(long j, Room room) {
        IBaseStreamUrl iBaseStreamUrl;
        VSCameraInfo vSCameraInfoLJFF = LJFF(j, room);
        if (vSCameraInfoLJFF != null && (iBaseStreamUrl = vSCameraInfoLJFF.streamUrl) != null) {
            return (StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, iBaseStreamUrl);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        IHostLiveByteCast iHostLiveByteCastLJI = LJI();
        if (iHostLiveByteCastLJI != null) {
            return iHostLiveByteCastLJI.useRouteOutCertIdToIntent("104", context, intent);
        }
        return false;
    }

    public static boolean LJII(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (Intrinsics.areEqual(C075V.LIZ.getValue(), Boolean.FALSE) || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str)) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("main")) == null) {
            return false;
        }
        return jSONObjectOptJSONObject3.optBoolean("enableEncryption");
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final boolean openWebPage(Context context, String url) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (getLiveScreenMode() == LiveCastLiveScreenMode.FULL_SCREEN && !isPad().booleanValue()) {
            C1641006Nx.h.getClass();
            C1641006Nx c1641006NxLIZ = C06HH.LIZ();
            if (c1641006NxLIZ != null && (interfaceC1162204ZtAl1 = c1641006NxLIZ.al1()) != null) {
                interfaceC1162204ZtAl1.setValue(url);
                return true;
            }
            return true;
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler == null) {
            return true;
        }
        iBaseLiveActionHandler.handle(context, url);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.075T] */
    public LiveCastSourceUIDepend(WeakReference weakReference, WeakReference weakReference2) {
        Room room;
        String videoId;
        Room room2;
        LiveCastPlayInfo castingPlayInfo;
        this.LIZ = weakReference;
        this.LIZIZ = weakReference2;
        Lazy lazy = LiveByteCastUIEventHelper.LIZ;
        DataCenter dataCenter = (DataCenter) weakReference.get();
        JSONObject jSONObject = new JSONObject();
        LiveByteCastUIEventHelper.LIZ(dataCenter, jSONObject);
        this.LJIIJ = jSONObject;
        DataCenter dataCenter2 = (DataCenter) weakReference.get();
        String idStr = null;
        if (dataCenter2 != null) {
            room = DataCenterExtensionsKt.room(dataCenter2);
        } else {
            room = null;
        }
        this.LIZLLL = room;
        IHostLiveByteCast iHostLiveByteCastLJI = LJI();
        if (iHostLiveByteCastLJI != null && (castingPlayInfo = iHostLiveByteCastLJI.getCastingPlayInfo()) != null) {
            videoId = castingPlayInfo.getVideoId();
        } else {
            videoId = null;
        }
        DataCenter dataCenter3 = (DataCenter) weakReference.get();
        if (dataCenter3 != null && (room2 = DataCenterExtensionsKt.room(dataCenter3)) != null) {
            idStr = room2.getIdStr();
        }
        if (Intrinsics.areEqual(C075Y.LIZ.getValue(), Boolean.FALSE) && !Intrinsics.areEqual(videoId, idStr)) {
            LJIILIIL = CastConstants.CastUrlType.NONE;
        }
        if (Intrinsics.areEqual(LJIIL, "兼容")) {
            LJIIL = "";
        }
        this.LJIIJJI = new ILiveCastMatchRoomLandScapeAnimCallback() { // from class: X.075T
            @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback
            public final void dismissDialog() {
                this.LIZ.getClass();
                if (C1646530sq8.LIZ.getValue().LJIILIIL()) {
                    MatchRoomLandScapeAnimUtil.LIZ.LJI("LiveCastSourceUIDepend");
                }
                C07F3.LIZLLL().LJFF();
            }

            @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback
            public final void showDialog(Integer num, Dialog dialog) {
                C06XK c06xkProvideVSPlayerViewControlService;
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.LIZ.LIZ.get())) != null) {
                    c06xkProvideVSPlayerViewControlService.setVisibilityStatus(false);
                }
                this.LIZ.getClass();
                if (C1646530sq8.LIZ.getValue().LJIILIIL()) {
                    MatchRoomLandScapeAnimUtil.LIZ.getClass();
                    MatchRoomLandScapeAnimUtil.LJIJI("LiveCastSourceUIDepend", dialog, num);
                }
                C07F3.LIZLLL().LIZ();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo LJFF(long r9, com.bytedance.android.livesdkapi.depend.model.live.Room r11) {
        /*
            r8 = this;
            r5 = 0
            if (r11 != 0) goto L4
            return r5
        L4:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZLLL
            r3 = 0
            if (r0 == 0) goto L9d
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r0.getEpisodeComponentData()
            if (r0 == 0) goto L9d
            long r0 = r0.defaultCameraId
        L12:
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 == 0) goto L41
            r1 = -1
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 == 0) goto L41
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r11.getEpisodeComponentData()
            if (r0 == 0) goto L41
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo> r0 = r0.cameraInfos
            if (r0 == 0) goto L41
            java.util.Iterator r7 = r0.iterator()
        L2a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r2 = r7.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r0
            long r0 = r0.cameraId
            int r6 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r6 != 0) goto L2a
        L3d:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r2 = (com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo) r2
            if (r2 != 0) goto L96
        L41:
            com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo
            r2.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZLLL
            if (r0 == 0) goto L52
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r0.getEpisodeComponentData()
            if (r0 == 0) goto L52
            long r3 = r0.defaultCameraId
        L52:
            r2.cameraId = r3
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.cameraIdStr = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZLLL
            if (r0 == 0) goto L68
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r0.getEpisodeComponentData()
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.mainCameraTitle
            if (r0 != 0) goto L70
        L68:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZLLL
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getTitle()
        L70:
            r2.title = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZLLL
            if (r0 == 0) goto L97
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r0.getEpisodeComponentData()
            if (r0 == 0) goto L97
            com.bytedance.android.live.api.IImageModel r0 = r0.mainCameraCover
        L7e:
            r2.cover = r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.LIZLLL
            if (r0 == 0) goto L88
            com.bytedance.android.live.base.model.ImageModel r5 = r0.getCover()
        L88:
            r2.verticalCover = r5
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r11.getStreamUrl()
            r2.streamUrl = r0
            int r0 = X.C18470075d.LIZIZ(r11)
            r2.style = r0
        L96:
            return r2
        L97:
            r0 = r5
            goto L7e
        L99:
            r0 = r5
            goto L70
        L9b:
            r2 = r5
            goto L3d
        L9d:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend.LJFF(long, com.bytedance.android.livesdkapi.depend.model.live.Room):com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.Quality> LJIIIIZZ(long r8, com.bytedance.android.livesdk.castscreen.utils.CastConstants.CastUrlType r10) {
        /*
            r7 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = r7.LJFF
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r7.LJI
            com.bytedance.android.livesdk.castscreen.utils.CastConstants$CastUrlType r0 = com.bytedance.android.livesdk.castscreen.utils.CastConstants.CastUrlType.H265
            if (r10 != r0) goto Lb
            r0 = r2
            r2 = r5
            r5 = r0
        Lb:
            X.04YG r6 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.DataCenter> r0 = r7.LIZ
            java.lang.Object r1 = r0.get()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = (com.bytedance.ies.sdk.widgets.DataCenter) r1
            r3 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r6, r1, r3, r0)
            if (r0 == 0) goto Lec
            boolean r1 = r0.Go1()
            r0 = 1
            if (r1 != r0) goto Lec
        L25:
            r3 = 0
            if (r0 == 0) goto Lb5
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r5)
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl$PlaySetting r0 = r0.play
            if (r0 == 0) goto L56
            java.lang.String r1 = r0.getVertical()
            if (r1 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r5)
            if (r0 == 0) goto L56
            java.util.Map<java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData> r0 = r0.pullDatas
            if (r0 == 0) goto L56
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.PullData) r0
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options r0 = r0.getOptions()
            if (r0 == 0) goto L56
            java.util.List r0 = r0.getQualityList()
            if (r0 != 0) goto Lef
        L56:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r2)
            if (r0 == 0) goto L84
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl$PlaySetting r0 = r0.play
            if (r0 == 0) goto L84
            java.lang.String r1 = r0.getVertical()
            if (r1 == 0) goto L84
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r2)
            if (r0 == 0) goto L84
            java.util.Map<java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData> r0 = r0.pullDatas
            if (r0 == 0) goto L84
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.PullData) r0
            if (r0 == 0) goto L84
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options r0 = r0.getOptions()
            if (r0 == 0) goto L84
            java.util.List r0 = r0.getQualityList()
            if (r0 != 0) goto Lef
        L84:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LIZLLL
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r0)
            if (r0 == 0) goto Lb4
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl$PlaySetting r0 = r0.play
            if (r0 == 0) goto Lb4
            java.lang.String r1 = r0.getVertical()
            if (r1 == 0) goto Lb4
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LIZLLL
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r0)
            if (r0 == 0) goto Lb4
            java.util.Map<java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData> r0 = r0.pullDatas
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$PullData r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData.PullData) r0
            if (r0 == 0) goto Lb4
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Options r0 = r0.getOptions()
            if (r0 == 0) goto Lb4
            java.util.List r3 = r0.getQualityList()
        Lb4:
            return r3
        Lb5:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r5)
            if (r0 == 0) goto Lc7
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto Lc7
            java.util.List r0 = r0.getQualityList()
            if (r0 != 0) goto Lef
        Lc7:
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r2)
            if (r0 == 0) goto Ld9
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto Ld9
            java.util.List r0 = r0.getQualityList()
            if (r0 != 0) goto Lef
        Ld9:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.LIZLLL
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r7.LJIIJ(r8, r0)
            if (r0 == 0) goto Lb4
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData r0 = r0.getLiveCoreSDKData()
            if (r0 == 0) goto Lb4
            java.util.List r3 = r0.getQualityList()
            return r3
        Lec:
            r0 = 0
            goto L25
        Lef:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend.LJIIIIZZ(long, com.bytedance.android.livesdk.castscreen.utils.CastConstants$CastUrlType):java.util.List");
    }

    public final List<LiveCastResolutionInfo> LIZLLL(CastConstants.CastUrlType castUrlType, StringBuilder sb) {
        int iIntValue;
        boolean zAreEqual;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iIntValue2;
        int iIntValue3;
        String strIp;
        ILiveCastSourceUIDevice castingDevice;
        String strIp2;
        ILiveCastSourceUIDevice castingDevice2;
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        List list = (List) ((LinkedHashMap) this.LJIIIIZZ).get(castUrlType);
        Map map = (Map) ((LinkedHashMap) this.LJIIIZ).get(castUrlType);
        Object obj = null;
        if (list == null) {
            sb2.append(",1");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(",constructResolutionList(");
            sb3.append((Object) sb2);
            sb3.append(')');
            sb.append(StringBuilderCache.release(sb3));
            return null;
        }
        if (map == null) {
            sb2.append(",2");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(",constructResolutionList(");
            sb4.append((Object) sb2);
            sb4.append(')');
            sb.append(StringBuilderCache.release(sb4));
            return null;
        }
        LiveCastResolutionInfo liveCastResolutionInfo = new LiveCastResolutionInfo();
        Iterator it = list.iterator();
        while (true) {
            int iIntValue4 = 0;
            if (!it.hasNext()) {
                break;
            }
            LiveCoreSDKData.Quality quality = (LiveCoreSDKData.Quality) it.next();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(",3:");
            sb5.append(quality.sdkKey);
            sb5.append('-');
            sb5.append(quality.name);
            sb2.append(StringBuilderCache.release(sb5));
            String str = quality.sdkKey;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                String str2 = quality.name;
                if (str2 != null && str2.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    String str3 = (String) map.get(quality.sdkKey);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(",4:");
                    sb6.append(quality.sdkKey);
                    sb6.append('-');
                    if (str3 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    sb6.append(z3);
                    sb2.append(StringBuilderCache.release(sb6));
                    if (str3 != null) {
                        LiveCastResolutionInfo liveCastResolutionInfo2 = new LiveCastResolutionInfo();
                        liveCastResolutionInfo2.setUrl(str3);
                        String sdkKey = quality.sdkKey;
                        Intrinsics.checkNotNullExpressionValue(sdkKey, "sdkKey");
                        liveCastResolutionInfo2.setResolution(sdkKey);
                        liveCastResolutionInfo2.setResolutionText(quality.subName);
                        String name = quality.name;
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        liveCastResolutionInfo2.setShowResolution(LJIIIZ(name, quality.subName));
                        Lazy lazy = LiveByteCastUIHelper.LIZ;
                        liveCastResolutionInfo2.setPixelCount(Long.valueOf(LiveByteCastUIHelper.LJIIIIZZ(quality.resolution)));
                        liveCastResolutionInfo2.setVideoWidth((Integer) LiveByteCastUIHelper.LJIIIZ(quality.resolution).get(0));
                        liveCastResolutionInfo2.setVideoHeight((Integer) LiveByteCastUIHelper.LJIIIZ(quality.resolution).get(1));
                        arrayList.add(liveCastResolutionInfo2);
                        IHostLiveByteCast iHostLiveByteCastLJI = LJI();
                        if (iHostLiveByteCastLJI != null && iHostLiveByteCastLJI.enableCompatible()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            try {
                                String path = new URL(str3).getPath();
                                Intrinsics.checkNotNull(path);
                                if (StringsKt__StringsJVMKt.endsWith$default(path, "flv", false, 2, obj) && (iIntValue3 = ((Number) LiveByteCastUIHelper.LJIIIZ(quality.resolution).get(1)).intValue()) > (iIntValue2 = ((Number) LiveByteCastUIHelper.LJIIIZ(quality.resolution).get(0)).intValue()) && LiveByteCastUIHelper.LJIILL()) {
                                    Integer videoWidth = liveCastResolutionInfo.getVideoWidth();
                                    if (videoWidth != null) {
                                        iIntValue4 = videoWidth.intValue();
                                    }
                                    String str4 = "";
                                    if (iIntValue4 == 0) {
                                        liveCastResolutionInfo.setResolution("compatible");
                                        liveCastResolutionInfo.setResolutionText(quality.subName);
                                        liveCastResolutionInfo.setShowResolution("兼容");
                                        liveCastResolutionInfo.setPixelCount(Long.valueOf(LiveByteCastUIHelper.LJIIIIZZ(quality.resolution)));
                                        liveCastResolutionInfo.setVideoWidth(Integer.valueOf(iIntValue2));
                                        liveCastResolutionInfo.setVideoHeight(Integer.valueOf(iIntValue3));
                                        IHostLiveByteCast iHostLiveByteCastLJI2 = LJI();
                                        if (iHostLiveByteCastLJI2 == null || (castingDevice2 = iHostLiveByteCastLJI2.getCastingDevice()) == null || (strIp2 = castingDevice2.ip()) == null) {
                                            strIp2 = "";
                                        }
                                        String strLJIILIIL = LiveByteCastUIHelper.LJIILIIL(str3, strIp2, "");
                                        if (strLJIILIIL != null) {
                                            str4 = strLJIILIIL;
                                        }
                                        liveCastResolutionInfo.setUrl(str4);
                                    } else if ((iIntValue4 > 720 && iIntValue2 < iIntValue4 && iIntValue2 > 720) || (iIntValue4 <= 720 && iIntValue2 > iIntValue4)) {
                                        liveCastResolutionInfo.setResolution("compatible");
                                        liveCastResolutionInfo.setResolutionText(quality.subName);
                                        liveCastResolutionInfo.setShowResolution("兼容");
                                        liveCastResolutionInfo.setPixelCount(Long.valueOf(LiveByteCastUIHelper.LJIIIIZZ(quality.resolution)));
                                        liveCastResolutionInfo.setVideoWidth(Integer.valueOf(iIntValue2));
                                        liveCastResolutionInfo.setVideoHeight(Integer.valueOf(iIntValue3));
                                        IHostLiveByteCast iHostLiveByteCastLJI3 = LJI();
                                        if (iHostLiveByteCastLJI3 == null || (castingDevice = iHostLiveByteCastLJI3.getCastingDevice()) == null || (strIp = castingDevice.ip()) == null) {
                                            strIp = "";
                                        }
                                        String strLJIILIIL2 = LiveByteCastUIHelper.LJIILIIL(str3, strIp, "");
                                        if (strLJIILIIL2 != null) {
                                            str4 = strLJIILIIL2;
                                        }
                                        liveCastResolutionInfo.setUrl(str4);
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.cas1.leb.byt1.ui.liv337", "constructResolutionList", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            }
            obj = null;
        }
        Integer videoWidth2 = liveCastResolutionInfo.getVideoWidth();
        if (videoWidth2 != null) {
            iIntValue = videoWidth2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0 && !TextUtils.isEmpty(liveCastResolutionInfo.getUrl())) {
            Map<Integer, Boolean> map2 = LJIILJJIL;
            if (map2 != null) {
                zAreEqual = Intrinsics.areEqual(map2.get(100003), Boolean.FALSE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual) {
                arrayList.add(0, liveCastResolutionInfo);
            } else {
                arrayList.add(liveCastResolutionInfo);
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(",5:");
        sb7.append(arrayList.size());
        sb2.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(",constructResolutionList(");
        sb8.append((Object) sb2);
        sb8.append(')');
        sb.append(StringBuilderCache.release(sb8));
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void accessibilityAddContent(View view, String str, boolean z) {
        LiveAccessibilityHelper.LIZIZ(view, str, z);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onOpenWebPageClick(String url, boolean z, int i) {
        InterfaceC1785106sA interfaceC1785106sA;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!isPad().booleanValue() && (interfaceC1785106sA = this.LIZIZ.get()) != null) {
            interfaceC1785106sA.LIZLLL(i, z);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend
    public final void onDeviceSelected(boolean z, ILiveCastSourceUIDevice iLiveCastSourceUIDevice, ILiveCastSourceUIDevice newDevice) {
        InterfaceC1785106sA interfaceC1785106sA;
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.Go1()) {
            WeakReference<InterfaceC1785106sA> weakReference = LiveByteCastUIManager.LJ;
            if (weakReference != null && (interfaceC1785106sA = weakReference.get()) != null) {
                interfaceC1785106sA.LIZ();
            }
        } else {
            InterfaceC1785106sA interfaceC1785106sA2 = this.LIZIZ.get();
            if (interfaceC1785106sA2 != null) {
                interfaceC1785106sA2.LIZ();
            }
        }
        if (Intrinsics.areEqual(C1784706s6.LIZ.getValue(), Boolean.TRUE)) {
            LiveByteCastUIManager.LJI.dl1().setValue(Boolean.FALSE);
        }
    }

    public final void LJIIL(boolean z, ILiveCastGetPlayInfoCallback iLiveCastGetPlayInfoCallback, StringBuilder sb) throws JSONException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        StringBuilder sb2 = new StringBuilder();
        if (this.LJIIIZ.isEmpty() || this.LJIIIIZZ.isEmpty() || z) {
            ((LinkedHashMap) this.LJIIIZ).clear();
            ((LinkedHashMap) this.LJIIIIZZ).clear();
            Room room = this.LIZLLL;
            C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
            StreamUrl streamUrlLJIIJ = LJIIJ(c1768106pQ.c, room);
            Lazy lazy = LiveByteCastUIHelper.LIZ;
            LiveByteCastUIHelper.LIZIZ(streamUrlLJIIJ, this.LJIIIZ, this.LJIIIIZZ, this.LIZ.get(), null, sb);
            StreamUrl streamUrlLJIIJ2 = LJIIJ(c1768106pQ.c, this.LJFF);
            LiveByteCastUIHelper.LIZIZ(streamUrlLJIIJ2, this.LJIIIZ, this.LJIIIIZZ, this.LIZ.get(), CastConstants.EncodeType.H264, sb);
            StreamUrl streamUrlLJIIJ3 = LJIIJ(c1768106pQ.c, this.LJI);
            LiveByteCastUIHelper.LIZIZ(streamUrlLJIIJ3, this.LJIIIZ, this.LJIIIIZZ, this.LIZ.get(), CastConstants.EncodeType.BYTEVC1, sb);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(",3:");
            boolean z6 = false;
            if (this.LJFF != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb3.append(z2);
            sb3.append('-');
            if (this.LJI != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb3.append(z3);
            sb3.append('-');
            if (streamUrlLJIIJ != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            sb3.append(z4);
            sb3.append('-');
            if (streamUrlLJIIJ2 != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            sb3.append(z5);
            sb3.append('-');
            if (streamUrlLJIIJ3 != null) {
                z6 = true;
            }
            sb3.append(z6);
            sb.append(StringBuilderCache.release(sb3));
        }
        LiveCastPlayInfo liveCastPlayInfoLIZJ = LIZJ(sb);
        if (liveCastPlayInfoLIZJ == null) {
            sb2.append("fail");
            sb.append(",onPlayInfoReady(" + ((Object) sb2) + ')');
            iLiveCastGetPlayInfoCallback.error(-300001, sb.toString());
            return;
        }
        sb2.append("success");
        sb.append(",onPlayInfoReady(" + ((Object) sb2) + ')');
        iLiveCastGetPlayInfoCallback.setPlayInfo(liveCastPlayInfoLIZJ, sb.toString());
        String str = LiveByteCastUIManager.LIZ;
        this.LIZ.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveInfo LIZIZ(long r18, com.bytedance.android.livesdk.castscreen.utils.CastConstants.CastUrlType r20, java.lang.StringBuilder r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend.LIZIZ(long, com.bytedance.android.livesdk.castscreen.utils.CastConstants$CastUrlType, java.lang.StringBuilder):com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveInfo");
    }
}
