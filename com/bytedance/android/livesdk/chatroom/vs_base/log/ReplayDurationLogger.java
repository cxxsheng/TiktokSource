package com.bytedance.android.livesdk.chatroom.vs_base.log;

import X.AnonymousClass0710;
import X.C06JH;
import X.C071I;
import X.C1696306dq;
import X.C1704906fE;
import X.C1708206fl;
import X.C1718006hL;
import X.C1721806hx;
import X.C1819006xd;
import X.C18361070y;
import X.C18365071c;
import X.C18372071j;
import X.C18427073m;
import X.C18444074d;
import X.C1HSX;
import X.C2513809mP;
import X.C2556109tE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679306b6;
import X.InterfaceC18388071z;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.log.ReplayDurationLogger;
import com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayerScene;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.utils.DouPlusVSLogHelper;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class ReplayDurationLogger {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public long LJ;
    public final C1718006hL LJFF;
    public final VideoContext LJI;
    public final InterfaceC1679306b6 LJII;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIILJJIL;
    public final C18361070y LJIILL;
    public String LIZJ = "";
    public long LIZLLL = -1;
    public int LJIIIIZZ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public float LJIILIIL = 1.0f;

    public final void LIZIZ() {
        if (this.LIZLLL == -1) {
            this.LIZLLL = SystemClock.elapsedRealtime();
        }
        int iZ = -1;
        if (this.LJIIIIZZ == -1) {
            InterfaceC1679306b6 interfaceC1679306b6 = this.LJII;
            if (interfaceC1679306b6 != null) {
                iZ = interfaceC1679306b6.z();
            }
            this.LJIIIIZZ = iZ;
        }
    }

    public final void LIZJ() {
        String serverDeviceId;
        String strRelease;
        C18427073m c18427073mLIZ = C1696306dq.LIZ();
        boolean z = false;
        if (c18427073mLIZ != null && c18427073mLIZ.isLogin()) {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1696306dq.LIZ().getCurrentUserId());
            sb.append('_');
            sb.append(System.currentTimeMillis());
            strRelease = StringBuilderCache.release(sb);
        } else {
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext != null && (serverDeviceId = iMiddleWareHostContext.getServerDeviceId()) != null) {
                if (StringsKt__StringsKt.isBlank(serverDeviceId)) {
                    serverDeviceId = UUID.randomUUID().toString();
                }
            } else {
                serverDeviceId = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(serverDeviceId);
            sb2.append('_');
            sb2.append(System.currentTimeMillis());
            strRelease = StringBuilderCache.release(sb2);
        }
        this.LIZJ = strRelease;
    }

    public final void LIZ(String str) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        String str2;
        Episode episode;
        IMainEpisode iMainEpisode;
        C2556109tE c2556109tESubscribeReplayInfo;
        String str3;
        String str4;
        Episode episode2;
        if (this.LIZLLL == -1) {
            return;
        }
        InterfaceC1679306b6 interfaceC1679306b6 = this.LJII;
        if (interfaceC1679306b6 != null) {
            jLongValue = interfaceC1679306b6.z();
        } else {
            C1718006hL c1718006hL = this.LJFF;
            if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZLLL;
        long jMax = Math.max(jLongValue, jElapsedRealtime);
        this.LJ = Math.max(this.LJ, jElapsedRealtime);
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(jElapsedRealtime));
        pairArr[1] = TuplesKt.to("vs_start_watch_record", String.valueOf(this.LJIIIIZZ));
        pairArr[2] = TuplesKt.to("vs_exit_watch_record", String.valueOf(jMax));
        pairArr[3] = TuplesKt.to("vs_max_watch_record", String.valueOf(this.LJ));
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null && !DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            str2 = "landscape";
        } else {
            str2 = "portrait";
        }
        pairArr[4] = TuplesKt.to("vs_screen_type", str2);
        pairArr[5] = TuplesKt.to("vs_enter_room_id", this.LIZJ);
        pairArr[6] = TuplesKt.to("previous_play_speed", String.valueOf(this.LJIILIIL));
        pairArr[7] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (c2556109tESubscribeReplayInfo = iMainEpisode.subscribeReplayInfo()) != null) {
            C2513809mP c2513809mP = c2556109tESubscribeReplayInfo.d;
            if (c2513809mP != null && c2513809mP.LIZ()) {
                str3 = "active";
            } else {
                str3 = "inactive";
            }
            mapMutableMapOf.put("member_status", str3);
            C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
            if (c1819006xdLIZ2 != null && (episode2 = c1819006xdLIZ2.a) != null && C1708206fl.LIZ(episode2).equals(C1696306dq.LIZ().getCurrentUserId())) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            mapMutableMapOf.put("is_anchor", str4);
        }
        DataCenter dataCenter2 = this.LIZIZ;
        if (dataCenter2 != null) {
            C1721806hx.LIZ(dataCenter2).LIZLLL("play_time", mapMutableMapOf, new Object[0]);
        }
        this.LIZLLL = -1L;
        this.LJIIIIZZ = -1;
        this.LJIIJJI = jElapsedRealtime;
        DouPlusVSLogHelper douPlusVSLogHelper = DouPlusVSLogHelper.LIZ;
        DataCenter dataCenter3 = this.LIZIZ;
        douPlusVSLogHelper.getClass();
        DouPlusVSLogHelper.LIZIZ(jElapsedRealtime, dataCenter3);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.070y] */
    public ReplayDurationLogger(Context context, DataCenter dataCenter, C071I c071i) {
        InterfaceC1679306b6 interfaceC1679306b6;
        long j;
        LifecycleOwner lifecycleOwner;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        C1718006hL c1718006hLProvideContext;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        Lazy lazyLIZ = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(241));
        this.LJIILJJIL = lazyLIZ;
        this.LJIILL = new IVideoPlayListener.Stub() { // from class: X.070y
            public long a;

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.b.LIZ("pause");
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                ReplayDurationLogger replayDurationLogger = this.b;
                if (replayDurationLogger.LJIIL > 0) {
                    DataCenter dataCenter2 = replayDurationLogger.LIZIZ;
                    String duration = String.valueOf(System.currentTimeMillis() - this.b.LJIIL);
                    Intrinsics.checkNotNullParameter(duration, "duration");
                    if (dataCenter2 != null) {
                        C1721806hx.LIZ(dataCenter2).LIZLLL("switch_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", duration)), new Object[0]);
                    }
                    this.b.LJIIL = -1L;
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                ReplayDurationLogger replayDurationLogger = this.b;
                int iZ = -1;
                if (replayDurationLogger.LJIIIIZZ == -1) {
                    InterfaceC1679306b6 interfaceC1679306b62 = replayDurationLogger.LJII;
                    if (interfaceC1679306b62 != null) {
                        iZ = interfaceC1679306b62.z();
                    }
                    replayDurationLogger.LJIIIIZZ = iZ;
                }
                ReplayDurationLogger replayDurationLogger2 = this.b;
                if (replayDurationLogger2.LIZLLL == -1) {
                    replayDurationLogger2.LIZLLL = SystemClock.elapsedRealtime();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j2) {
                this.a = SystemClock.elapsedRealtime();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                DataCenter dataCenter2;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
                if (ReplayConfigSettingKeys.LIVE_REPLAY_PERFORMANCE_TEST.getValue().booleanValue() && (dataCenter2 = this.b.LIZIZ) != null) {
                    C1721806hx.LIZ(dataCenter2).LIZLLL("seek_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(jElapsedRealtime))), new Object[0]);
                }
                this.a = 0L;
                ReplayDurationLogger replayDurationLogger = this.b;
                long j2 = replayDurationLogger.LIZLLL;
                if (j2 > 0) {
                    replayDurationLogger.LIZLLL = j2 + jElapsedRealtime;
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                long jZ;
                InterfaceC1679306b6 interfaceC1679306b62 = this.b.LJII;
                if (interfaceC1679306b62 != null) {
                    jZ = interfaceC1679306b62.z();
                } else {
                    jZ = i;
                }
                ReplayDurationLogger replayDurationLogger = this.b;
                replayDurationLogger.LJ = Math.max(replayDurationLogger.LJ, jZ);
            }
        };
        C18365071c c18365071c = null;
        if (dataCenter != null) {
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(dataCenter)) != null) {
                c1718006hLProvideContext = iReplayInnerProgressServiceProvideVSProgressService.provideContext(dataCenter);
            } else {
                c1718006hLProvideContext = null;
            }
            this.LJFF = c1718006hLProvideContext;
        }
        this.LJI = VideoContext.getVideoContext(context);
        if (dataCenter != null) {
            interfaceC1679306b6 = (InterfaceC1679306b6) dataCenter.get("video_watch_record_logger_key", (String) null);
        } else {
            interfaceC1679306b6 = null;
        }
        this.LJII = interfaceC1679306b6;
        if (dataCenter != null && (c18365071c = (C18365071c) dataCenter.get("zygote_event_hub", (String) null)) != null && (nextLiveData2 = c18365071c.LIZIZ) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE)) {
            LIZIZ();
        }
        if (c071i != null && (lifecycleOwner = c071i.LJ) != null && c18365071c != null && (nextLiveData = c18365071c.LIZIZ) != null) {
            nextLiveData.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 145));
        }
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) lazyLIZ.getValue();
        if (anonymousClass0710 != null) {
            anonymousClass0710.LIZJ();
            C18372071j c18372071j = C18372071j.LIZ;
            if (c071i != null) {
                j = c071i.LIZIZ;
            } else {
                j = 0;
            }
            InterfaceC18388071z interfaceC18388071zLIZ = c18372071j.LIZ(j);
            if (interfaceC18388071zLIZ != null && interfaceC18388071zLIZ.getScene() == ReplayPlayerScene.PRE_PLAY) {
                interfaceC18388071zLIZ.LIZJ(new C1HSX() { // from class: X.0715
                    @Override // X.C1HSX
                    public final void LJIIJJI(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j2, long j3) {
                        ReplayDurationLogger replayDurationLogger = this.a;
                        if (replayDurationLogger.LIZLLL == -1) {
                            replayDurationLogger.LIZLLL = j3;
                        }
                    }

                    @Override // X.C1HSX
                    public final void LJIILIIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j2, long j3) {
                        ReplayDurationLogger replayDurationLogger = this.a;
                        if (replayDurationLogger.LIZLLL == -1) {
                            replayDurationLogger.LIZLLL = j3;
                        }
                    }
                });
            }
        }
    }
}
