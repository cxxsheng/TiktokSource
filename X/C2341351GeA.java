package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import io.reactivex.ObservableEmitter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.1GeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341351GeA extends AbstractC2340251GcO {
    public final C165S i;

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onDestroy() {
        HostServiceUtilsKt.LJIJI().LIZ(this.i);
        ILiveMergeRoomController.DefaultImpls.onDestroy(this);
        C207611165u.LIZJ(this);
    }

    @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        C207611165u.LIZIZ(this);
        HostServiceUtilsKt.LJIJI().LIZIZ(this.i);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && C5825028u.LIZ()) {
            if (event.LIZIZ == GoodsDialogState.OPEN) {
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelNl1 = liveLocalLifeViewModelLIZ.nl1(1);
                if (liveGoodsShelvesViewModelNl1 != null) {
                    liveGoodsShelvesViewModelNl1.S++;
                    return;
                }
                return;
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModelNl12 = liveLocalLifeViewModelLIZ.nl1(1);
            if (liveGoodsShelvesViewModelNl12 == null) {
                return;
            }
            int i = liveGoodsShelvesViewModelNl12.S - 1;
            liveGoodsShelvesViewModelNl12.S = i;
            if (i > 0) {
                return;
            }
            liveGoodsShelvesViewModelNl12.T = true;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveLifeShelfDetailSchema(C0JYV event) {
        ObservableEmitter<Map<String, Object>> observableEmitter;
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.k && TextUtils.equals(this.g, C02MG.LJFF(event.LIZ, "room_id"))) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.h);
            if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.ll1()) {
                return;
            }
            Map<String, Object> params = event.LIZ;
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            Intrinsics.checkNotNullParameter(params, "params");
            if ((!params.isEmpty()) && (observableEmitter = C2340481Gcl.LIZLLL) != null) {
                observableEmitter.onNext(params);
            }
        }
    }

    public final void onJsBroadCastEvent(JSONObject jSONObject) {
        Map<Integer, Map<String, String>> map;
        Map<String, String> map2;
        String strOptString;
        try {
            if (Intrinsics.areEqual(jSONObject.optString("eventName"), "address_change_container")) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("location_id");
                    if (strOptString2 != null) {
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("location_address");
                    if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("location_name")) != null) {
                    }
                    String strOptString3 = jSONObjectOptJSONObject.optString("user_address_id");
                    if (strOptString3 != null) {
                        linkedHashMap.put("user_address_id", strOptString3);
                    }
                }
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.h);
                if (liveLocalLifeViewModelLIZ != null && (map = liveLocalLifeViewModelLIZ.z) != null && (map2 = map.get(1)) != null) {
                    String json = LiveLifeSaaSUtil.LIZJ().toJson(linkedHashMap);
                    Intrinsics.checkNotNullExpressionValue(json, "getGson().toJson(addressInfo)");
                    map2.put("address_info", json);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.con2.liv420", "ojsbrocase", "java/lang/Exception", ProfileManager.VERSION);
            Pair[] pairArr = new Pair[1];
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "";
            }
            pairArr[0] = TuplesKt.to("msg", localizedMessage);
            C2322351Foc.LIZ("address_change_parse_exception", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.165S] */
    public C2341351GeA(String roomId, String uniqueKey) {
        super(roomId, uniqueKey);
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.i = new InterfaceC20787516Fy() { // from class: X.165S
            @Override // X.InterfaceC20787516Fy
            public final void BJ() {
            }

            @Override // X.InterfaceC20787516Fy
            public final void L8() {
            }

            @Override // X.InterfaceC20787516Fy
            public final void kd() {
            }

            @Override // X.InterfaceC20787516Fy
            public void onImShareDialogEvent(boolean z) {
                C096R.onImShareDialogEvent(this, z);
            }

            @Override // X.InterfaceC20787516Fy
            public final void bK(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // X.InterfaceC20787516Fy
            public final void wn(C1001440c3f event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC20787516Fy
            public void onPoiComboCollectEvent(String str, String str2) {
                C096R.onPoiComboCollectEvent(this, str, str2);
            }

            @Override // X.InterfaceC20787516Fy
            public void onJsEvent(String eventName, JSONObject params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.onJsBroadCastEvent(params);
            }

            @Override // X.InterfaceC20787516Fy
            public void onAwemeVideoEvent(int i, String str, Object obj) {
                C096R.onAwemeVideoEvent(this, i, str, obj);
            }

            @Override // X.InterfaceC20787516Fy
            public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
                C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
            }
        };
    }
}
