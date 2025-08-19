package com.bytedance.android.livesdk.chatroom.room;

import X.C04RU;
import X.C04RW;
import X.C04YG;
import X.C0ZKL;
import X.C0ZNW;
import X.C1131204Nv;
import X.C1135004Ph;
import X.C1786406sN;
import X.C278020AoH;
import X.C280530AsK;
import X.C907940Zcr;
import X.C919420ZvN;
import X.C951570alE;
import X.InterfaceC1702506eq;
import X.InterfaceC903120ZOh;
import X.InterfaceC907930Zcq;
import Y.AObjectS145S0100000_5;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.apm.IBlackScreenMonitor;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.enterroom.IUpdateLastEnterRoomTimeTask;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.SchemaStreamRequestManager;
import com.bytedance.android.livesdk.landscapeslide.LiveRoomOrientation;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomSession extends C0ZKL {
    public final Function0<RoomContext> LJLLI;
    public final LifecycleOwner LJLLILLLL;
    public LiveRoomState LJLLJ;
    public final C04RU LJLLL;
    public IBlackScreenMonitor LJLLLL;
    public volatile Room LJLLLLLL;
    public final boolean LJLZ;
    public List<String> LJZ;
    public List<String> LJZI;
    public final List<String> LJZL;
    public final boolean LL;
    public final boolean LLD;
    public LiveRoomOrientation LLF;
    public int LLFF;
    public boolean LLFFF;
    public final int LLFII;
    public final int LLFZ;
    public final boolean LLI;
    public final boolean LLIFFJFJJ;
    public final boolean LLII;
    public final int LLIIII;
    public boolean LLIIIILZ;
    public final boolean LLIIIJ;
    public final boolean LLIIIL;
    public final String LLIIIZ;
    public final boolean LLIIJI;
    public C1131204Nv LLIIJLIL;
    public final AObjectS145S0100000_5 LLIIL;
    public final AObjectS160S0100000_22 LLIILII;
    public LiveRoomMetrics LLIILZL;

    public RoomSession() {
        throw null;
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIIL() {
        this.LLFFF = false;
    }

    @Override // X.AbstractC904960ZVj
    public final LiveRoomState LIZIZ() {
        return this.LJLLJ;
    }

    @Override // X.AbstractC904960ZVj
    public final boolean LIZLLL() {
        return this.LLFFF;
    }

    @Override // X.AbstractC904960ZVj
    public final LifecycleOwner LJ() {
        return this.LJLLILLLL;
    }

    @Override // X.AbstractC904960ZVj
    public final Room LJI() {
        return this.LJLLLLLL;
    }

    @Override // X.C0ZKL
    public final Context LJJ() {
        return this.LIZ;
    }

    @Override // X.C0ZKL
    public final LiveZygoteEventHub LJJI() {
        return this.LJ;
    }

    @Override // X.C0ZKL
    public final Bundle LJJIFFI() {
        return this.LIZIZ;
    }

    @Override // X.C0ZKL
    public final List<String> LJJII() {
        return this.LJZL;
    }

    @Override // X.C0ZKL
    public final List<String> LJJIII() {
        return this.LJZ;
    }

    @Override // X.C0ZKL
    public final int LJJIIJ() {
        return this.LLFII;
    }

    @Override // X.C0ZKL
    public final int LJJIIJZLJL() {
        return this.LLFZ;
    }

    @Override // X.C0ZKL
    public final boolean LJJIIZ() {
        return this.LLI;
    }

    @Override // X.C0ZKL
    public final List<String> LJJIJIIJIL() {
        return this.LJZI;
    }

    @Override // X.C0ZKL
    public final Observer<Boolean> LJJIJIL() {
        return this.LLIIL;
    }

    @Override // X.C0ZKL
    public final boolean LJJIJL() {
        return this.LLD;
    }

    @Override // X.C0ZKL
    public final boolean LJJIJLIJ() {
        return this.LJLZ;
    }

    @Override // X.C0ZKL
    public final boolean LJJIL() {
        return this.LL;
    }

    @Override // X.C0ZKL
    public final boolean LJJIZ() {
        return this.LJJLIIIIJ;
    }

    @Override // X.C0ZKL
    public final Room LJJJ() {
        return this.LJLLLLLL;
    }

    @Override // X.C0ZKL
    public final long LJJJI() {
        return this.LJIIL;
    }

    @Override // X.C0ZKL
    public final LiveRoomMetrics LJJIJIIJI() {
        return LJJJJJ();
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIIIIZZ() {
        LJJJJJ().getRoomLogger().LJIIIZ();
    }

    @Override // X.C0ZKL
    public final void LJJJJ() {
        this.LJ.LJJIJIL.removeObserver(this.LLIILII);
    }

    public final LiveRoomMetrics LJJJJJ() {
        LiveRoomMetrics liveRoomMetrics = this.LLIILZL;
        if (liveRoomMetrics == null) {
            LiveRoomMetrics liveRoomMetrics2 = new LiveRoomMetrics(this, this.LJ);
            this.LLIILZL = liveRoomMetrics2;
            return liveRoomMetrics2;
        }
        return liveRoomMetrics;
    }

    public final RoomContext LJJJJJL() {
        return this.LJLLI.invoke();
    }

    @Override // X.AbstractC904960ZVj
    public final boolean LIZ() {
        boolean z = this.LIZIZ.getBoolean("live.intent.extra.extra_room_disable_texture_render", false);
        if (z && this.LJLLLLLL != null) {
            Intrinsics.checkNotNull(this.LJLLLLLL);
            return !C0ZNW.LIZ(r0);
        }
        return z;
    }

    @Override // X.AbstractC904960ZVj
    public final int LJII() {
        Integer value;
        LiveRoomOrientation liveRoomOrientation = this.LLF;
        if (liveRoomOrientation != null && (value = liveRoomOrientation.getValue()) != null) {
            return value.intValue();
        }
        return this.LLFF;
    }

    /* loaded from: classes23.dex */
    public static final class Builder {
        public Context LIZ;
        public Function0<RoomContext> LIZIZ;
        public long LIZJ;
        public long LIZLLL;
        public String LJ;
        public String LJFF;
        public DataCenter LJI;
        public LifecycleOwner LJII;
        public Bundle LJIIIIZZ;
        public String LJIIIZ;
        public String LJIIJ;
        public String LJIIJJI;
        public IRoomEnterExtensionMonitor LJIIL;

        public Builder() {
            Context context = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
            Intrinsics.checkNotNullExpressionValue(context, "context(...)");
            this.LIZ = context;
            this.LIZIZ = AFLambdaS298S0000000_2.get$arr$(60);
            this.LJ = "";
            this.LJFF = "";
            this.LJIIIIZZ = new Bundle();
            this.LJIIIZ = "";
            this.LJIIJ = "";
            this.LJIIJJI = "";
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x00b0 A[PHI: r3
          0x00b0: PHI (r3v7 java.lang.String) = (r3v6 java.lang.String), (r3v13 java.lang.String) binds: [B:6:0x00a0, B:8:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Type inference failed for: r13v0, types: [X.04Ph] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.bytedance.android.livesdk.chatroom.room.RoomSession LIZ() {
            /*
                Method dump skipped, instructions count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.RoomSession.Builder.LIZ():com.bytedance.android.livesdk.chatroom.room.RoomSession");
        }
    }

    public final void LJJJJL() {
        MutableLiveData<Boolean> playComplete;
        IRoomEventHub eventHub;
        ILivePlayerClient iLivePlayerClientLJJIJ = LJJIJ();
        LifecycleOwner lifecycleOwner = null;
        if (iLivePlayerClientLJJIJ != null && (eventHub = iLivePlayerClientLJJIJ.getEventHub()) != null) {
            playComplete = eventHub.getPlayComplete();
        } else {
            playComplete = null;
        }
        ILivePlayerClient iLivePlayerClientLJJIJ2 = LJJIJ();
        if (iLivePlayerClientLJJIJ2 != null) {
            lifecycleOwner = iLivePlayerClientLJJIJ2.getLifecycleOwner();
        }
        if (playComplete != null && lifecycleOwner != null) {
            playComplete.observe(lifecycleOwner, this.LLIIL);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomSession
    public final long getDefaultCameraId() {
        EpisodeExtraInfo episodeComponentData;
        if (this.LJFF.getVsLogExtra().LIZ > 0) {
            return this.LJFF.getVsLogExtra().LIZ;
        }
        Room room = this.LJLLLLLL;
        if (room == null || (episodeComponentData = room.getEpisodeComponentData()) == null) {
            return 0L;
        }
        return episodeComponentData.defaultCameraId;
    }

    @Override // X.AbstractC904960ZVj
    public final String LJFF() {
        Boolean boolValueOf;
        IPlayerLogger iPlayerLoggerLogger;
        StreamUrl streamUrl;
        ILivePlayerClient iLivePlayerClientLJJIJ;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMiddlewareMicRoomService != null) {
            boolValueOf = Boolean.valueOf(iMiddlewareMicRoomService.isMicRoom(this.LJLLLLLL));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            String str = this.LJJJLZIJ;
            if (str == null) {
                return "";
            }
            return str;
        }
        if (this.LJJJJLL || this.LJJLIL || (((streamUrl = this.LJJJJZ) != null && streamUrl.isCompoundScene()) || ((iLivePlayerClientLJJIJ = LJJIJ()) != null && (interfaceC903120ZOhMultiRenderController = iLivePlayerClientLJJIJ.multiRenderController()) != null && interfaceC903120ZOhMultiRenderController.isEnable()))) {
            ILivePlayerClient iLivePlayerClientLJJIJ2 = LJJIJ();
            if (iLivePlayerClientLJJIJ2 != null && (iPlayerLoggerLogger = iLivePlayerClientLJJIJ2.logger()) != null) {
                iPlayerLoggerLogger.logPlayerClient("stream version changed! ignore preview share stream url!", null, true, "");
            }
            String str2 = this.LJJJLZIJ;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        String str3 = this.LJJJJL;
        if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
            return str3;
        }
        String str4 = this.LJJJLZIJ;
        if (str4 == null) {
            return "";
        }
        return str4;
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIJI() {
        String str;
        C919420ZvN enterRoomMonitor = LJJJJJ().getEnterRoomMonitor();
        enterRoomMonitor.getClass();
        ILivePlayerClient iLivePlayerClientLJJIJ = LJJIJ();
        if (iLivePlayerClientLJJIJ != null) {
            iLivePlayerClientLJJIJ.context().LJIIJ = Boolean.valueOf(!enterRoomMonitor.LJIJJ);
            JSONObject statsLog = iLivePlayerClientLJJIJ.getStatsLog();
            if (statsLog != null) {
                enterRoomMonitor.LJJI = statsLog.optString("cdn_ip:");
                enterRoomMonitor.LJJIFFI = statsLog.optString("url:");
            }
            enterRoomMonitor.LJJII = iLivePlayerClientLJJIJ.context().LJIIJJI;
            this.LIZIZ.putString("ttlive_player", iLivePlayerClientLJJIJ.getTTlivePlayerHashCode());
            this.LIZIZ.putString("video_live_manager", iLivePlayerClientLJJIJ.getLiveManagerHashCode());
            IRenderView renderView = iLivePlayerClientLJJIJ.getRenderView();
            if (renderView != null) {
                this.LIZIZ.putString("render_view_translationX", String.valueOf(renderView.getSelfView().getTranslationX()));
                this.LIZIZ.putString("render_view_translationY", String.valueOf(renderView.getSelfView().getTranslationY()));
                if (renderView.getSelfView().getParent() instanceof LivePlayerView) {
                    View view = (View) renderView.getSelfView().getParent();
                    this.LIZIZ.putString("player_view_translationX", String.valueOf(view.getTranslationX()));
                    this.LIZIZ.putString("player_view_translationY", String.valueOf(view.getTranslationY()));
                }
            }
            long j = iLivePlayerClientLJJIJ.context().LJIILL;
            if (j != -1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            this.LIZIZ.putString("client_stream_played", str);
            long j2 = 0;
            if (j > 0) {
                long j3 = j - enterRoomMonitor.LJIILL;
                if (j3 < 0) {
                    j3 = 0;
                }
                this.LIZIZ.putString("duration_client_stream_play", String.valueOf(j3));
            }
            long playerStartPullStreamTime = iLivePlayerClientLJJIJ.getPlayerStartPullStreamTime();
            if (playerStartPullStreamTime > 0) {
                long j4 = playerStartPullStreamTime - j;
                if (j4 >= 0) {
                    j2 = j4;
                }
                this.LIZIZ.putString("duration_client_start_pull_stream", String.valueOf(j2));
            }
            this.LIZIZ.putLong("client_pull_stream_time", playerStartPullStreamTime);
        }
    }

    @Override // X.C0ZKL
    public final void LJIJJ(String streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        this.LJJJLZIJ = streamData;
    }

    @Override // X.C0ZKL
    public final void LJJJIL(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJZI = list;
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIIIZ(RoomError roomError) {
        Intrinsics.checkNotNullParameter(roomError, "roomError");
        LJJJJJ().logRoomExit(0L, roomError);
    }

    @Override // X.C0ZKL
    public final void LJIL(VSCameraInfo vSCameraInfo) {
        if (vSCameraInfo == null) {
            return;
        }
        IBaseStreamUrl iBaseStreamUrl = vSCameraInfo.streamUrl;
        if ((iBaseStreamUrl instanceof StreamUrl) && iBaseStreamUrl != null) {
            LJIJJLI(iBaseStreamUrl);
        }
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIIJ(BackendGeneratedData result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LJJJJJL().j50().setValue(result);
        LJJJJJL().f6249X.onNext(result);
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIIJJI(LiveRoomState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJLLJ = value;
        LJJJJJL().hl1().setValue(value);
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIILL(EndReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJJJJJ().getRoomLogger().LJFF(reason);
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIILLIIL(int i) {
        LJJJJJL().Fm1().setValue(Integer.valueOf(i));
        LiveRoomOrientation liveRoomOrientation = this.LLF;
        if (liveRoomOrientation != null) {
            liveRoomOrientation.setValue(Integer.valueOf(i));
        }
        this.LLFF = i;
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIIZILJ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        LJJJJJL().getRoom().setValue(room);
    }

    @Override // X.AbstractC904960ZVj
    public final void LJIJ(Function0<? extends IUpdateLastEnterRoomTimeTask> taskCreator) {
        Intrinsics.checkNotNullParameter(taskCreator, "taskCreator");
        RoomContext roomContextLJJJJJL = LJJJJJL();
        C951570alE c951570alE = roomContextLJJJJJL.u4;
        KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
        ((InterfaceC1702506eq) c951570alE.LIZ(roomContextLJJJJJL, kPropertyArr[89])).LIZJ(taskCreator);
        RoomContext roomContextLJJJJJL2 = LJJJJJL();
        IUpdateLastEnterRoomTimeTask iUpdateLastEnterRoomTimeTask = (IUpdateLastEnterRoomTimeTask) ((InterfaceC1702506eq) roomContextLJJJJJL2.u4.LIZ(roomContextLJJJJJL2, kPropertyArr[89])).getValue();
        if (iUpdateLastEnterRoomTimeTask != null) {
            iUpdateLastEnterRoomTimeTask.countDown();
        }
    }

    public final LiveMode LJJJJIZL(Room room) {
        if (room == null) {
            return this.LJIILLIIL;
        }
        if (this.LJJZ == null && this.LJLLLLLL == null && !this.LIZIZ.containsKey("live.intent.extra.STREAM_TYPE")) {
            LiveMode streamType = room.getStreamType();
            Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
            this.LJIILLIIL = streamType;
            return streamType;
        }
        return this.LJIILLIIL;
    }

    public final void LJJJJI(final IRoomEngine iRoomEngine) {
        String str;
        String str2;
        if (iRoomEngine == null) {
            return;
        }
        SchemaStreamRequestManager value = SchemaStreamRequestManager.LJIIJ.getValue();
        if (value.LJ != SchemaStreamRequestManager.State.InActive) {
            long j = value.LIZIZ;
            long j2 = this.LJIIL;
            if (j == j2) {
                InterfaceC907930Zcq interfaceC907930Zcq = new InterfaceC907930Zcq() { // from class: X.0ZVk
                    @Override // X.InterfaceC907930Zcq
                    public final void onSuccess(String streamData, String resolution) {
                        Intrinsics.checkNotNullParameter(streamData, "streamData");
                        Intrinsics.checkNotNullParameter(resolution, "resolution");
                        this.LIZ.LIZIZ.putBoolean("live.intent.extra.EXTRA_LIVE_SCHEMA_ENTER_REQUEST_PULL", true);
                        RoomSession roomSession = this.LIZ;
                        roomSession.LJJJLZIJ = streamData;
                        roomSession.LJJJZ = resolution;
                        iRoomEngine.startPullStreamV2("schema_pre_request", false);
                    }
                };
                int i = C907940Zcr.LIZ[value.LJ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        value.LIZLLL();
                        return;
                    } else {
                        if (value.LIZIZ != j2) {
                            return;
                        }
                        value.LJI = interfaceC907930Zcq;
                        SchemaStreamRequestManager.LIZ("bind state fetching ");
                        return;
                    }
                }
                if (j2 != value.LIZIZ || (str = value.LIZJ) == null || (str2 = value.LIZLLL) == null) {
                    return;
                }
                interfaceC907930Zcq.onSuccess(str, str2);
                SchemaStreamRequestManager.LIZ("bind state done ");
            }
        }
    }

    @Override // X.C0ZKL
    public final void LJIJJLI(IBaseStreamUrl newStreamUrl) {
        boolean zBooleanValue;
        Set<String> qualities;
        List<LiveCoreSDKData.Quality> qualityList;
        Boolean boolIsCustomizeAudioRoom;
        Room roomPn1;
        Intrinsics.checkNotNullParameter(newStreamUrl, "newStreamUrl");
        Room room = new Room();
        room.setBaseStreamUrl(newStreamUrl);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LJI, 0L, 2);
        if (roomContextLIZLLL != null && (roomPn1 = roomContextLIZLLL.pn1()) != null) {
            room.setPlatform(roomPn1.getPlatform());
            room.setClientVersion(roomPn1.getClientVersion());
            room.setId(roomPn1.getId());
            room.setOwnerUserIdString(roomPn1.getOwnerUserIdString());
        }
        this.LJJJLIIL = room.buildPullUrl();
        this.LJJJLL = room.getSdkParams();
        this.LJJJLZIJ = room.getMultiStreamData();
        String multiStreamData = null;
        this.LJJJJL = null;
        String multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
        if (multiStreamDefaultQualitySdkKey == null) {
            multiStreamDefaultQualitySdkKey = "origin";
        }
        this.LJJJZ = multiStreamDefaultQualitySdkKey;
        if (!C1786406sN.LIZ.getValue().LIZIZ()) {
            LiveMode streamType = room.getStreamType();
            Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
            this.LJIILLIIL = streamType;
        }
        IRoomBasisData basisRoomData = room.getBasisRoomData();
        if (basisRoomData != null && (boolIsCustomizeAudioRoom = basisRoomData.isCustomizeAudioRoom()) != null) {
            zBooleanValue = boolIsCustomizeAudioRoom.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJIILL = zBooleanValue;
        this.LJJJJZ = room.getStreamUrl();
        room.getStreamSrConfig();
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl != null) {
            multiStreamData = streamUrl.getMultiStreamData();
        }
        if (multiStreamData != null) {
            StreamUrl streamUrl2 = room.getStreamUrl();
            if (streamUrl2 != null && (qualityList = streamUrl2.getQualityList()) != null) {
                qualityList.size();
            }
            StreamUrl streamUrl3 = room.getStreamUrl();
            if (streamUrl3 != null) {
                streamUrl3.getMultiStreamDefaultQualityName();
            }
            StreamUrl streamUrl4 = room.getStreamUrl();
            if (streamUrl4 != null) {
                streamUrl4.getMultiStreamLowestQualityName();
                return;
            }
            return;
        }
        StreamUrl streamUrl5 = room.getStreamUrl();
        if (streamUrl5 != null && (qualities = streamUrl5.getQualities()) != null) {
            qualities.size();
        }
        StreamUrl streamUrl6 = room.getStreamUrl();
        if (streamUrl6 != null) {
            streamUrl6.getDefaultQuality();
        }
        StreamUrl streamUrl7 = room.getStreamUrl();
        if (streamUrl7 != null && streamUrl7.getLowestQuality() != null) {
        }
    }

    public final boolean LJJJJLI(Bundle bundle) {
        if (this.LJIIL <= 0 && !C280530AsK.LIZIZ(this.LJIILJJIL) && bundle != null) {
            if (bundle.containsKey("live.intent.extra.ROOM_ID")) {
                this.LJIIL = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
                boolean zLJIIJ = C278020AoH.LJIILL().LJIIJ(this.LJIIL, bundle);
                if (!LiveFlavorUtils.isDouyin || zLJIIJ) {
                    DouPlusUtil.LJIIJJI(bundle, this.LJI);
                    DouPlusUtil.LJIIL(bundle, this.LJI);
                }
            }
            if (bundle.containsKey("live.intent.extra.USER_ID")) {
                String uidStrFromBundle = UserIdCompat.Companion.readUidStrFromBundle(bundle, "live.intent.extra.USER_ID", "0");
                Intrinsics.checkNotNullParameter(uidStrFromBundle, "<set-?>");
                this.LJIILJJIL = uidStrFromBundle;
            }
            if (bundle.containsKey("enter_from_user_id")) {
                RoomEnterInfo roomEnterInfo = this.LJFF;
                String uidStrFromBundle2 = UserIdCompat.Companion.readUidStrFromBundle(bundle, "enter_from_user_id", "0");
                roomEnterInfo.getClass();
                Intrinsics.checkNotNullParameter(uidStrFromBundle2, "<set-?>");
                roomEnterInfo.LJIIIIZZ = uidStrFromBundle2;
            }
            if (bundle.containsKey("live.SCREEN_ORIENTATION")) {
                LJIILLIIL(bundle.getInt("live.SCREEN_ORIENTATION"));
            }
            this.LIZIZ = bundle;
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ff  */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.bytedance.android.livesdkapi.depend.model.live.Room] */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, com.bytedance.android.livesdkapi.depend.model.live.Room] */
    @Override // X.AbstractC904960ZVj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.Room r15) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.room.RoomSession.LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.04RU] */
    public RoomSession(Context context, Function0 function0, LifecycleOwner lifecycleOwner, Bundle bundle, C1135004Ph c1135004Ph) {
        boolean z;
        boolean z2;
        boolean z3;
        String string;
        super(context, bundle, c1135004Ph);
        this.LJLLI = function0;
        this.LJLLILLLL = lifecycleOwner;
        this.LJLLJ = LiveRoomState.IDLE;
        this.LJLLL = new C04RW(this) { // from class: X.04RU
            {
                Intrinsics.checkNotNullParameter(this, "session");
            }
        };
        this.LJLZ = this.LIZIZ.getBoolean("live.intent.extra.is_game_live");
        List<String> stringArrayList = this.LIZIZ.getStringArrayList("live.intent.extra.BG_URLS");
        this.LJZ = stringArrayList == null ? CollectionsKt__CollectionsKt.emptyList() : stringArrayList;
        List<String> stringArrayList2 = this.LIZIZ.getStringArrayList("live.intent.extra.SERVER_BG_URLS");
        this.LJZI = stringArrayList2 == null ? CollectionsKt__CollectionsKt.emptyList() : stringArrayList2;
        List<String> stringArrayList3 = this.LIZIZ.getStringArrayList("live.intent.extra.AUDIO_BG_URLS");
        this.LJZL = stringArrayList3 == null ? CollectionsKt__CollectionsKt.emptyList() : stringArrayList3;
        this.LL = this.LIZIZ.getBoolean("live.intent.extra.IS_KTV", false);
        this.LLD = this.LIZIZ.getBoolean("live.intent.extra.IS_FORCE", false);
        this.LLFF = OrientationUtils.LIZJ(this.LIZIZ.getInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZIZ()), false);
        PadConfigUtils.LIZLLL();
        this.LLFFF = this.LIZIZ.getBoolean("enter_preview_smooth", false);
        this.LLFII = this.LIZIZ.getInt("enter_preview_smooth_cover_height", 0);
        this.LLFZ = this.LIZIZ.getInt("enter_preview_smooth_cover_width", 0);
        this.LLI = this.LIZIZ.getBoolean("enter_preview_smooth_with_background", false);
        this.LLIFFJFJJ = this.LIZIZ.getBoolean("live.intent.extra.EXTRA_STREAM_SR_ENABLED", false);
        this.LLII = this.LIZIZ.getBoolean("live.intent.extra.EXTRA_STREAM_SR_ANTI_ALIAS", false);
        this.LLIIII = this.LIZIZ.getInt("live.intent.extra.EXTRA_STREAM_SR_STRENGTH", 0);
        StreamUrl pullOriginStreamUrl = null;
        this.LIZIZ.getString("tag_id", null);
        String pullShareStreamUrl = RoomBundleUtilsKt.getPullShareStreamUrl(this.LIZIZ);
        if (pullShareStreamUrl != null && pullShareStreamUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        this.LLIIIJ = !z;
        this.LLIIIL = this.LIZIZ.getBoolean("live.intent.extra.PREVIEW_HAS_FIRST_FRAME", false);
        this.LLIIIZ = this.LIZIZ.getString("live.intent.extra.EXTRA_ROOM_ENTER_ACTION", "");
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(this.LIZIZ);
        if (enterLiveExtra != null) {
            z2 = enterLiveExtra.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false);
        } else {
            z2 = false;
        }
        this.LLIIJI = z2;
        this.LLIIL = new AObjectS145S0100000_5(this, 2);
        this.LLIILII = new AObjectS160S0100000_22(this, 93);
        if (RoomBundleUtilsKt.getPullOriginStreamUrl(this.LIZIZ) != null) {
            pullOriginStreamUrl = RoomBundleUtilsKt.getPullOriginStreamUrl(this.LIZIZ);
        } else {
            String string2 = this.LIZIZ.getString("live.intent.extra.PULL_ORIGIN_STREAM_URL_JSON");
            if (string2 != null && string2.length() != 0) {
                try {
                    pullOriginStreamUrl = (StreamUrl) new Gson().fromJson(string2, StreamUrl.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.roo49", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        this.LJJJJZ = pullOriginStreamUrl;
        this.LJJJJL = RoomBundleUtilsKt.getPullShareStreamUrl(this.LIZIZ);
        String pullStreamData = RoomBundleUtilsKt.getPullStreamData(this.LIZIZ);
        if (pullStreamData != null && !StringsKt__StringsKt.isBlank(pullStreamData)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.LJJJJZI = !z3;
        if (this.LJFF.getVsLogExtra().LIZ > 0) {
            string = "";
        } else {
            string = this.LIZIZ.getString("live.intent.extra.PULL_STREAM_URL");
        }
        this.LJJJLIIL = string;
        this.LJJJLL = this.LIZIZ.getString("live.intent.extra.PULL_SDK_PARAMS");
        this.LJJJLZIJ = this.LJFF.getVsLogExtra().LIZ <= 0 ? RoomBundleUtilsKt.getPullStreamData(this.LIZIZ) : "";
        String string3 = this.LIZIZ.getString("live.intent.extra.PULL_DEFAULT_RESOLUTION", "origin");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.LJJJZ = string3;
        LiveMode liveModeValueOf = LiveMode.valueOf(this.LIZIZ.getInt("live.intent.extra.STREAM_TYPE", 0));
        Intrinsics.checkNotNullExpressionValue(liveModeValueOf, "valueOf(...)");
        this.LJIILLIIL = liveModeValueOf;
        this.LJIILL = this.LIZIZ.getBoolean("live.intent.extra.IS_CUSTOMIZE_AUDIO_ROOM", false);
        new StreamUrlExtra.SrConfig(this.LLIFFJFJJ, this.LLII, this.LLIIII);
    }
}
