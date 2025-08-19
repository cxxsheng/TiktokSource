package X;

import Y.AObjectS137S0300000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS94S0200000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.android.live.revlink.impl.multianchor.feed.wm.FeedMultiWindowManager;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "老的多人预览流数据context")
/* renamed from: X.171B, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171B implements InterfaceC20972316vO, C17AJ, C171M {
    public final C21028117Am a;
    public final FeedMultiWindowManager b;
    public final C172M c;
    public final Function0<Pair<Integer, Integer>> d;
    public final MutableLiveData<String> e;
    public final MutableLiveData<List<IAnchorLinkUser>> f;
    public final MediatorLiveData g;
    public final MutableLiveData h;
    public final MutableLiveData i;
    public C171E j;
    public final HashMap<String, LiveData<?>> k;
    public final Map<String, LiveData<Pair<String, JSONObject>>> l;

    @Override // X.C171M
    public final C20884716hG dd() {
        return null;
    }

    @Override // X.InterfaceC20972316vO
    public final long getChannelID() {
        return 0L;
    }

    @Override // X.C171M
    public final LiveData<Boolean> La() {
        return this.i;
    }

    @Override // X.C171M
    public final LiveData<C20971816vJ> cd() {
        return this.g;
    }

    @Override // X.C171M
    public final HashMap<String, LiveData<?>> hd() {
        return this.k;
    }

    @Override // X.C171M
    public final Map<String, LiveData<Pair<String, JSONObject>>> jd() {
        return this.l;
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<Long> LIZ() {
        return this.a.LJIIL;
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<PlayMode> LIZIZ() {
        return this.a.LJIIJ;
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<String> Tf() {
        return this.a.LJIILLIIL;
    }

    @Override // X.C171M
    public final C20924616nh ed() {
        return C20901916k2.LJIILLIIL();
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<C20965616uJ> ei() {
        return this.a.LJIILJJIL;
    }

    @Override // X.InterfaceC20972316vO
    public final InterfaceC20910516lQ getBattleSettings() {
        return this.a.LJIIIIZZ;
    }

    @Override // X.InterfaceC20972316vO
    public final Map<String, IBattleUserInfo> getBattleUserInfoMap() {
        return this.a.LJIJJ;
    }

    @Override // X.InterfaceC20972316vO
    public final LiveData<Integer> getPkResult() {
        return this.a.LJIILL;
    }

    @Override // X.InterfaceC20972316vO
    public final C20917316mW getSkinConfig() {
        return this.a.LJIJI;
    }

    @Override // X.C171M
    public final MultiEnterRoomTracer id() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null) {
            return interfaceC20901816k1LJIIJ.B0();
        }
        return null;
    }

    @Override // X.InterfaceC20972316vO
    public final String getAnchorId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20972316vO
    public final Map<String, Long> j0() {
        C21026917Aa c21026917Aa;
        C17DL c17dl = this.a.LIZIZ.LJFF;
        if (!(c17dl instanceof C21026917Aa) || (c21026917Aa = (C21026917Aa) c17dl) == null) {
            return null;
        }
        return c21026917Aa.LIZ;
    }

    @Override // X.C171M
    public final void fd(C17MI c17mi) {
        C171E c171e = this.j;
        if (c171e != null) {
            c171e.LIZIZ(c17mi);
        }
    }

    @Override // X.C17AJ
    public final void LIZJ(List<? extends IAnchorLinkUser> list) {
        String string;
        StringBuilder sb = new StringBuilder("onOnlineListRefresh list = ");
        ArrayList arrayList = null;
        if (list != null) {
            string = list.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", wrappedList = ");
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<? extends IAnchorLinkUser> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20972416vP(it.next()));
            }
        }
        sb.append(arrayList);
        C21223317um.LIZLLL("multi_lynx", sb.toString());
        this.f.setValue(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C171M
    public final String gd(String key) {
        MutableLiveData<Long> mutableLiveData;
        Long value;
        String str;
        String string;
        String lynxData;
        Object value2;
        Object value3;
        Object value4;
        Intrinsics.checkNotNullParameter(key, "key");
        Object battleConfigSetting = null;
        if (this.k.containsKey(key)) {
            LiveData<?> liveData = this.k.get(key);
            if (liveData != null) {
                value2 = liveData.getValue();
            } else {
                value2 = null;
            }
            if (value2 instanceof String) {
                LiveData<?> liveData2 = this.k.get(key);
                if (liveData2 != null) {
                    battleConfigSetting = liveData2.getValue();
                }
                Intrinsics.checkNotNull(battleConfigSetting, "null cannot be cast to non-null type kotlin.String");
                return (String) battleConfigSetting;
            }
            LiveData<?> liveData3 = this.k.get(key);
            if (liveData3 != null) {
                value3 = liveData3.getValue();
            } else {
                value3 = null;
            }
            if (value3 instanceof JSONObject) {
                LiveData<?> liveData4 = this.k.get(key);
                if (liveData4 == null || (value4 = liveData4.getValue()) == null || (lynxData = value4.toString()) == null) {
                    return "";
                }
            } else {
                LiveData<?> liveData5 = this.k.get(key);
                if (liveData5 != null) {
                    battleConfigSetting = liveData5.getValue();
                }
                String json = GsonProtectorUtils.toJson(Json.getGson(), battleConfigSetting);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                return json;
            }
        } else {
            long jLongValue = 0;
            if (!Intrinsics.areEqual(key, "channel_id") && !Intrinsics.areEqual(key, "channel_id_str")) {
                if (Intrinsics.areEqual(key, "lynx_data")) {
                    InterfaceC20910516lQ interfaceC20910516lQ = this.a.LJIIIIZZ;
                    if (interfaceC20910516lQ == null || (lynxData = interfaceC20910516lQ.getLynxData()) == null) {
                        return "";
                    }
                } else {
                    if (Intrinsics.areEqual(key, "skin_type")) {
                        C20917316mW c20917316mW = this.a.LJIJI;
                        if (c20917316mW != null && (string = Long.valueOf(c20917316mW.LIZ).toString()) != null) {
                            return string;
                        }
                        return "0";
                    }
                    if (Intrinsics.areEqual(key, "skin_config")) {
                        C20917316mW c20917316mW2 = this.a.LJIJI;
                        if (c20917316mW2 == null) {
                            return "";
                        }
                        String json2 = GsonProtectorUtils.toJson(Json.getGson(), c20917316mW2.LIZIZ);
                        Intrinsics.checkNotNullExpressionValue(json2, "gson.toJson(obj)");
                        return json2;
                    }
                    if (Intrinsics.areEqual(key, "need_last_result")) {
                        MutableLiveData mutableLiveData2 = this.h;
                        if (mutableLiveData2 != null && (str = (String) mutableLiveData2.getValue()) != null) {
                            return str;
                        }
                        return "0";
                    }
                    if (Intrinsics.areEqual(key, "interact_start_time")) {
                        C21028117Am c21028117Am = this.a;
                        if (c21028117Am != null && (mutableLiveData = c21028117Am.LJIILIIL) != null && (value = mutableLiveData.getValue()) != null) {
                            jLongValue = value.longValue();
                        }
                        return String.valueOf(jLongValue);
                    }
                    if (Intrinsics.areEqual(key, "user_infos")) {
                        String json3 = GsonProtectorUtils.toJson(Json.getGson(), this.a.LJIJJ);
                        Intrinsics.checkNotNullExpressionValue(json3, "gson.toJson(obj)");
                        return json3;
                    }
                    if (!Intrinsics.areEqual(key, "battle_config_setting")) {
                        return "";
                    }
                    InterfaceC20910516lQ interfaceC20910516lQ2 = this.a.LJIIIIZZ;
                    if (interfaceC20910516lQ2 != null) {
                        battleConfigSetting = interfaceC20910516lQ2.getBattleConfigSetting();
                    }
                    String json4 = GsonProtectorUtils.toJson(Json.getGson(), battleConfigSetting);
                    Intrinsics.checkNotNullExpressionValue(json4, "gson.toJson(obj)");
                    return json4;
                }
            } else {
                return String.valueOf(0L);
            }
        }
        return lynxData;
    }

    public C171B(C21028117Am bridge, FeedMultiWindowManager windowManager, C172M c172m, FeedMultiWindowManager dynamicWindowManager, Function0 getPlayerWH) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(dynamicWindowManager, "dynamicWindowManager");
        Intrinsics.checkNotNullParameter(getPlayerWH, "getPlayerWH");
        this.a = bridge;
        this.b = windowManager;
        this.c = c172m;
        this.d = getPlayerWH;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData("0");
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        MutableLiveData<List<IAnchorLinkUser>> mutableLiveData3 = new MutableLiveData<>();
        this.f = mutableLiveData3;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(windowManager.e, new C1883020yzZ(new AObjectS332S0100000_43(mediatorLiveData, 464)));
        this.g = mediatorLiveData;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        MutableLiveData mutableLiveData6 = new MutableLiveData();
        MutableLiveData mutableLiveData7 = new MutableLiveData();
        MutableLiveData mutableLiveData8 = new MutableLiveData("0");
        this.h = mutableLiveData8;
        MutableLiveData mutableLiveData9 = new MutableLiveData();
        MutableLiveData mutableLiveData10 = new MutableLiveData();
        this.i = mutableLiveData10;
        HashMap<String, LiveData<?>> map = new HashMap<>();
        MutableLiveData<Integer> mutableLiveData11 = bridge.LJIIIZ;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        mediatorLiveData2.addSource(mutableLiveData11, new AObjectS94S0200000_43((Object) mediatorLiveData2, (MediatorLiveData<Integer>) this, (InterfaceC20901816k1) 7));
        map.put("pk_status", mediatorLiveData2);
        map.put("remain_time", bridge.LJIIL);
        map.put("pk_score", bridge.LJIILJJIL);
        map.put("pk_result", bridge.LJIILL);
        map.put("team_task", bridge.LJIILLIIL);
        map.put("clean_screen", mutableLiveData);
        map.put("sei_data", mutableLiveData2);
        map.put("survival_remain_time", new MutableLiveData());
        map.put("survival_stage_index", new MutableLiveData());
        map.put("interact_start_time", bridge.LJIILIIL);
        map.put("change_screen", mutableLiveData10);
        map.put("link_anchor_info", mutableLiveData3);
        map.put("link_record_time", bridge.LJIIJJI);
        map.put("need_last_result", mutableLiveData8);
        map.put("left_mvp", mutableLiveData4);
        map.put("right_mvp", mutableLiveData5);
        map.put("pk_prop_card_info", mutableLiveData6);
        map.put("pk_guest_info", mutableLiveData7);
        MutableLiveData<Integer> mutableLiveData12 = bridge.LJIIIZ;
        Intrinsics.checkNotNullParameter(mutableLiveData12, "<this>");
        MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
        mediatorLiveData3.addSource(mutableLiveData12, new AObjectS137S0300000_43(compositeDisposable, mediatorLiveData3, this, 1));
        map.put("play_status", mediatorLiveData3);
        map.put("link_anchor_list", mutableLiveData3);
        map.put("pk_audience_count", mutableLiveData9);
        this.k = map;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C20972216vN.LIZIZ((LiveData) entry.getValue(), (String) entry.getKey(), FormatType.OLD));
        }
        this.l = linkedHashMap;
    }
}
