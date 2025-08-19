package X;

import Y.ACallableS116S0200000_21;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveWindowShowMobEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YB8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YB8 implements InterfaceC909250Zey {
    public final Context a;
    public final C0Y9M b;
    public long c;
    public long d;
    public long e;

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
        this.d = 0L;
    }

    @Override // X.InterfaceC909250Zey
    public final void onInit() {
        this.d = 0L;
    }

    @Override // X.InterfaceC909250Zey
    public final void LIZJ() {
        this.c = System.currentTimeMillis();
        this.e = System.currentTimeMillis();
    }

    public final Room LJIIIIZZ() {
        Aweme aweme = this.b.f;
        if (aweme != null) {
            return AwemeUtilsKt.LIZ(aweme);
        }
        return null;
    }

    @Override // X.InterfaceC909250Zey
    public final void LJ() {
        C0YG4.LJIIJ(this.b.f, "break", null, true, System.currentTimeMillis() - this.d, null, 100);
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

    @Override // X.InterfaceC909250Zey
    public final void onFinish() {
        C0YG4.LJIIJ(this.b.f, "over", null, true, System.currentTimeMillis() - this.d, null, 100);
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
    public final void onBind() throws JSONException {
        Long lValueOf;
        Room roomLIZ;
        Long lValueOf2;
        Room roomLIZ2;
        ItemMobParam itemMobParam = this.b.g;
        if (itemMobParam != null) {
            Room roomLJIIIIZZ = LJIIIIZZ();
            if (roomLJIIIIZZ != null && roomLJIIIIZZ.isVsLive()) {
                return;
            }
            Aweme aweme = this.b.f;
            String requestId = null;
            if (C860360XiJ.LIZ && aweme != null) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                liveLogParamLJFF.LIZ = itemMobParam.LJII;
                liveLogParamLJFF.LIZIZ = itemMobParam.LJIIIIZZ;
                liveLogParamLJFF.LIZJ("anchor_id", LIZLLL());
                Aweme aweme2 = this.b.f;
                if (aweme2 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme2)) != null) {
                    lValueOf2 = Long.valueOf(roomLIZ2.getId());
                } else {
                    lValueOf2 = null;
                }
                liveLogParamLJFF.LIZJ("room_id", String.valueOf(lValueOf2));
                liveLogParamLJFF.LIZJ("account_type", "click");
                liveLogParamLJFF.LJ = "click";
                liveLogParamLJFF.LIZJ("search_id", itemMobParam.LJIIL);
                liveLogParamLJFF.LIZJ("search_type", itemMobParam.LIZLLL);
                Aweme aweme3 = this.b.f;
                if (aweme3 != null) {
                    requestId = aweme3.getRequestId();
                }
                liveLogParamLJFF.LIZJ("request_id", requestId);
                liveLogParamLJFF.LIZJ("live_id", LJII());
                liveLogParamLJFF.LIZJ("search_keyword", itemMobParam.LJFF);
                liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(this.b.f));
                liveLogParamLJFF.LIZJ("watch_paidlive_status", C874000YAh.LIZLLL(this.b.i));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", itemMobParam.LJIIL);
                jSONObject.put("search_result_id", itemMobParam.LJIL.invoke(this.b.f));
                jSONObject.put("list_item_id", itemMobParam.LJJIFFI.invoke(this.b.f));
                jSONObject.put("search_keyword", itemMobParam.LJFF);
                jSONObject.put("enter_from", itemMobParam.LJII);
                jSONObject.put("token_type", "live_ing");
                for (Map.Entry entry : ((LinkedHashMap) itemMobParam.LJJJIL).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
                return;
            }
            LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
            livesdkLiveShowMobEvent.LJLJLJ(itemMobParam.LJII);
            livesdkLiveShowMobEvent.LJJJLZIJ(itemMobParam.LJIIIIZZ);
            livesdkLiveShowMobEvent.LJJJJIZL(LIZLLL());
            Aweme aweme4 = this.b.f;
            if (aweme4 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme4)) != null) {
                lValueOf = Long.valueOf(roomLIZ.getId());
            } else {
                lValueOf = null;
            }
            livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(lValueOf));
            livesdkLiveShowMobEvent.LJJJJI("click");
            livesdkLiveShowMobEvent.LJJLL(itemMobParam.LJIIL);
            livesdkLiveShowMobEvent.LJLIIIL(itemMobParam.LIZLLL);
            Aweme aweme5 = this.b.f;
            if (aweme5 != null) {
                requestId = aweme5.getRequestId();
            }
            livesdkLiveShowMobEvent.LJJJI(requestId);
            livesdkLiveShowMobEvent.LJJLIIIJJIZ(LJII());
            livesdkLiveShowMobEvent.LJJZ(itemMobParam.LJFF);
            livesdkLiveShowMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.b.i));
            livesdkLiveShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.b.f));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_id", itemMobParam.LJIIL);
            jSONObject2.put("search_result_id", itemMobParam.LJIL.invoke(this.b.f));
            jSONObject2.put("list_item_id", itemMobParam.LJJIFFI.invoke(this.b.f));
            for (Map.Entry entry2 : ((LinkedHashMap) itemMobParam.LJJJIL).entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            livesdkLiveShowMobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            livesdkLiveShowMobEvent.post();
        }
    }

    @Override // X.InterfaceC909250Zey
    public final void onFirstFrame() {
        Room room;
        IRoom liveRoom;
        this.d = System.currentTimeMillis();
        long jCurrentTimeMillis = 0;
        if (this.c >= 0) {
            ItemMobParam itemMobParam = this.b.g;
            if (itemMobParam != null) {
                Task.call(new ACallableS116S0200000_21(this, itemMobParam, 3), MobClickHelper.getExecutorService());
            }
            ItemMobParam itemMobParam2 = this.b.g;
            if (itemMobParam2 != null) {
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                eventJsonBuilder.addValuePair("enter_from_merge", itemMobParam2.LJII);
                eventJsonBuilder.addValuePair("enter_method", "live_cover");
                eventJsonBuilder.addValuePair("action_type", "click");
                eventJsonBuilder.addValuePair("anchor_id", LIZLLL());
                eventJsonBuilder.addValuePair("room_id", LJII());
                eventJsonBuilder.addValuePair("request_id", (String) itemMobParam2.LJJIIJ.invoke());
                eventJsonBuilder.addValuePair("log_pb", C1972707hK.LIZ.LIZIZ((String) itemMobParam2.LJJIIJ.invoke()));
                if (this.c >= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.c;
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
            this.c = -1L;
            C0YG4.LJIIJ(this.b.f, "play", null, true, 0L, null, 116);
        }
        ItemMobParam itemMobParam3 = this.b.g;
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
            Aweme aweme = this.b.f;
            if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                room = AwemeUtilsKt.toRoom(liveRoom);
            } else {
                room = null;
            }
            livesdkLiveWindowShowMobEvent.LJLL(room);
            livesdkLiveWindowShowMobEvent.LJJJI((String) itemMobParam3.LJJIIJ.invoke());
            livesdkLiveWindowShowMobEvent.LJLJJLL(C874000YAh.LIZLLL(this.b.i));
            livesdkLiveWindowShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.b.f));
            livesdkLiveWindowShowMobEvent.appendExtraParams(itemMobParam3.LJJIIJZLJL);
            livesdkLiveWindowShowMobEvent.post();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0272  */
    @Override // X.InterfaceC909250Zey
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YB8.onPause():void");
    }

    @Override // X.InterfaceC909250Zey
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.d = 0L;
    }

    public final String LJI(String str) {
        ItemMobParam itemMobParam = this.b.g;
        if (itemMobParam == null || itemMobParam.LJIIIIZZ.length() <= 0) {
            return "live_cell";
        }
        return itemMobParam.LJIIIIZZ;
    }

    public C0YB8(Context context, C0Y9M dataProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = context;
        this.b = dataProvider;
        this.c = -1L;
    }
}
