package X;

import Y.ACallableS116S0200000_21;
import Y.ACallableS5S0200100_21;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowDurationV2MobEvent;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YBA, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YBA implements InterfaceC909250Zey {
    public final C0Y9M a;
    public int b;
    public long c;
    public long d;
    public long e;

    @Override // X.InterfaceC909250Zey, com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LIZ(int i, Long l, String str, boolean z) {
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
    public final void LLJJ(Bundle bundle) {
    }

    @Override // X.InterfaceC909250Zey
    public final void onBind() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onDestroy() {
    }

    @Override // X.InterfaceC909250Zey
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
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
    public final void LJFF() {
        this.e = System.currentTimeMillis();
    }

    @Override // X.InterfaceC909250Zey
    public final void onInit() {
        this.d = 0L;
    }

    public final ItemMobParam LJIIIZ() {
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null) {
            return c0yd0LIZIZ.LIZLLL;
        }
        return null;
    }

    public final Room LJIIJ() {
        Aweme aweme = this.a.f;
        if (aweme != null) {
            return AwemeUtilsKt.LIZ(aweme);
        }
        return null;
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZJ() {
        C875950YHu c875950YHu;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.LIZ();
        }
        this.c = System.currentTimeMillis();
    }

    @Override // X.InterfaceC909250Zey
    public final void LJ() {
        if (this.a.j && this.d > 0) {
            onPause();
        }
    }

    public final String LJIIIIZZ() {
        Long lValueOf;
        Room roomLJIIJ = LJIIJ();
        if (roomLJIIJ != null) {
            lValueOf = Long.valueOf(roomLJIIJ.getId());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public final String LIZLLL() {
        String idString;
        User owner;
        Room roomLJIIJ = LJIIJ();
        if (roomLJIIJ == null || (idString = roomLJIIJ.getOwnerUserIdString()) == null) {
            Room roomLJIIJ2 = LJIIJ();
            if (roomLJIIJ2 != null && (owner = roomLJIIJ2.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
        }
        return String.valueOf(idString);
    }

    public final String LJI() {
        String str;
        Map<String, String> map;
        ItemMobParam itemMobParamLJIIIZ = LJIIIZ();
        if (itemMobParamLJIIIZ != null && (map = itemMobParamLJIIIZ.LJJIIJZLJL) != null) {
            str = map.get("enter_from");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            ItemMobParam itemMobParamLJIIIZ2 = LJIIIZ();
            if (itemMobParamLJIIIZ2 == null) {
                return null;
            }
            return itemMobParamLJIIIZ2.LJII;
        }
        return str;
    }

    public final String LJII() {
        String str;
        Map<String, String> map;
        ItemMobParam itemMobParamLJIIIZ = LJIIIZ();
        if (itemMobParamLJIIIZ != null && (map = itemMobParamLJIIIZ.LJJIIJZLJL) != null) {
            str = map.get("enter_method");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            ItemMobParam itemMobParamLJIIIZ2 = LJIIIZ();
            if (itemMobParamLJIIIZ2 == null) {
                return null;
            }
            return itemMobParamLJIIIZ2.LJIIIIZZ;
        }
        return str;
    }

    public final String LJIIJJI() {
        Map<String, String> map;
        String str;
        ItemMobParam itemMobParamLJIIIZ = LJIIIZ();
        if (itemMobParamLJIIIZ != null && (map = itemMobParamLJIIIZ.LJJIIJZLJL) != null && (str = map.get("search_keyword")) != null && str.length() != 0) {
            return str;
        }
        ItemMobParam itemMobParamLJIIIZ2 = LJIIIZ();
        if (itemMobParamLJIIIZ2 == null) {
            return null;
        }
        return itemMobParamLJIIIZ2.LJFF;
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        long j;
        LivePlayerView playerView;
        ILivePlayerClient client;
        C875950YHu c875950YHu;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        Room roomLIZ = null;
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.onFirstFrame();
        }
        this.d = System.currentTimeMillis();
        if (this.c >= 0) {
            ItemMobParam itemMobParam = this.a.g;
            if (itemMobParam != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = this.c;
                if (j2 < jCurrentTimeMillis) {
                    j = jCurrentTimeMillis - j2;
                } else {
                    j = -1;
                }
                Task.call(new ACallableS116S0200000_21(this, itemMobParam, 8), MobClickHelper.getExecutorService());
                InterfaceC909240Zex interfaceC909240Zex = this.a.h;
                if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null) {
                    MutableLiveData<C902970ZNs> vrBgLogUpdateOrSend = client.getEventHub().getVrBgLogUpdateOrSend();
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("is_preview", ProfileManager.VERSION);
                    pairArr[1] = TuplesKt.to("enter_duration", String.valueOf(j));
                    pairArr[2] = TuplesKt.to("preview_render_start_time", String.valueOf(jCurrentTimeMillis));
                    String strLJII = LJII();
                    String str = "";
                    if (strLJII == null) {
                        strLJII = "";
                    }
                    pairArr[3] = TuplesKt.to("enter_method", strLJII);
                    String strLJI = LJI();
                    if (strLJI != null) {
                        str = strLJI;
                    }
                    pairArr[4] = TuplesKt.to("enter_from_merge", str);
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    Aweme aweme = this.a.f;
                    if (aweme != null) {
                        roomLIZ = AwemeUtilsKt.LIZ(aweme);
                    }
                    mapHashMapOf.putAll(C265110AKk.LIZ(roomLIZ));
                    vrBgLogUpdateOrSend.setValue(new C902970ZNs(false, true, false, mapHashMapOf, 5));
                }
            }
            this.c = -1L;
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onPause() {
        String str;
        Integer numValueOf;
        Room roomLIZ;
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        Map<String, ? extends Object> map;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        String str2;
        Room roomLIZ2;
        Integer numValueOf2;
        int vRType;
        DcmInfo dcmInfo2;
        Map<String, Object> mapLIZ2;
        String string2;
        Map<String, ? extends Object> map2;
        Set<Map.Entry<String, ? extends Object>> setEntrySet2;
        Aweme aweme;
        String str3;
        Integer numValueOf3;
        int vRType2;
        DcmInfo dcmInfo3;
        String string3;
        Map<String, Object> mapLIZ3;
        String string4;
        C875950YHu c875950YHu;
        Room roomLJIIJ = LJIIJ();
        if (roomLJIIJ != null && roomLJIIJ.isFinish()) {
            return;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.LIZJ();
        }
        if (this.a.j && this.d > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.d;
            if (C860360XiJ.LIZ && (aweme = this.a.f) != null) {
                Intrinsics.checkNotNull(aweme);
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZ = LJI();
                liveLogParamLJFF.LIZIZ = LJII();
                liveLogParamLJFF.LIZJ("anchor_id", LIZLLL());
                liveLogParamLJFF.LIZJ("room_id", LJIIIIZZ());
                liveLogParamLJFF.LIZJ("search_keyword", LJIIJJI());
                liveLogParamLJFF.LIZJ("account_type", "click");
                liveLogParamLJFF.LJ = "click";
                ItemMobParam itemMobParamLJIIIZ = LJIIIZ();
                if (itemMobParamLJIIIZ != null) {
                    str3 = itemMobParamLJIIIZ.LJIIL;
                } else {
                    str3 = null;
                }
                liveLogParamLJFF.LIZJ("request_id", str3);
                liveLogParamLJFF.LIZIZ(Long.valueOf(jCurrentTimeMillis), "duration");
                Aweme aweme2 = this.a.f;
                if (aweme2 != null) {
                    numValueOf3 = Integer.valueOf(aweme2.getAwemePosition());
                } else {
                    numValueOf3 = null;
                }
                liveLogParamLJFF.LIZ(numValueOf3, "order");
                liveLogParamLJFF.LIZJ("watch_paidlive_status", C874000YAh.LIZLLL(this.a.i));
                liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(this.a.f));
                Room roomLJIIJ2 = LJIIJ();
                if (roomLJIIJ2 != null) {
                    vRType2 = roomLJIIJ2.getVRType();
                } else {
                    vRType2 = 0;
                }
                liveLogParamLJFF.LIZ(Integer.valueOf(vRType2), "vr_type");
                C0Y4L c0y4l = this.a.s;
                if (c0y4l != null && (mapLIZ3 = c0y4l.LIZ()) != null) {
                    for (Map.Entry<String, Object> entry : mapLIZ3.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            string4 = value.toString();
                        } else {
                            string4 = null;
                        }
                        liveLogParamLJFF.LIZJ(key, string4);
                    }
                }
                Aweme aweme3 = this.a.f;
                if (aweme3 != null && (dcmInfo3 = aweme3.getDcmInfo()) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    EventTrackingUtils.mergeSearchParamsFromDcm(linkedHashMap, dcmInfo3, Boolean.FALSE);
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        String str4 = (String) entry2.getKey();
                        Object value2 = entry2.getValue();
                        if (value2 != null) {
                            string3 = value2.toString();
                        } else {
                            string3 = null;
                        }
                        liveLogParamLJFF.LIZJ(str4, string3);
                    }
                }
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZIZ("livesdk_live_window_duration_v2", liveLogParamLJFF);
            } else {
                LivesdkLiveWindowDurationV2MobEvent livesdkLiveWindowDurationV2MobEvent = new LivesdkLiveWindowDurationV2MobEvent();
                livesdkLiveWindowDurationV2MobEvent.LJLJLJ(LJI());
                livesdkLiveWindowDurationV2MobEvent.LJJJLZIJ(LJII());
                livesdkLiveWindowDurationV2MobEvent.LJJJJIZL(LIZLLL());
                livesdkLiveWindowDurationV2MobEvent.LJLJLLL(LJIIIIZZ());
                livesdkLiveWindowDurationV2MobEvent.LJJZ(LJIIJJI());
                livesdkLiveWindowDurationV2MobEvent.LJLJL();
                ItemMobParam itemMobParamLJIIIZ2 = LJIIIZ();
                if (itemMobParamLJIIIZ2 != null) {
                    str2 = itemMobParamLJIIIZ2.LJIIL;
                } else {
                    str2 = null;
                }
                livesdkLiveWindowDurationV2MobEvent.LJJJI(str2);
                Aweme aweme4 = this.a.f;
                if (aweme4 != null) {
                    roomLIZ2 = AwemeUtilsKt.LIZ(aweme4);
                } else {
                    roomLIZ2 = null;
                }
                livesdkLiveWindowDurationV2MobEvent.LJLL(roomLIZ2);
                livesdkLiveWindowDurationV2MobEvent.LJJJLIIL(jCurrentTimeMillis);
                Aweme aweme5 = this.a.f;
                if (aweme5 != null) {
                    numValueOf2 = Integer.valueOf(aweme5.getAwemePosition());
                } else {
                    numValueOf2 = null;
                }
                livesdkLiveWindowDurationV2MobEvent.LJJLIIIJLJLI(numValueOf2);
                livesdkLiveWindowDurationV2MobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
                livesdkLiveWindowDurationV2MobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
                Room roomLJIIJ3 = LJIIJ();
                if (roomLJIIJ3 != null) {
                    vRType = roomLJIIJ3.getVRType();
                } else {
                    vRType = 0;
                }
                livesdkLiveWindowDurationV2MobEvent.LJLLI(vRType);
                Aweme aweme6 = this.a.f;
                if (aweme6 != null) {
                    dcmInfo2 = aweme6.getDcmInfo();
                } else {
                    dcmInfo2 = null;
                }
                livesdkLiveWindowDurationV2MobEvent.LJJIJ(dcmInfo2, false);
                livesdkLiveWindowDurationV2MobEvent.LJ("action_type", "click", InterfaceC1992507kW.LIZ);
                ItemMobParam itemMobParamLJIIIZ3 = LJIIIZ();
                if (itemMobParamLJIIIZ3 != null && (map2 = itemMobParamLJIIIZ3.LJJLJ) != null && (setEntrySet2 = map2.entrySet()) != null) {
                    Iterator<T> it = setEntrySet2.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) it.next();
                        livesdkLiveWindowDurationV2MobEvent.LIZLLL((String) entry3.getKey(), String.valueOf(entry3.getValue()));
                    }
                }
                C0Y4L c0y4l2 = this.a.s;
                if (c0y4l2 != null && (mapLIZ2 = c0y4l2.LIZ()) != null) {
                    for (Map.Entry<String, Object> entry4 : mapLIZ2.entrySet()) {
                        String key2 = entry4.getKey();
                        Object value3 = entry4.getValue();
                        if (value3 != null) {
                            string2 = value3.toString();
                        } else {
                            string2 = null;
                        }
                        livesdkLiveWindowDurationV2MobEvent.LIZLLL(key2, string2);
                    }
                }
                livesdkLiveWindowDurationV2MobEvent.post();
            }
            ItemMobParam itemMobParam = this.a.g;
            if (itemMobParam != null) {
                Task.call(new ACallableS5S0200100_21(jCurrentTimeMillis, this, itemMobParam, 0), MobClickHelper.getExecutorService());
            }
        }
        if (this.e > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LivesdkLiveWindowDurationMobEvent livesdkLiveWindowDurationMobEvent = new LivesdkLiveWindowDurationMobEvent();
            livesdkLiveWindowDurationMobEvent.LJLJLJ(LJI());
            livesdkLiveWindowDurationMobEvent.LJJJLZIJ(LJII());
            livesdkLiveWindowDurationMobEvent.LJJJJIZL(LIZLLL());
            livesdkLiveWindowDurationMobEvent.LJLJLLL(LJIIIIZZ());
            livesdkLiveWindowDurationMobEvent.LJLJL();
            ItemMobParam itemMobParamLJIIIZ4 = LJIIIZ();
            if (itemMobParamLJIIIZ4 != null) {
                str = itemMobParamLJIIIZ4.LJIIL;
            } else {
                str = null;
            }
            livesdkLiveWindowDurationMobEvent.LJJJI(str);
            livesdkLiveWindowDurationMobEvent.LJJJLIIL(jCurrentTimeMillis2 - this.e);
            Aweme aweme7 = this.a.f;
            if (aweme7 != null) {
                numValueOf = Integer.valueOf(aweme7.getAwemePosition());
            } else {
                numValueOf = null;
            }
            livesdkLiveWindowDurationMobEvent.LJJLIIIJLJLI(numValueOf);
            Aweme aweme8 = this.a.f;
            if (aweme8 != null) {
                roomLIZ = AwemeUtilsKt.LIZ(aweme8);
            } else {
                roomLIZ = null;
            }
            livesdkLiveWindowDurationMobEvent.LJLL(roomLIZ);
            livesdkLiveWindowDurationMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.a.i));
            livesdkLiveWindowDurationMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.a.f));
            Aweme aweme9 = this.a.f;
            if (aweme9 != null) {
                dcmInfo = aweme9.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            livesdkLiveWindowDurationMobEvent.LJJIJ(dcmInfo, false);
            ItemMobParam itemMobParamLJIIIZ5 = LJIIIZ();
            if (itemMobParamLJIIIZ5 != null && (map = itemMobParamLJIIIZ5.LJJLJ) != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it2.next();
                    livesdkLiveWindowDurationMobEvent.LIZLLL((String) entry5.getKey(), String.valueOf(entry5.getValue()));
                }
            }
            C0Y4L c0y4l3 = this.a.s;
            if (c0y4l3 != null && (mapLIZ = c0y4l3.LIZ()) != null) {
                for (Map.Entry<String, Object> entry6 : mapLIZ.entrySet()) {
                    String key3 = entry6.getKey();
                    Object value4 = entry6.getValue();
                    if (value4 != null) {
                        string = value4.toString();
                    } else {
                        string = null;
                    }
                    livesdkLiveWindowDurationMobEvent.LIZLLL(key3, string);
                }
            }
            livesdkLiveWindowDurationMobEvent.post();
        }
        this.d = 0L;
    }

    public C0YBA(C0Y9M dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = dataProvider;
        this.b = -1;
        this.c = -1L;
    }
}
