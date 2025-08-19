package X;

import Y.ACallableS116S0200000_21;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationV2MobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchLiveDurationMobEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YB9, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YB9 implements InterfaceC909250Zey {
    public final C0Y9M a;
    public long b;
    public long c;
    public long d;

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LIZ(int i, Long l, String str, boolean z) {
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC909250Zey
    public final void LJFF() {
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LLJJ(Bundle bundle) {
    }

    @Override // X.InterfaceC909250Zey
    public final void onBind() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onIdle() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onLoading() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onPlaying() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onStop() {
    }

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void refreshStreamUrl(IRoom iRoom) {
    }

    @Override // X.InterfaceC909250Zey
    public final void onDestroy() {
        this.c = 0L;
    }

    @Override // X.InterfaceC909250Zey
    public final void onInit() {
        this.c = 0L;
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZJ() {
        this.b = System.currentTimeMillis();
        this.d = System.currentTimeMillis();
    }

    public final Room LJIIIZ() {
        Aweme aweme = this.a.f;
        if (aweme != null) {
            return AwemeUtilsKt.LIZ(aweme);
        }
        return null;
    }

    @Override // X.InterfaceC909250Zey
    public final void LJ() {
        SearchAdDataUtils.INSTANCE.logAd(this.a.f, "break", "live", true, System.currentTimeMillis() - this.c, LJII(), true);
    }

    public final String LJIIIIZZ() {
        Long lValueOf;
        Room roomLJIIIZ = LJIIIZ();
        if (roomLJIIIZ != null) {
            lValueOf = Long.valueOf(roomLJIIIZ.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    @Override // X.InterfaceC909250Zey
    public final void onFinish() {
        SearchAdDataUtils.INSTANCE.logAd(this.a.f, "over", "live", true, System.currentTimeMillis() - this.c, LJII(), true);
    }

    public final String LIZLLL() {
        String idString;
        User owner;
        Room roomLJIIIZ = LJIIIZ();
        if (roomLJIIIZ == null || (idString = roomLJIIIZ.getOwnerUserIdString()) == null) {
            Room roomLJIIIZ2 = LJIIIZ();
            if (roomLJIIIZ2 != null && (owner = roomLJIIIZ2.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
        }
        return String.valueOf(idString);
    }

    public final HashMap<String, ? extends Object> LJII() {
        Integer numValueOf;
        IRoom liveRoom;
        IRoomStats stats;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("module", "live_room");
        Aweme aweme = this.a.f;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (stats = liveRoom.getStats()) != null) {
            numValueOf = Integer.valueOf(stats.getTotalUser());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("live_watch_uv", numValueOf);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        Room roomLIZ;
        this.c = System.currentTimeMillis();
        long jCurrentTimeMillis = 0;
        if (this.b >= 0) {
            ItemMobParam itemMobParam = this.a.g;
            if (itemMobParam != null) {
                Task.call(new ACallableS116S0200000_21(this, itemMobParam, 17), MobClickHelper.getExecutorService());
            }
            ItemMobParam itemMobParam2 = this.a.g;
            if (itemMobParam2 != null) {
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                eventJsonBuilder.addValuePair("enter_from_merge", itemMobParam2.LJII);
                eventJsonBuilder.addValuePair("enter_method", "live_cover");
                eventJsonBuilder.addValuePair("action_type", "click");
                eventJsonBuilder.addValuePair("anchor_id", LIZLLL());
                eventJsonBuilder.addValuePair("room_id", LJIIIIZZ());
                eventJsonBuilder.addValuePair("request_id", (String) itemMobParam2.LJJIIJ.invoke());
                eventJsonBuilder.addValuePair("log_pb", C1972707hK.LIZ.LIZIZ((String) itemMobParam2.LJJIIJ.invoke()));
                if (this.b >= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                }
                eventJsonBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
                for (Map.Entry<String, String> entry : itemMobParam2.LJJIIJZLJL.entrySet()) {
                    eventJsonBuilder.addValuePair(entry.getKey(), entry.getValue());
                }
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("livesdk_live_stream_load_duration");
                mobClickObtain.setJsonObject(eventJsonBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
            }
            this.b = -1L;
            SearchAdDataUtils.INSTANCE.logAd(this.a.f, "play", "live", true, 0L, LJII(), true);
        }
        ItemMobParam itemMobParam3 = this.a.g;
        if (itemMobParam3 != null) {
            Room roomLJIIIZ = LJIIIZ();
            if (roomLJIIIZ != null && roomLJIIIZ.isVsLive()) {
                return;
            }
            LivesdkLiveWindowShowMobEvent livesdkLiveWindowShowMobEvent = new LivesdkLiveWindowShowMobEvent();
            livesdkLiveWindowShowMobEvent.LJLJLJ(itemMobParam3.LJII);
            livesdkLiveWindowShowMobEvent.LJJJLZIJ(LJI("live_cell"));
            livesdkLiveWindowShowMobEvent.LJJJJIZL(LIZLLL());
            livesdkLiveWindowShowMobEvent.LJLJLLL(LJIIIIZZ());
            livesdkLiveWindowShowMobEvent.LJLJL();
            Aweme aweme = this.a.f;
            if (aweme != null) {
                roomLIZ = AwemeUtilsKt.LIZ(aweme);
            } else {
                roomLIZ = null;
            }
            livesdkLiveWindowShowMobEvent.LJLL(roomLIZ);
            livesdkLiveWindowShowMobEvent.LJJJI((String) itemMobParam3.LJJIIJ.invoke());
            livesdkLiveWindowShowMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
            livesdkLiveWindowShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
            livesdkLiveWindowShowMobEvent.appendExtraParams(itemMobParam3.LJJIIJZLJL);
            livesdkLiveWindowShowMobEvent.post();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPause() {
        Integer numValueOf;
        Integer numValueOf2;
        int vRType;
        Aweme aweme;
        Integer numValueOf3;
        int vRType2;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        Room roomLJIIIZ = LJIIIZ();
        if (roomLJIIIZ != null && roomLJIIIZ.isFinish()) {
            return;
        }
        C0Y9M c0y9m = this.a;
        Room roomLIZ = null;
        if (c0y9m.j && this.c > 0) {
            ItemMobParam itemMobParam = c0y9m.g;
            if (itemMobParam != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Room roomLJIIIZ2 = LJIIIZ();
                if (roomLJIIIZ2 == null || !roomLJIIIZ2.isVsLive()) {
                    if (C860360XiJ.LIZ && (aweme = this.a.f) != null) {
                        Intrinsics.checkNotNull(aweme);
                        LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                        liveLogParamLJFF.LIZ = itemMobParam.LJII;
                        liveLogParamLJFF.LIZIZ = LJI("live_cell");
                        liveLogParamLJFF.LIZJ("anchor_id", LIZLLL());
                        liveLogParamLJFF.LIZJ("room_id", LJIIIIZZ());
                        liveLogParamLJFF.LIZJ("account_type", "click");
                        liveLogParamLJFF.LIZJ("search_keyword", itemMobParam.LJFF);
                        liveLogParamLJFF.LJ = "click";
                        liveLogParamLJFF.LIZJ("request_id", (String) itemMobParam.LJJIIJ.invoke());
                        liveLogParamLJFF.LIZIZ(Long.valueOf(jCurrentTimeMillis - this.c), "duration");
                        Aweme aweme2 = this.a.f;
                        if (aweme2 != null) {
                            numValueOf3 = Integer.valueOf(aweme2.getAwemePosition());
                        } else {
                            numValueOf3 = null;
                        }
                        liveLogParamLJFF.LIZ(numValueOf3, "order");
                        liveLogParamLJFF.LIZJ("watch_paidlive_status", C874000YAh.LIZLLL(this.a.i));
                        liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(this.a.f));
                        liveLogParamLJFF.LIZLLL(itemMobParam.LJJIIJZLJL);
                        liveLogParamLJFF.LIZLLL(itemMobParam.LJJJIL);
                        Room roomLJIIIZ3 = LJIIIZ();
                        if (roomLJIIIZ3 != null) {
                            vRType2 = roomLJIIIZ3.getVRType();
                        } else {
                            vRType2 = 0;
                        }
                        liveLogParamLJFF.LIZ(Integer.valueOf(vRType2), "vr_type");
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy.LIZ.LIZIZ("livesdk_live_window_duration_v2", liveLogParamLJFF);
                    } else {
                        LivesdkLiveWindowDurationV2MobEvent livesdkLiveWindowDurationV2MobEvent = new LivesdkLiveWindowDurationV2MobEvent();
                        livesdkLiveWindowDurationV2MobEvent.LJLJLJ(itemMobParam.LJII);
                        livesdkLiveWindowDurationV2MobEvent.LJJJLZIJ(LJI("live_cell"));
                        livesdkLiveWindowDurationV2MobEvent.LJJJJIZL(LIZLLL());
                        livesdkLiveWindowDurationV2MobEvent.LJLJLLL(LJIIIIZZ());
                        livesdkLiveWindowDurationV2MobEvent.LJJZ(itemMobParam.LJFF);
                        livesdkLiveWindowDurationV2MobEvent.LJLJL();
                        livesdkLiveWindowDurationV2MobEvent.LJJJI((String) itemMobParam.LJJIIJ.invoke());
                        livesdkLiveWindowDurationV2MobEvent.LJJJLIIL(jCurrentTimeMillis - this.c);
                        Aweme aweme3 = this.a.f;
                        if (aweme3 != null) {
                            numValueOf2 = Integer.valueOf(aweme3.getAwemePosition());
                        } else {
                            numValueOf2 = null;
                        }
                        livesdkLiveWindowDurationV2MobEvent.LJJLIIIJLJLI(numValueOf2);
                        livesdkLiveWindowDurationV2MobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
                        livesdkLiveWindowDurationV2MobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
                        livesdkLiveWindowDurationV2MobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
                        livesdkLiveWindowDurationV2MobEvent.appendExtraParams(itemMobParam.LJJJIL);
                        LivesdkLiveWindowDurationV2MobEvent livesdkLiveWindowDurationV2MobEvent2 = livesdkLiveWindowDurationV2MobEvent;
                        Room roomLJIIIZ4 = LJIIIZ();
                        if (roomLJIIIZ4 != null) {
                            vRType = roomLJIIIZ4.getVRType();
                        } else {
                            vRType = 0;
                        }
                        livesdkLiveWindowDurationV2MobEvent2.LJLLI(vRType);
                        livesdkLiveWindowDurationV2MobEvent2.LJ("action_type", "click", InterfaceC1992507kW.LIZ);
                        livesdkLiveWindowDurationV2MobEvent2.post();
                    }
                }
                long j = jCurrentTimeMillis - this.c;
                ItemMobParam itemMobParam2 = this.a.g;
                if (itemMobParam2 != null) {
                    SearchLiveDurationMobEvent searchLiveDurationMobEvent = new SearchLiveDurationMobEvent(this.a.f, itemMobParam2);
                    searchLiveDurationMobEvent.LJJJLZIJ(itemMobParam2.LJIIIIZZ);
                    searchLiveDurationMobEvent.LJJIJIIJI("general_search");
                    searchLiveDurationMobEvent.LJJLL(itemMobParam2.LJIIL);
                    searchLiveDurationMobEvent.LJJZ(itemMobParam2.LJFF);
                    searchLiveDurationMobEvent.LJLIIIL(itemMobParam2.LIZLLL);
                    searchLiveDurationMobEvent.LJJLIIIJL(itemMobParam2.LJIILLIIL);
                    searchLiveDurationMobEvent.LJJLIIIJ(itemMobParam2.LJIILJJIL);
                    searchLiveDurationMobEvent.LJJJJIZL(LIZLLL());
                    searchLiveDurationMobEvent.LJJLIIIJJIZ(LJIIIIZZ());
                    Aweme aweme4 = this.a.f;
                    if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                        creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                    } else {
                        creativeIdStr = null;
                    }
                    searchLiveDurationMobEvent.LJLI(creativeIdStr);
                    searchLiveDurationMobEvent.LJJLIIJ(Integer.valueOf(itemMobParam2.LJIIZILJ));
                    searchLiveDurationMobEvent.appendExtraParams(itemMobParam2.LJJJIL);
                    SearchLiveDurationMobEvent searchLiveDurationMobEvent2 = searchLiveDurationMobEvent;
                    searchLiveDurationMobEvent2.LJJJLIIL(j);
                    C876050YIe.LIZIZ(AwemeRawAdExtensions.LIZIZ(this.a.f), searchLiveDurationMobEvent2, "");
                    ChannelLogDataWrapper channelLogDataWrapper = this.a.f2550m;
                    if (channelLogDataWrapper != null) {
                        searchLiveDurationMobEvent2.LJJJJ(channelLogDataWrapper);
                    }
                    searchLiveDurationMobEvent2.post();
                }
            }
            C0YBF c0ybf = this.a.n;
            if (c0ybf != null) {
                c0ybf.LIZ(System.currentTimeMillis() - this.c);
            }
        }
        if (this.d > 0) {
            ItemMobParam itemMobParam3 = this.a.g;
            if (itemMobParam3 != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Room roomLJIIIZ5 = LJIIIZ();
                if (roomLJIIIZ5 == null || !roomLJIIIZ5.isVsLive()) {
                    LivesdkLiveWindowDurationMobEvent livesdkLiveWindowDurationMobEvent = new LivesdkLiveWindowDurationMobEvent();
                    livesdkLiveWindowDurationMobEvent.LJLJLJ(itemMobParam3.LJII);
                    livesdkLiveWindowDurationMobEvent.LJJJLZIJ(itemMobParam3.LJIIIIZZ);
                    livesdkLiveWindowDurationMobEvent.LJJJJIZL(LIZLLL());
                    livesdkLiveWindowDurationMobEvent.LJLJLLL(LJIIIIZZ());
                    livesdkLiveWindowDurationMobEvent.LJLJL();
                    livesdkLiveWindowDurationMobEvent.LJJJI((String) itemMobParam3.LJJIIJ.invoke());
                    livesdkLiveWindowDurationMobEvent.LJJJLIIL(jCurrentTimeMillis2 - this.d);
                    Aweme aweme5 = this.a.f;
                    if (aweme5 != null) {
                        numValueOf = Integer.valueOf(aweme5.getAwemePosition());
                    } else {
                        numValueOf = null;
                    }
                    livesdkLiveWindowDurationMobEvent.LJJLIIIJLJLI(numValueOf);
                    Aweme aweme6 = this.a.f;
                    if (aweme6 != null) {
                        roomLIZ = AwemeUtilsKt.LIZ(aweme6);
                    }
                    livesdkLiveWindowDurationMobEvent.LJLL(roomLIZ);
                    livesdkLiveWindowDurationMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
                    livesdkLiveWindowDurationMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
                    livesdkLiveWindowDurationMobEvent.appendExtraParams(itemMobParam3.LJJIIJZLJL);
                    livesdkLiveWindowDurationMobEvent.appendExtraParams(itemMobParam3.LJJJIL);
                    livesdkLiveWindowDurationMobEvent.post();
                }
            }
            if (AwemeRawAdExtensions.LIZIZ(this.a.f) != null && this.c > 0) {
                SearchAdDataUtils.INSTANCE.logAd(this.a.f, "break", "live", true, System.currentTimeMillis() - this.c, LJII(), true);
            }
        }
        this.c = 0L;
    }

    @Override // X.InterfaceC909250Zey
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.c = 0L;
    }

    public final String LJI(String str) {
        ItemMobParam itemMobParam = this.a.g;
        if (itemMobParam == null || itemMobParam.LJIIIIZZ.length() <= 0) {
            return "live_cell";
        }
        return itemMobParam.LJIIIIZZ;
    }

    public C0YB9(Context context, C0Y9M dataProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = dataProvider;
        this.b = -1L;
    }
}
