package X;

import Y.ACallableS116S0200000_21;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationV2MobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchLiveDurationMobEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YBG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YBG implements InterfaceC909250Zey {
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
    public final void LJ() {
    }

    @Override // X.InterfaceC909250Zey
    public final void LJFF() {
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LLJJ(Bundle bundle) {
    }

    @Override // X.InterfaceC909250Zey
    public final void onFinish() {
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

    public final Room LJIIIIZZ() {
        Aweme aweme = this.a.f;
        if (aweme != null) {
            return AwemeUtilsKt.LIZ(aweme);
        }
        return null;
    }

    public final String LJII() {
        Long lValueOf;
        Room roomLJIIIIZZ = LJIIIIZZ();
        if (roomLJIIIIZZ != null) {
            lValueOf = Long.valueOf(roomLJIIIIZZ.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final String LIZLLL() {
        String idString;
        User owner;
        Room roomLJIIIIZZ = LJIIIIZZ();
        if (roomLJIIIIZZ == null || (idString = roomLJIIIIZZ.getOwnerUserIdString()) == null) {
            Room roomLJIIIIZZ2 = LJIIIIZZ();
            if (roomLJIIIIZZ2 != null && (owner = roomLJIIIIZZ2.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
        }
        return String.valueOf(idString);
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        this.c = System.currentTimeMillis();
        long jCurrentTimeMillis = 0;
        if (this.b >= 0) {
            ItemMobParam itemMobParam = this.a.g;
            if (itemMobParam != null) {
                Task.call(new ACallableS116S0200000_21(this, itemMobParam, 9), MobClickHelper.getExecutorService());
            }
            ItemMobParam itemMobParam2 = this.a.g;
            if (itemMobParam2 != null) {
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                eventJsonBuilder.addValuePair("enter_from_merge", itemMobParam2.LJII);
                eventJsonBuilder.addValuePair("enter_method", "live_cover");
                eventJsonBuilder.addValuePair("action_type", "click");
                eventJsonBuilder.addValuePair("anchor_id", LIZLLL());
                eventJsonBuilder.addValuePair("room_id", LJII());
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
        }
        ItemMobParam itemMobParam3 = this.a.g;
        if (itemMobParam3 != null) {
            Room roomLJIIIIZZ = LJIIIIZZ();
            if (roomLJIIIIZZ != null && roomLJIIIIZZ.isVsLive()) {
                return;
            }
            LivesdkLiveWindowShowMobEvent livesdkLiveWindowShowMobEvent = new LivesdkLiveWindowShowMobEvent();
            livesdkLiveWindowShowMobEvent.LJLJLJ(itemMobParam3.LJII);
            livesdkLiveWindowShowMobEvent.LJJJLZIJ(LJI("live_cell"));
            livesdkLiveWindowShowMobEvent.LJJJJIZL(LIZLLL());
            livesdkLiveWindowShowMobEvent.LJLJLLL(LJII());
            livesdkLiveWindowShowMobEvent.LJLJL();
            livesdkLiveWindowShowMobEvent.LJLL(LJIIIIZZ());
            livesdkLiveWindowShowMobEvent.LJJJI((String) itemMobParam3.LJJIIJ.invoke());
            livesdkLiveWindowShowMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
            livesdkLiveWindowShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
            livesdkLiveWindowShowMobEvent.appendExtraParams(itemMobParam3.LJJIIJZLJL);
            livesdkLiveWindowShowMobEvent.post();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onBind() throws JSONException {
        Long lValueOf;
        String requestId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String logExtra;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ3;
        C0YBH c0ybhLIZJ;
        Room roomLIZ;
        Long lValueOf2;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ4;
        Room roomLIZ2;
        ItemMobParam itemMobParam = this.a.g;
        if (itemMobParam != null) {
            Room roomLJIIIIZZ = LJIIIIZZ();
            if (roomLJIIIIZZ != null && roomLJIIIIZZ.isVsLive()) {
                return;
            }
            Aweme aweme3 = this.a.f;
            boolean z = C860360XiJ.LIZ;
            String str = ProfileManager.VERSION;
            Room roomLIZ3 = null;
            String requestId2 = null;
            if (z && aweme3 != null) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme3);
                liveLogParamLJFF.LIZ = itemMobParam.LJII;
                liveLogParamLJFF.LIZIZ = itemMobParam.LJIIIIZZ;
                liveLogParamLJFF.LIZJ("anchor_id", LIZLLL());
                Aweme aweme4 = this.a.f;
                if (aweme4 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme4)) != null) {
                    lValueOf2 = Long.valueOf(roomLIZ2.getId());
                } else {
                    lValueOf2 = null;
                }
                liveLogParamLJFF.LIZJ("room_id", String.valueOf(lValueOf2));
                liveLogParamLJFF.LIZJ("account_type", "click");
                liveLogParamLJFF.LJ = "click";
                liveLogParamLJFF.LIZJ("search_id", itemMobParam.LJIIL);
                liveLogParamLJFF.LIZJ("search_type", itemMobParam.LIZLLL);
                Aweme aweme5 = this.a.f;
                if (aweme5 != null) {
                    requestId2 = aweme5.getRequestId();
                }
                liveLogParamLJFF.LIZJ("request_id", requestId2);
                liveLogParamLJFF.LIZJ("live_id", LJII());
                liveLogParamLJFF.LIZJ("search_keyword", itemMobParam.LJFF);
                liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(this.a.f));
                liveLogParamLJFF.LIZJ("watch_paidlive_status", C874000YAh.LIZLLL(this.a.i));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", itemMobParam.LJIIL);
                jSONObject.put("search_result_id", itemMobParam.LJIL.invoke(this.a.f));
                jSONObject.put("list_item_id", itemMobParam.LJJIFFI.invoke(this.a.f));
                jSONObject.put("search_keyword", itemMobParam.LJFF);
                jSONObject.put("enter_from", itemMobParam.LJII);
                jSONObject.put("token_type", "live_ing");
                for (Map.Entry entry : ((LinkedHashMap) itemMobParam.LJJJIL).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Aweme aweme6 = this.a.f;
                if (aweme6 == null || !aweme6.isAd() || (aweme2 = this.a.f) == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || awemeRawAdLIZIZ4.getSystemOrigin() != 72) {
                    str = "0";
                }
                liveLogParamLJFF.LIZJ("is_life", str);
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
                return;
            }
            LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
            livesdkLiveShowMobEvent.LJLJLJ(itemMobParam.LJII);
            livesdkLiveShowMobEvent.LJJJLZIJ(itemMobParam.LJIIIIZZ);
            livesdkLiveShowMobEvent.LJJJJIZL(LIZLLL());
            Aweme aweme7 = this.a.f;
            if (aweme7 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme7)) != null) {
                lValueOf = Long.valueOf(roomLIZ.getId());
            } else {
                lValueOf = null;
            }
            livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(lValueOf));
            livesdkLiveShowMobEvent.LJJJJI("click");
            livesdkLiveShowMobEvent.LJJLL(itemMobParam.LJIIL);
            livesdkLiveShowMobEvent.LJLIIIL(itemMobParam.LIZLLL);
            Aweme aweme8 = this.a.f;
            if (aweme8 != null) {
                requestId = aweme8.getRequestId();
            } else {
                requestId = null;
            }
            livesdkLiveShowMobEvent.LJJJI(requestId);
            livesdkLiveShowMobEvent.LJJLIIIJJIZ(LJII());
            Aweme aweme9 = this.a.f;
            if (aweme9 != null) {
                roomLIZ3 = AwemeUtilsKt.LIZ(aweme9);
            }
            livesdkLiveShowMobEvent.LJLL(roomLIZ3);
            livesdkLiveShowMobEvent.LJJZ(itemMobParam.LJFF);
            livesdkLiveShowMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
            livesdkLiveShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
            String str2 = itemMobParam.LJJLIIIJL;
            if ((str2 == null || str2.length() == 0) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.f)) != null && awemeRawAdLIZIZ.isSearchFirstLocalLiveAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.a.f)) != null && (logExtra = awemeRawAdLIZIZ2.getLogExtra()) != null) {
                str2 = logExtra;
            }
            livesdkLiveShowMobEvent.LJLILLLLZI(str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_id", itemMobParam.LJIIL);
            jSONObject2.put("search_result_id", itemMobParam.LJIL.invoke(this.a.f));
            jSONObject2.put("list_item_id", itemMobParam.LJJIFFI.invoke(this.a.f));
            String str3 = itemMobParam.LJIIIZ;
            if (str3 != null && str3.length() != 0) {
                jSONObject2.put("search_method_type", itemMobParam.LJIIIZ);
            }
            for (Map.Entry entry2 : ((LinkedHashMap) itemMobParam.LJJJIL).entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            Aweme aweme10 = this.a.f;
            if (aweme10 != null && aweme10.isAd()) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null && (c0ybhLIZJ = iSearchBusinessServiceLIZIZ.LIZJ()) != null) {
                    c0ybhLIZJ.LIZIZ(AwemeRawAdExtensions.LIZIZ(this.a.f), jSONObject2, itemMobParam);
                }
            }
            livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            livesdkLiveShowMobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            HashMap map = new HashMap();
            Aweme aweme11 = this.a.f;
            if (aweme11 == null || !aweme11.isAd() || (aweme = this.a.f) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ3.getSystemOrigin() != 72) {
                str = "0";
            }
            map.put("is_life", str);
            livesdkLiveShowMobEvent.appendExtraParams(map);
            LivesdkLiveShowMobEvent livesdkLiveShowMobEvent2 = livesdkLiveShowMobEvent;
            Map<String, ? extends Object> map2 = itemMobParam.LJJLJ;
            if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it.next();
                    livesdkLiveShowMobEvent2.LJJI((String) entry3.getKey(), String.valueOf(entry3.getValue()));
                }
            }
            livesdkLiveShowMobEvent2.post();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPause() {
        ItemMobParam itemMobParam;
        Integer numValueOf;
        Integer numValueOf2;
        Room roomLIZ;
        int vRType;
        Aweme aweme;
        Integer numValueOf3;
        int vRType2;
        String groupId;
        String groupId2;
        C0YBH c0ybhLIZJ;
        C0YG3 c0yg3LLLLLZL;
        Room roomLJIIIIZZ = LJIIIIZZ();
        if (roomLJIIIIZZ != null && roomLJIIIIZZ.isFinish()) {
            return;
        }
        C0Y9M c0y9m = this.a;
        Room roomLIZ2 = null;
        if (c0y9m.j && this.c > 0) {
            ItemMobParam itemMobParam2 = c0y9m.g;
            if (itemMobParam2 != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Room roomLJIIIIZZ2 = LJIIIIZZ();
                if (roomLJIIIIZZ2 == null || !roomLJIIIIZZ2.isVsLive()) {
                    if (C860360XiJ.LIZ && (aweme = this.a.f) != null) {
                        Intrinsics.checkNotNull(aweme);
                        LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                        liveLogParamLJFF.LIZ = itemMobParam2.LJII;
                        liveLogParamLJFF.LIZIZ = LJI("live_cell");
                        liveLogParamLJFF.LIZJ("anchor_id", LIZLLL());
                        liveLogParamLJFF.LIZJ("room_id", LJII());
                        liveLogParamLJFF.LIZJ("search_keyword", itemMobParam2.LJFF);
                        liveLogParamLJFF.LIZJ("account_type", "click");
                        liveLogParamLJFF.LJ = "click";
                        liveLogParamLJFF.LIZJ("request_id", (String) itemMobParam2.LJJIIJ.invoke());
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
                        liveLogParamLJFF.LIZLLL(itemMobParam2.LJJIIJZLJL);
                        liveLogParamLJFF.LIZLLL(itemMobParam2.LJJJIL);
                        Room roomLJIIIIZZ3 = LJIIIIZZ();
                        if (roomLJIIIIZZ3 != null) {
                            vRType2 = roomLJIIIIZZ3.getVRType();
                        } else {
                            vRType2 = 0;
                        }
                        liveLogParamLJFF.LIZ(Integer.valueOf(vRType2), "vr_type");
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy.LIZ.LIZIZ("livesdk_live_window_duration_v2", liveLogParamLJFF);
                    } else {
                        LivesdkLiveWindowDurationV2MobEvent livesdkLiveWindowDurationV2MobEvent = new LivesdkLiveWindowDurationV2MobEvent();
                        livesdkLiveWindowDurationV2MobEvent.LJLJLJ(itemMobParam2.LJII);
                        livesdkLiveWindowDurationV2MobEvent.LJJJLZIJ(LJI("live_cell"));
                        livesdkLiveWindowDurationV2MobEvent.LJJZ(itemMobParam2.LJFF);
                        livesdkLiveWindowDurationV2MobEvent.LJJJJIZL(LIZLLL());
                        livesdkLiveWindowDurationV2MobEvent.LJLJLLL(LJII());
                        livesdkLiveWindowDurationV2MobEvent.LJLJL();
                        livesdkLiveWindowDurationV2MobEvent.LJJJI((String) itemMobParam2.LJJIIJ.invoke());
                        livesdkLiveWindowDurationV2MobEvent.LJJJLIIL(jCurrentTimeMillis - this.c);
                        Aweme aweme3 = this.a.f;
                        if (aweme3 != null) {
                            numValueOf2 = Integer.valueOf(aweme3.getAwemePosition());
                        } else {
                            numValueOf2 = null;
                        }
                        livesdkLiveWindowDurationV2MobEvent.LJJLIIIJLJLI(numValueOf2);
                        Aweme aweme4 = this.a.f;
                        if (aweme4 != null) {
                            roomLIZ = AwemeUtilsKt.LIZ(aweme4);
                        } else {
                            roomLIZ = null;
                        }
                        livesdkLiveWindowDurationV2MobEvent.LJLL(roomLIZ);
                        livesdkLiveWindowDurationV2MobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
                        livesdkLiveWindowDurationV2MobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
                        livesdkLiveWindowDurationV2MobEvent.appendExtraParams(itemMobParam2.LJJIIJZLJL);
                        livesdkLiveWindowDurationV2MobEvent.appendExtraParams(itemMobParam2.LJJJIL);
                        LivesdkLiveWindowDurationV2MobEvent livesdkLiveWindowDurationV2MobEvent2 = livesdkLiveWindowDurationV2MobEvent;
                        Room roomLJIIIIZZ4 = LJIIIIZZ();
                        if (roomLJIIIIZZ4 != null) {
                            vRType = roomLJIIIIZZ4.getVRType();
                        } else {
                            vRType = 0;
                        }
                        livesdkLiveWindowDurationV2MobEvent2.LJLLI(vRType);
                        livesdkLiveWindowDurationV2MobEvent2.LJ("action_type", "click", InterfaceC1992507kW.LIZ);
                        livesdkLiveWindowDurationV2MobEvent2.post();
                    }
                }
                long j = jCurrentTimeMillis - this.c;
                ItemMobParam itemMobParam3 = this.a.g;
                if (itemMobParam3 != null) {
                    SearchLiveDurationMobEvent searchLiveDurationMobEvent = new SearchLiveDurationMobEvent(this.a.f, itemMobParam3);
                    searchLiveDurationMobEvent.LJJJLZIJ(itemMobParam3.LJIIIIZZ);
                    searchLiveDurationMobEvent.LJJIJIIJI(itemMobParam3.LJII);
                    searchLiveDurationMobEvent.LJJLL(itemMobParam3.LJIIL);
                    searchLiveDurationMobEvent.LJJZ(itemMobParam3.LJFF);
                    searchLiveDurationMobEvent.LJLIIIL(itemMobParam3.LIZLLL);
                    searchLiveDurationMobEvent.LJJLIIIJL(itemMobParam3.LJIILLIIL);
                    searchLiveDurationMobEvent.LJJLIIIJ(itemMobParam3.LJIILJJIL);
                    searchLiveDurationMobEvent.LJJJJIZL(LIZLLL());
                    searchLiveDurationMobEvent.LJJLIIIJJIZ(LJII());
                    searchLiveDurationMobEvent.LJLI(itemMobParam3.LJIL.invoke(this.a.f));
                    searchLiveDurationMobEvent.LJJLIIJ(Integer.valueOf(itemMobParam3.LJIIZILJ));
                    searchLiveDurationMobEvent.appendExtraParams(itemMobParam3.LJJJIL);
                    SearchLiveDurationMobEvent searchLiveDurationMobEvent2 = searchLiveDurationMobEvent;
                    searchLiveDurationMobEvent2.LJJJLIIL(j);
                    searchLiveDurationMobEvent2.LJJI("is_aladdin", itemMobParam3.LJJLI);
                    Intrinsics.checkNotNull(searchLiveDurationMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
                    searchLiveDurationMobEvent2.LJJI("token_type", itemMobParam3.LJJIIZI);
                    Intrinsics.checkNotNull(searchLiveDurationMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
                    searchLiveDurationMobEvent2.LJJI("result_source", itemMobParam3.LJJLIIIIJ);
                    Intrinsics.checkNotNull(searchLiveDurationMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
                    searchLiveDurationMobEvent2.LJJIIZI(itemMobParam3.LJJJLL);
                    ISearchService.LIZ.getClass();
                    ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
                    if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
                        c0yg3LLLLLZL.appendAdParam(searchLiveDurationMobEvent2, this.a.f);
                    }
                    ChannelLogDataWrapper channelLogDataWrapper = this.a.f2550m;
                    if (channelLogDataWrapper != null) {
                        searchLiveDurationMobEvent2.LJJJJ(channelLogDataWrapper);
                    }
                    Aweme aweme5 = this.a.f;
                    if (aweme5 != null) {
                        groupId = aweme5.getGroupId();
                    } else {
                        groupId = null;
                    }
                    searchLiveDurationMobEvent2.LJ("list_item_id", String.valueOf(groupId), InterfaceC1992507kW.LIZ);
                    searchLiveDurationMobEvent2.appendExtraParams(itemMobParam3.LJJIIJZLJL);
                    Aweme aweme6 = this.a.f;
                    if (aweme6 != null && aweme6.isAd() && C861680XkR.LIZ()) {
                        ISearchBusinessService.LIZ.getClass();
                        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                        if (iSearchBusinessServiceLIZIZ != null && (c0ybhLIZJ = iSearchBusinessServiceLIZIZ.LIZJ()) != null) {
                            c0ybhLIZJ.LIZ(AwemeRawAdExtensions.LIZIZ(this.a.f), searchLiveDurationMobEvent2);
                        }
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.f);
                        if ((awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSearchFirstLocalLiveAd()) || Intrinsics.areEqual(itemMobParam3.LJII, "search_order_center_tab_shop") || Intrinsics.areEqual(itemMobParam3.LJII, "ecom_search_except_search_order_center_shop")) {
                            Aweme aweme7 = this.a.f;
                            if (aweme7 != null) {
                                groupId2 = aweme7.getGroupId();
                            } else {
                                groupId2 = null;
                            }
                            searchLiveDurationMobEvent2.LIZLLL("list_item_id", groupId2);
                        }
                    }
                    searchLiveDurationMobEvent2.LJLILLLLZI(itemMobParam3.LJJLIIIJL);
                    searchLiveDurationMobEvent2.LJLIIL(itemMobParam3.LJJLIIIJJIZ);
                    searchLiveDurationMobEvent2.post();
                }
            }
            C0YBF c0ybf = this.a.n;
            if (c0ybf != null) {
                c0ybf.LIZ(System.currentTimeMillis() - this.c);
            }
        }
        if (this.d > 0 && (itemMobParam = this.a.g) != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Room roomLJIIIIZZ5 = LJIIIIZZ();
            if (roomLJIIIIZZ5 == null || !roomLJIIIIZZ5.isVsLive()) {
                LivesdkLiveWindowDurationMobEvent livesdkLiveWindowDurationMobEvent = new LivesdkLiveWindowDurationMobEvent();
                livesdkLiveWindowDurationMobEvent.LJLJLJ(itemMobParam.LJII);
                livesdkLiveWindowDurationMobEvent.LJJJLZIJ(itemMobParam.LJIIIIZZ);
                livesdkLiveWindowDurationMobEvent.LJJJJIZL(LIZLLL());
                livesdkLiveWindowDurationMobEvent.LJLJLLL(LJII());
                livesdkLiveWindowDurationMobEvent.LJLJL();
                livesdkLiveWindowDurationMobEvent.LJJJI((String) itemMobParam.LJJIIJ.invoke());
                livesdkLiveWindowDurationMobEvent.LJJJLIIL(jCurrentTimeMillis2 - this.d);
                Aweme aweme8 = this.a.f;
                if (aweme8 != null) {
                    numValueOf = Integer.valueOf(aweme8.getAwemePosition());
                } else {
                    numValueOf = null;
                }
                livesdkLiveWindowDurationMobEvent.LJJLIIIJLJLI(numValueOf);
                Aweme aweme9 = this.a.f;
                if (aweme9 != null) {
                    roomLIZ2 = AwemeUtilsKt.LIZ(aweme9);
                }
                livesdkLiveWindowDurationMobEvent.LJLL(roomLIZ2);
                livesdkLiveWindowDurationMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
                livesdkLiveWindowDurationMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
                livesdkLiveWindowDurationMobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
                livesdkLiveWindowDurationMobEvent.appendExtraParams(itemMobParam.LJJJIL);
                livesdkLiveWindowDurationMobEvent.post();
            }
        }
        this.c = 0L;
    }

    public C0YBG(C0Y9M dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = dataProvider;
        this.b = -1L;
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
}
