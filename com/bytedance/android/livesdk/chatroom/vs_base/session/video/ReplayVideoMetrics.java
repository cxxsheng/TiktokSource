package com.bytedance.android.livesdk.chatroom.vs_base.session.video;

import X.AbstractC1815806x7;
import X.AnonymousClass0701;
import X.C071I;
import X.C071J;
import X.C071S;
import X.C071T;
import X.C073D;
import X.C074R;
import X.C074S;
import X.C074U;
import X.C074Y;
import X.C074Z;
import X.C1132004Od;
import X.C1704406f9;
import X.C1706506fU;
import X.C1706706fW;
import X.C1721606hv;
import X.C1721806hx;
import X.C1739306km;
import X.C18354070r;
import X.C18365071c;
import X.C18419073e;
import X.C855603Fv;
import X.C936910aNa;
import X.InterfaceC1162204Zt;
import X.InterfaceC18441074a;
import Y.AObjectS143S0100000_3;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.metrics.ReplayUILatch;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayVideoMetrics implements C071S {
    public final C071I a;
    public final C18365071c b;
    public final Bundle c;
    public final C074Z d;
    public final InterfaceC18441074a e;
    public final C074S f;
    public final C074U g;
    public final String h;
    public final String i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6401m;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Behavior {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Behavior[] $VALUES;
        public static final Behavior BACKGROUND;
        public static final Behavior RESET;

        public static EnumEntries<Behavior> getEntries() {
            return $ENTRIES;
        }

        public static Behavior[] values() {
            return (Behavior[]) $VALUES.clone();
        }

        static {
            Behavior behavior = new Behavior("BACKGROUND", 0);
            BACKGROUND = behavior;
            Behavior behavior2 = new Behavior("RESET", 1);
            RESET = behavior2;
            Behavior[] behaviorArr = {behavior, behavior2};
            $VALUES = behaviorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(behaviorArr);
        }

        public static Behavior valueOf(String str) {
            return (Behavior) Enum.valueOf(Behavior.class, str);
        }

        public Behavior(String str, int i) {
        }
    }

    public final void LIZIZ() {
        C074S c074s = this.f;
        c074s.LJFF = true;
        c074s.LJIIJJI = -1L;
        c074s.LJIIL = -1L;
        c074s.LJIILIIL = false;
        c074s.LJIIIIZZ = false;
        c074s.LJI = false;
        c074s.LJIIIZ = true;
        c074s.LJIIJ = 0L;
        c074s.LIZLLL = false;
        c074s.LIZJ = false;
        c074s.LJ = false;
        QmiHandler.removeCallbacksAndMessages2(c074s.LIZIZ, null);
        this.e.reset();
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoMetrics$10, reason: invalid class name */
    public /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function1<Behavior, Unit> {
        public AnonymousClass10(Object obj) {
            super(1, obj, ReplayVideoMetrics.class, "handleBackgroundBehavior", "handleBackgroundBehavior(Lcom/bytedance/android/livesdk/chatroom/vs_base/session/video/ReplayVideoMetrics$Behavior;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Behavior behavior) {
            invoke2(behavior);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Behavior p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ReplayVideoMetrics replayVideoMetrics = (ReplayVideoMetrics) this.receiver;
            replayVideoMetrics.getClass();
            int i = C074R.LIZ[p0.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    replayVideoMetrics.f6401m = false;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            replayVideoMetrics.f6401m = true;
        }
    }

    @Override // X.C071S
    public final void MR(Episode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        this.d.LIZIZ();
        this.e.LJFF(C1706506fU.LIZ().LJJIJL());
    }

    public final void LIZ(Bundle bundle) {
        ILiveLogFilter iLiveLogFilterLIZJ;
        String str;
        if (bundle == null || (iLiveLogFilterLIZJ = C1721806hx.LIZ(this.a.LIZLLL).LIZJ(C18354070r.class)) == null) {
            return;
        }
        String string = this.i;
        String string2 = this.h;
        iLiveLogFilterLIZJ.remove("request_id");
        if (!AnonymousClass0701.LIZLLL().LJIJI(bundle)) {
            iLiveLogFilterLIZJ.remove("live_window_mode");
        }
        iLiveLogFilterLIZJ.remove("log_pb");
        iLiveLogFilterLIZJ.remove("starlight_rank");
        if (TextUtils.isEmpty(string)) {
            string = bundle.getString("log_pb");
        }
        iLiveLogFilterLIZJ.put("log_pb", string);
        if (TextUtils.isEmpty(string2)) {
            string2 = bundle.getString("request_id");
        }
        iLiveLogFilterLIZJ.put("request_id", string2);
        if (!TextUtils.isEmpty(string2)) {
            Map<String, String> map = ((AbstractC1815806x7) iLiveLogFilterLIZJ).LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            map.put("request_id", string2);
        }
        if (!TextUtils.isEmpty(string)) {
            Map<String, String> map2 = ((AbstractC1815806x7) iLiveLogFilterLIZJ).LIZ;
            Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
            map2.put("log_pb", string);
        }
        int i = KevaSpAopHook.getSharedPreferences(this.a.LIZ, "feed_live_span", 0).getInt("span_count", 0);
        if (i > 0) {
            if (i > 1) {
                str = "live_small_picture";
            } else {
                str = "live_big_picture";
            }
            iLiveLogFilterLIZJ.put("live_window_mode", str);
        }
        iLiveLogFilterLIZJ.remove("card_id");
        iLiveLogFilterLIZJ.remove("card_position");
        String string3 = bundle.getString("card_id");
        if (string3 != null && (!StringsKt__StringsKt.isBlank(string3))) {
            iLiveLogFilterLIZJ.put("card_id", string3);
        }
        String string4 = bundle.getString("card_position");
        if (string4 != null && (!StringsKt__StringsKt.isBlank(string4))) {
            iLiveLogFilterLIZJ.put("card_position", string4);
        }
    }

    public ReplayVideoMetrics(C071I session, C18365071c hub) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = session;
        this.b = hub;
        Bundle bundle = session.LJFF;
        this.c = bundle;
        C074Z c074zLJJIJIL = C1706506fU.LIZ().LJJIJIL();
        this.d = c074zLJJIJIL;
        this.e = C1706506fU.LIZ().LJJIFFI();
        C074U c074uLJIIJ = C1706506fU.LIZ().LJIIJ(bundle);
        this.g = c074uLJIIJ;
        C071J c071j = session.LJIIIIZZ;
        this.h = c071j.LJFF;
        this.i = c071j.LJI;
        Bundle bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
        this.f = new C074S(session.LIZLLL);
        c074zLJJIJIL.LIZ(C1706506fU.LIZ().LIZIZ());
        LIZ(bundle2);
        hub.LJII.observeForever(new C855603Fv(new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoMetrics.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null) {
                    bool2.booleanValue();
                    if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                        ReplayVideoMetrics replayVideoMetrics = ReplayVideoMetrics.this;
                        replayVideoMetrics.g.LIZ(replayVideoMetrics.c);
                        replayVideoMetrics.c.remove("previous_page");
                        C074S c074s = replayVideoMetrics.f;
                        c074s.LJFF = false;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        c074s.LJIIJJI = jElapsedRealtime;
                        if (c074s.LJIILIIL) {
                            c074s.LJIIL = jElapsedRealtime;
                        }
                        c074s.LJIIIZ = true;
                        c074s.LIZIZ.post(c074s.LJIILJJIL);
                        replayVideoMetrics.g.LIZLLL(replayVideoMetrics.a.LJIILLIIL);
                        ReplayUILatch.MAIN_UI.setStartTime(Long.valueOf(ReplayVideoMetrics.this.c.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L)));
                        ReplayVideoMetrics.this.g.LIZJ();
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        c074uLJIIJ.LIZJ();
        hub.LJIIJJI.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 668)));
        hub.LJJ.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 669)));
        hub.LIZJ.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 670)));
        hub.LJ.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 671)));
        hub.LJIILLIIL.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 672)));
        hub.LJIJI.observeForever(new C855603Fv(AFLambdaS355S0000000_3.get$arr$(436)));
        hub.LJJI.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 673)));
        hub.LJJII.observeForever(new C855603Fv(new ALambdaS887S0100000_3(this, 674)));
        hub.LJJIII = new AnonymousClass10(this);
        LifecycleOwner lifecycleOwner = session.LJ;
        if (lifecycleOwner != null) {
            hub.LJJIFFI.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 98));
            hub.LJFF.observe(lifecycleOwner, new AObjectS143S0100000_3(this, 99));
        }
    }

    public final void LIZJ(boolean z, boolean z2) {
        Object obj;
        boolean z3;
        VideoStateInquirer videoStateInquirer;
        String string;
        Object object;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        Integer value;
        AbstractC1815806x7 abstractC1815806x7;
        Map<String, String> map;
        Set<Map.Entry<String, String>> setEntrySet;
        Resolution resolution;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        C073D c073dLIZIZ;
        if (z) {
            this.k = z;
        }
        if (z2) {
            this.l = z2;
        }
        if (this.k && this.l && this.j) {
            Pair[] pairArr = new Pair[1];
            if (!this.f6401m) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[0] = TuplesKt.to("is_from_background", obj);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C071T c071tLIZLLL = C1739306km.LIZLLL();
            if (c071tLIZLLL != null && (c073dLIZIZ = c071tLIZLLL.LIZIZ()) != null && c073dLIZIZ.LIZ(this.a.LIZIZ)) {
                mapMutableMapOf.put("hit_show_preload_cache", ProfileManager.VERSION);
            }
            if (this.a.LJIIZILJ) {
                mapMutableMapOf.put("is_video_player_prepared", ProfileManager.VERSION);
            }
            C071I c071i = this.a;
            if (c071i.LJIJI || c071i.LJFF.getBoolean("live.intent.extra.EXTRA_VS_HIT_CACHE_WHEN_PREPARE", false)) {
                mapMutableMapOf.put("is_preload", ProfileManager.VERSION);
                this.a.LJFF.remove("live.intent.extra.EXTRA_VS_HIT_CACHE_WHEN_PREPARE");
            }
            if (this.a.LJIJJ) {
                mapMutableMapOf.put("is_vs_video_pre_play", ProfileManager.VERSION);
            }
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.a.LIZLLL;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1162204ZtAl1 = replayDataContextLIZIZ.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                mapMutableMapOf.put("play_scene", "switch");
            } else {
                mapMutableMapOf.put("play_scene", "enter");
            }
            if (((Number) this.a.LIZLLL.get("replay_enter_api_duration", (String) (-1L))).longValue() > 0) {
                mapMutableMapOf.put("enter_api_duration", ((Long) this.a.LIZLLL.get("replay_enter_api_duration", (String) (-1L))).toString());
            }
            mapMutableMapOf.put("replay_schema_pre_request_status", this.a.LJIIIIZZ.LJIIIZ);
            VideoContext videoContext = VideoContext.getVideoContext(this.a.LIZ);
            if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null) {
                VideoInfo currentVideoInfo = videoStateInquirer.getCurrentVideoInfo();
                if (currentVideoInfo == null || (resolution = currentVideoInfo.getResolution()) == null || (string = resolution.toString(VideoRef.TYPE_VIDEO)) == null) {
                    string = "";
                }
                mapMutableMapOf.put("vs_resolution", string);
                if (this.a.LJIILLIIL) {
                    mapMutableMapOf.put("start_position", String.valueOf(videoStateInquirer.getCurrentPosition() / 1000));
                } else {
                    mapMutableMapOf.put("start_position", String.valueOf(videoStateInquirer.getStartPlayPosition() / 1000));
                }
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.a.LIZLLL);
                HashMap<Double, Long> map2 = null;
                if (replayDataContextLIZIZ2 != null && (interfaceC1162204ZtKl1 = replayDataContextLIZIZ2.kl1()) != null && (value = interfaceC1162204ZtKl1.getValue()) != null && (value.intValue() == 2 || value.intValue() == 1)) {
                    VideoInfo currentVideoInfo2 = videoStateInquirer.getCurrentVideoInfo();
                    if (currentVideoInfo2 != null) {
                        map2 = currentVideoInfo2.mPacketOffset;
                    }
                    if (map2 != null && map2.containsKey(Double.valueOf(videoStateInquirer.getStartPlayPosition() / 1000))) {
                        mapMutableMapOf.put("highlight_match", ProfileManager.VERSION);
                    } else {
                        mapMutableMapOf.put("highlight_match", "0");
                        long startPlayPosition = videoStateInquirer.getStartPlayPosition() / 1000;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(Scene.SCENE_SERVICE, "enter");
                            jSONObject.put("enter_from_merge", this.a.LJIIIIZZ.LIZJ);
                            jSONObject.put("enter_method", this.a.LJIIIIZZ.LJ);
                            jSONObject.put("highlight_location", startPlayPosition);
                            jSONObject.put("pkt_offset", String.valueOf(map2));
                            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(this.a.LIZLLL).LIZJ(ReplayEpisodeLog.class);
                            if ((iLiveLogFilterLIZJ instanceof C1721606hv) && (abstractC1815806x7 = (AbstractC1815806x7) iLiveLogFilterLIZJ) != null && (map = abstractC1815806x7.LIZ) != null && (setEntrySet = map.entrySet()) != null) {
                                Iterator<T> it = setEntrySet.iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    jSONObject.put((String) entry.getKey(), entry.getValue());
                                }
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.ses.vi.rep38", "mohig1preer", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        C936910aNa.LJIIIIZZ("ttlive_vs_video_highlight_preload_error", 1, jSONObject);
                    }
                }
                VideoEngineInfos videoEngineInfos = videoStateInquirer.getVideoEngineInfos("firstframe_split");
                if (videoEngineInfos != null && (object = videoEngineInfos.getObject()) != null && (object instanceof JSONObject)) {
                    JSONObject jSONObject2 = (JSONObject) object;
                    jSONObject2.put("try_play", this.g.LJI(C1706506fU.LIZ().LJJIL()));
                    jSONObject2.put("on_render_start", this.g.LJI(C1706506fU.LIZ().LIZLLL()));
                    C074Y c074y = new C074Y();
                    c074y.LIZ = jSONObject2.optLong("try_play");
                    c074y.LIZIZ = jSONObject2.optLong("format_open_input");
                    c074y.LIZJ = jSONObject2.optLong("tran_connect");
                    c074y.LIZLLL = jSONObject2.optLong("http_response");
                    c074y.LJ = jSONObject2.optLong("receive_first_video_frame");
                    c074y.LJFF = jSONObject2.optLong("decode_first_video_frame");
                    c074y.LJI = jSONObject2.optLong("render_first_video_frame");
                    c074y.LJII = jSONObject2.optLong("prepared");
                    c074y.LJIIIIZZ = jSONObject2.optLong("on_render_start");
                    long j = c074y.LIZIZ;
                    long j2 = j - c074y.LIZ;
                    if (j2 >= 0) {
                        i = (int) j2;
                    } else {
                        i = -1;
                    }
                    long j3 = c074y.LIZJ;
                    long j4 = j3 - j;
                    if (j4 >= 0) {
                        i2 = (int) j4;
                    } else {
                        i2 = -1;
                    }
                    long j5 = c074y.LIZLLL;
                    long j6 = j5 - j3;
                    if (j6 >= 0) {
                        i3 = (int) j6;
                    } else {
                        i3 = -1;
                    }
                    long j7 = c074y.LJ;
                    long j8 = j7 - j5;
                    if (j8 >= 0) {
                        i4 = (int) j8;
                    } else {
                        i4 = -1;
                    }
                    long j9 = c074y.LJFF;
                    long j10 = j9 - j7;
                    if (j10 >= 0) {
                        i5 = (int) j10;
                    } else {
                        i5 = -1;
                    }
                    long j11 = c074y.LJI;
                    long j12 = j11 - j9;
                    if (j12 >= 0) {
                        i6 = (int) j12;
                    } else {
                        i6 = -1;
                    }
                    long j13 = c074y.LJII - j;
                    if (j13 >= 0) {
                        i7 = (int) j13;
                    } else {
                        i7 = -1;
                    }
                    long j14 = c074y.LJIIIIZZ - j11;
                    if (j14 >= 0) {
                        i8 = (int) j14;
                    } else {
                        i8 = -1;
                    }
                    mapMutableMapOf.put("try_play_to_open", String.valueOf(i));
                    mapMutableMapOf.put("open_to_tcp_cnt", String.valueOf(i2));
                    mapMutableMapOf.put("tcp_cnt_to_http_res", String.valueOf(i3));
                    mapMutableMapOf.put("http_res_to_rev_ff", String.valueOf(i4));
                    mapMutableMapOf.put("rev_ff_to_decode_ff", String.valueOf(i5));
                    mapMutableMapOf.put("decode_ff_to_render_ff", String.valueOf(i6));
                    mapMutableMapOf.put("open_to_prepared", String.valueOf(i7));
                    mapMutableMapOf.put("render_ff_to_render_start", String.valueOf(i8));
                }
            }
            this.g.LJFF(mapMutableMapOf);
            this.f6401m = false;
            this.j = false;
        }
    }

    @Override // X.C071S
    public final void tS(final long j, String userId, boolean z, Episode episode, RoomError error) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f6401m = false;
        EndReason endReason = error.LJ;
        C18419073e c18419073eLIZ = C1706706fW.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        if (endReason != null) {
            string = endReason.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(" cause to room exit; id");
        sb.append(j);
        c18419073eLIZ.d("ttlive_room_exit", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(endReason, EndReason.PLAYER_ERROR.INSTANCE)) {
            this.j = false;
            C1706506fU.LIZ().LJIJJ(207, C1706506fU.LIZ().LIZIZ(), "player error");
            this.d.LJFF(j);
            this.d.LIZLLL(C1706506fU.LIZ().LJIJI(), j, "ttplayer init failed");
            this.g.cancelTrace();
            TimeCostUtil.LIZIZ("error", "ttplayer init failed");
            TimeCostUtil.LIZIZ("error", "ttplayer init failed");
            C1132004Od.LIZ.getClass();
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE)) {
            int i = error.LIZIZ;
            if (i != 203) {
                if (i != 205) {
                    return;
                } else {
                    str = "rd_enter_room_failed";
                }
            } else {
                str = "rd_info_by_user_failed";
            }
            C1721806hx.LIZ(this.a.LIZLLL).LIZLLL(str, null, new Object[0]);
            return;
        }
        if (endReason instanceof EndReason.LIVE_END) {
            if (z) {
                this.d.LIZLLL(C1706506fU.LIZ().LJIIIZ(), j, "leave for profile");
            } else {
                C1721806hx.LIZ(this.a.LIZLLL).LIZLLL("rd_enter_room_live_end", null, new Object[0]);
                this.d.LIZLLL(C1706506fU.LIZ().LIZ(), j, "frame_fail");
                C1706506fU.LIZ().LJIJJ(201, C1706506fU.LIZ().LIZIZ(), "room finish");
            }
            LIZIZ();
            return;
        }
        if (endReason instanceof EndReason.FETCH_FAILED) {
            if (z) {
                this.d.LIZLLL(C1706506fU.LIZ().LJIIIZ(), j, "leave for profile");
                return;
            }
            this.d.LJ(C1706506fU.LIZ().LJJIIZI(), j, new JSONObject());
            C1706506fU.LIZ().LJIJJ(204, C1706506fU.LIZ().LIZIZ(), "pull url invalid");
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE)) {
            this.d.LIZLLL(C1706506fU.LIZ().LJIILJJIL(), j, "empty url");
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.PING_KICK_OUT.INSTANCE)) {
            this.d.LIZLLL(C1706506fU.LIZ().LJIIZILJ(), j, "ping kick out");
            LIZIZ();
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.PING_LOST_FOCUS.INSTANCE)) {
            this.d.LIZLLL(C1706506fU.LIZ().LJIL(), j, "isn't resumed and lost audio");
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.MEDIA_END.INSTANCE)) {
            LIZIZ();
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
            this.d.LIZLLL(C1706506fU.LIZ().LJIILIIL(), j, "user close");
            LIZIZ();
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
            this.d.LIZLLL(C1706506fU.LIZ().LJJIIJ(), j, "this user is kicked out by other device");
            LIZIZ();
            return;
        }
        if (Intrinsics.areEqual(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ReplayVideoMetrics_onExit");
            transmitHandler.postDelayed(new Runnable() { // from class: X.074X
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.LIZLLL(C1706506fU.LIZ().LJIIJJI(), j, "watcher kit out");
                }
            }, 2500L);
        } else if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE)) {
            LIZIZ();
            this.d.LIZLLL(C1706506fU.LIZ().LJIIIIZZ(), j, "jump to other room");
        } else if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
            LIZIZ();
            this.d.LIZLLL(C1706506fU.LIZ().LJJI(), j, "jump to other mix room");
        } else {
            if (!Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
                return;
            }
            LIZIZ();
            this.d.LIZLLL(C1706506fU.LIZ().LJJIIJZLJL(), j, "change page");
        }
    }
}
