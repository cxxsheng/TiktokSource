package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS94S0200000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.android.live.revlink.impl.multianchor.feed.wm.FeedMultiWindowManager;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleSkinConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.171C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171C implements C17AJ, C171M {
    public final C21028117Am a;
    public final FeedMultiWindowManager b;
    public final C172M c;
    public final Function0<Pair<Integer, Integer>> d;
    public final CompositeDisposable e;
    public final MutableLiveData<String> f;
    public final MutableLiveData<JSONObject> g;
    public final MutableLiveData<List<IAnchorLinkUser>> h;
    public C171E i;
    public final MediatorLiveData j;
    public final MutableLiveData k;
    public final HashMap<String, LiveData<?>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, LiveData<Pair<String, JSONObject>>> f4347m;

    @Override // X.C171M
    public final C20884716hG dd() {
        return null;
    }

    @Override // X.C171M
    public final String gd(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return "";
    }

    @Override // X.C171M
    public final LiveData<Boolean> La() {
        return this.k;
    }

    @Override // X.C171M
    public final LiveData<C20971816vJ> cd() {
        return this.j;
    }

    @Override // X.C171M
    public final HashMap<String, LiveData<?>> hd() {
        return this.l;
    }

    @Override // X.C171M
    public final Map<String, LiveData<Pair<String, JSONObject>>> jd() {
        return this.f4347m;
    }

    @Override // X.C171M
    public final C20924616nh ed() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null) {
            return interfaceC20901816k1LJIIJ.A();
        }
        return null;
    }

    @Override // X.C171M
    public final MultiEnterRoomTracer id() {
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null) {
            return interfaceC20901816k1LJIIJ.B0();
        }
        return null;
    }

    @Override // X.C171M
    public final void fd(C17MI c17mi) {
        C171E c171e = this.i;
        if (c171e != null) {
            c171e.LIZIZ(c17mi);
        }
    }

    @Override // X.C17AJ
    public final void LIZJ(List<? extends IAnchorLinkUser> list) {
        String string;
        AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
        anonymousClass1702.getClass();
        if (((Boolean) AnonymousClass1702.LJIIIZ.getValue(anonymousClass1702, AnonymousClass1702.LIZIZ[7])).booleanValue() && (list == null || list.isEmpty())) {
            return;
        }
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
        this.h.setValue(list);
    }

    public final JSONObject LIZ(int i) throws JSONException {
        JSONObject jSONObjectLIZJ;
        JSONObject jSONObjectLIZJ2;
        Long lValueOf;
        JSONObject jSONObjectLIZJ3;
        Long value;
        List<InterfaceC20899116ja> listEmptyList;
        JSONObject jSONObjectLIZJ4;
        MutableLiveData<String> mutableLiveData;
        IBreakthroughInfo iBreakthroughInfoLIZ;
        C21026917Aa c21026917Aa;
        Map<String, Long> map;
        MutableLiveData<Long> mutableLiveData2;
        C20917316mW c20917316mW;
        IBattleSkinConfig iBattleSkinConfig;
        C20917316mW c20917316mW2;
        Map<String, ? extends IBattleUserInfo> map2;
        InterfaceC20910516lQ interfaceC20910516lQ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", i);
        C21028117Am c21028117Am = this.a;
        String value2 = null;
        if (c21028117Am != null && (interfaceC20910516lQ = c21028117Am.LJIIIIZZ) != null) {
            jSONObjectLIZJ = C20972216vN.LIZJ(interfaceC20910516lQ);
        } else {
            jSONObjectLIZJ = null;
        }
        jSONObject.put("battle_settings", jSONObjectLIZJ);
        C21028117Am c21028117Am2 = this.a;
        if (c21028117Am2 != null && (map2 = c21028117Am2.LJIJJ) != null) {
            jSONObjectLIZJ2 = C20972216vN.LIZJ(map2);
        } else {
            jSONObjectLIZJ2 = null;
        }
        jSONObject.put("play_anchor_list", jSONObjectLIZJ2);
        C21028117Am c21028117Am3 = this.a;
        if (c21028117Am3 != null && (c20917316mW2 = c21028117Am3.LJIJI) != null) {
            lValueOf = Long.valueOf(c20917316mW2.LIZ);
        } else {
            lValueOf = null;
        }
        jSONObject.put("skin_type", lValueOf);
        C21028117Am c21028117Am4 = this.a;
        if (c21028117Am4 != null && (c20917316mW = c21028117Am4.LJIJI) != null && (iBattleSkinConfig = c20917316mW.LIZIZ) != null) {
            jSONObjectLIZJ3 = C20972216vN.LIZJ(iBattleSkinConfig);
        } else {
            jSONObjectLIZJ3 = null;
        }
        jSONObject.put("skin_config", jSONObjectLIZJ3);
        C21028117Am c21028117Am5 = this.a;
        if (c21028117Am5 != null && (mutableLiveData2 = c21028117Am5.LJIIL) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        jSONObject.put("remain_time", value);
        jSONObject.put("result", this.a.LJIILL.getValue());
        C17DL c17dl = this.a.LIZIZ.LJFF;
        if ((c17dl instanceof C21026917Aa) && (c21026917Aa = (C21026917Aa) c17dl) != null && (map = c21026917Aa.LIZ) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                linkedHashMap.put(((Map.Entry) it.next()).getKey(), Integer.valueOf(((int) ((Number) r0.getValue()).longValue()) - 1));
            }
            jSONObject.put("team_info", new JSONObject(linkedHashMap));
        }
        JSONObject jSONObject2 = new JSONObject();
        C20965616uJ value3 = this.a.LJIILJJIL.getValue();
        if (value3 == null || (listEmptyList = value3.LIZIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator<T> it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            String json = GsonProtectorUtils.toJson(Json.getGson(), it2.next());
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
            arrayList.add(new JSONObject(json));
        }
        jSONObject2.put("battle_scores", JSONObject.wrap(arrayList));
        C20965616uJ value4 = this.a.LJIILJJIL.getValue();
        if (value4 != null && (iBreakthroughInfoLIZ = value4.LIZ()) != null) {
            jSONObjectLIZJ4 = C20972216vN.LIZJ(iBreakthroughInfoLIZ);
        } else {
            jSONObjectLIZJ4 = null;
        }
        jSONObject2.put("pve_data", jSONObjectLIZJ4);
        jSONObject.put("play_scores", jSONObject2);
        C21028117Am c21028117Am6 = this.a;
        if (c21028117Am6 != null && (mutableLiveData = c21028117Am6.LJIILLIIL) != null) {
            value2 = mutableLiveData.getValue();
        }
        jSONObject.put("team_task", value2);
        jSONObject.put("channel_id", this.f.getValue());
        return jSONObject;
    }

    public final JSONObject LIZIZ(C171D c171d) throws JSONException {
        int iLJFF;
        int iLIZ;
        String strLIZIZ;
        Integer numValueOf;
        Integer numValueOf2;
        List<RevSeiRegion> listLIZLLL;
        String json;
        C21041717Fs c21041717FsLJ;
        C21041717Fs c21041717FsLJ2;
        C21041717Fs c21041717FsLJ3;
        C21041717Fs c21041717FsLJ4;
        JSONObject jSONObject = new JSONObject();
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        String str = c171d.LIZJ;
        if (str == null) {
            str = "";
        }
        boolean z = false;
        RevSeiFrame revSeiFrameLIZ = C284150AyA.LIZ(str, false, 6);
        List<C20971516vG> value = this.b.e.getValue();
        if (value != null) {
            iLJFF = C20971416vF.LJFF(value);
        } else {
            iLJFF = 0;
        }
        if (value != null) {
            iLIZ = C20971416vF.LIZ(value);
        } else {
            iLIZ = 0;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("screen_width", C1621630sBy.LJJI());
        jSONObject2.put("screen_height", C1621630sBy.LJIL());
        jSONObject2.put("container_width", iLJFF);
        jSONObject2.put("container_height", iLIZ);
        jSONObject2.put("player_width", this.d.invoke().getFirst().intValue());
        jSONObject2.put("player_height", this.d.invoke().getSecond().intValue());
        jSONObject.put("extra_info", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(MicroConstants.Key.VERSION, revSeiFrameLIZ.LJIIL());
        JSONObject jSONObject4 = new JSONObject();
        C21042017Fv c21042017Fv = c171d.LIZIZ;
        if (c21042017Fv == null || (c21041717FsLJ4 = c21042017Fv.LJ()) == null || (strLIZIZ = c21041717FsLJ4.LIZIZ()) == null) {
            strLIZIZ = "0";
        }
        jSONObject4.put("focus_id", strLIZIZ);
        C21042017Fv c21042017Fv2 = c171d.LIZIZ;
        if (c21042017Fv2 != null && (c21041717FsLJ3 = c21042017Fv2.LJ()) != null) {
            numValueOf = Integer.valueOf(c21041717FsLJ3.LIZJ());
        } else {
            numValueOf = null;
        }
        jSONObject4.put("layout_type", numValueOf);
        C21042017Fv c21042017Fv3 = c171d.LIZIZ;
        if (c21042017Fv3 != null && (c21041717FsLJ2 = c21042017Fv3.LJ()) != null) {
            numValueOf2 = Integer.valueOf(c21041717FsLJ2.LIZLLL());
        } else {
            numValueOf2 = null;
        }
        jSONObject4.put("owner_index", numValueOf2);
        C21042017Fv c21042017Fv4 = c171d.LIZIZ;
        if (c21042017Fv4 != null && (c21041717FsLJ = c21042017Fv4.LJ()) != null && c21041717FsLJ.LIZJ() == C212670184j.LJ.LIZIZ) {
            z = true;
        }
        if (z) {
            jSONObject4.put("is_horizontal", 1);
        }
        jSONObject3.put("anchor_interact_info", jSONObject4);
        JSONArray jSONArray = new JSONArray();
        C21042017Fv c21042017Fv5 = c171d.LIZIZ;
        if (c21042017Fv5 != null && (listLIZLLL = c21042017Fv5.LIZLLL()) != null) {
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                try {
                    json = Json.getGson().toJson(it.next());
                    Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.dy.con5.rev26", "saf9strob", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse object failed ");
                    sb.append(e);
                    C21223317um.LIZJ(4, "RevNewDynamicFeedDataContext", StringBuilderCache.release(sb), null);
                    json = "";
                }
                jSONArray.put(new JSONObject(json));
            }
        }
        jSONObject3.put("grids", jSONArray);
        jSONObject3.put("channel_id", c171d.LIZ());
        jSONObject.put("app_data", jSONObject3);
        jSONObject.put("meta_sei", c171d.LIZJ);
        return jSONObject;
    }

    public C171C(C21028117Am bridge, FeedMultiWindowManager windowManager, C172M c172m, FeedMultiWindowManager dynamicWindowManager, Function0 getPlayerWH) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(dynamicWindowManager, "dynamicWindowManager");
        Intrinsics.checkNotNullParameter(getPlayerWH, "getPlayerWH");
        this.a = bridge;
        this.b = windowManager;
        this.c = c172m;
        this.d = getPlayerWH;
        this.e = new CompositeDisposable();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        MutableLiveData<JSONObject> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        MutableLiveData<List<IAnchorLinkUser>> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(windowManager.e, new C21042517Ga(new AObjectS332S0100000_43(mediatorLiveData, 453)));
        this.j = mediatorLiveData;
        this.k = new MutableLiveData();
        HashMap<String, LiveData<?>> map = new HashMap<>();
        map.put("channel_id", mutableLiveData);
        map.put("sei", mutableLiveData2);
        map.put("team_task", bridge.LJIILLIIL);
        map.put("interact_timer_count", bridge.LJIIZILJ);
        map.put("interact_start_time", bridge.LJIILIIL);
        MutableLiveData<Long> mutableLiveData4 = bridge.LJIIL;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        mediatorLiveData2.addSource(mutableLiveData4, new AObjectS94S0200000_43(mediatorLiveData2, (MediatorLiveData<JSONObject>) this, (C171C) 3));
        map.put("play_remain_time", mediatorLiveData2);
        MutableLiveData<Integer> mutableLiveData5 = bridge.LJIIIZ;
        MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
        mediatorLiveData3.addSource(mutableLiveData5, new AObjectS94S0200000_43(mediatorLiveData3, (MediatorLiveData<JSONObject>) this, (C171C) 4));
        map.put("play_status", mediatorLiveData3);
        MediatorLiveData mediatorLiveData4 = new MediatorLiveData();
        mediatorLiveData4.addSource(mutableLiveData3, new AObjectS94S0200000_43(mediatorLiveData4, (MediatorLiveData<JSONObject>) this, (C171C) 6));
        map.put("link_anchor_list", mediatorLiveData4);
        this.l = map;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C20972216vN.LIZIZ((LiveData) entry.getValue(), (String) entry.getKey(), FormatType.NEW));
        }
        this.f4347m = linkedHashMap;
    }
}
