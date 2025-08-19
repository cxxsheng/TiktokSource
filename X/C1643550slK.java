package X;

import android.text.TextUtils;
import androidx.collection.RenamedLongSparseArray;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0slK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643550slK implements C07VH {
    public final InterfaceC1642330sjM a;
    public final C1643460slB b;
    public final int c;
    public final ConcurrentHashMap<Integer, RenamedLongSparseArray<C1643590slO>> d;
    public final RenamedLongSparseArray<Integer> e;
    public long f;
    public long g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3531m;
    public String n;
    public final List<IGiftSortStrategy> o;
    public final Set<Long> p;
    public final List<Integer> q;
    public JSONObject r;

    @Override // X.C07VH
    public final void onStart() {
        if (!this.b.LIZIZ()) {
            return;
        }
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).eh0(new InterfaceC912090ZjY() { // from class: X.0slL
            @Override // X.InterfaceC912090ZjY
            public final JSONObject onMessage(String methodName, JSONObject jSONObject) throws JSONException {
                long availableDiamonds;
                InterfaceC21148917im interfaceC21148917imRechargeCenter;
                String strOptString;
                String string;
                String strOptString2;
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                C1643550slK c1643550slK = this.LIZ;
                if (c1643550slK.b.LIZIZ() && jSONObject != null) {
                    int iOptInt = jSONObject.optInt("result_type");
                    int i = 0;
                    if (iOptInt != 0) {
                        if (iOptInt != 1) {
                            if (iOptInt == 2) {
                                if (C946800adX.LIZIZ() - GiftListRepo.LIZJ < c1643550slK.b.LIZJ()) {
                                    i = 1;
                                }
                                if (i == 0) {
                                    jSONObject.optJSONObject("features");
                                    ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).syncGiftList(11);
                                    return null;
                                }
                                return null;
                            }
                            return null;
                        }
                        c1643550slK.r = jSONObject;
                        c1643550slK.h = jSONObject.optString(Scene.SCENE_SERVICE);
                        c1643550slK.i = jSONObject.optString("scene_extra");
                        jSONObject.optString("client_feature");
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("gift_list_change_rule");
                        c1643550slK.j = jSONObject.optString("strategy_info");
                        c1643550slK.k = jSONObject.optString("room_live_scene");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_track");
                        String str = "";
                        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("slice_id")) == null) {
                            strOptString = "";
                        }
                        c1643550slK.l = strOptString;
                        if (jSONArrayOptJSONArray == null || (string = jSONArrayOptJSONArray.toString()) == null) {
                            string = "";
                        }
                        c1643550slK.f3531m = string;
                        if (jSONObjectOptJSONObject != null && (strOptString2 = jSONObjectOptJSONObject.optString("sticker_content")) != null) {
                            str = strOptString2;
                        }
                        c1643550slK.n = str;
                        c1643550slK.e.clear();
                        c1643550slK.p.clear();
                        c1643550slK.f = System.currentTimeMillis();
                        Intrinsics.checkNotNull(jSONArrayOptJSONArray);
                        int length = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                            long jOptLong = jSONObject2.optLong("gift_id");
                            c1643550slK.e.append(jOptLong, Integer.valueOf(jSONObject2.optInt("index")));
                            c1643550slK.p.add(Long.valueOf(jOptLong));
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("receiver_type");
                        ((ArrayList) c1643550slK.q).clear();
                        if (jSONArrayOptJSONArray2 == null) {
                            return null;
                        }
                        int length2 = jSONArrayOptJSONArray2.length();
                        while (i < length2) {
                            try {
                                Result.m1866constructorimpl(Boolean.valueOf(((ArrayList) c1643550slK.q).add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArrayOptJSONArray2, i)))));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.sco.se.gif4", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            i++;
                        }
                        return null;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).setFeatureParams(jSONObject4);
                    jSONObject3.put("context_features", jSONObject4);
                    jSONObject3.put("level", C1649330sue.LJIL());
                    jSONObject3.put("room_id", c1643550slK.a.k6().getRoomId());
                    IRechargeService iRechargeService = (IRechargeService) ServiceManager.getService(IRechargeService.class);
                    if (iRechargeService != null && (interfaceC21148917imRechargeCenter = iRechargeService.rechargeCenter()) != null) {
                        availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
                    } else {
                        availableDiamonds = 0;
                    }
                    jSONObject3.put("available", availableDiamonds);
                    JSONObject jSONObject5 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    Iterator<Map.Entry<Integer, RenamedLongSparseArray<C1643590slO>>> it = c1643550slK.d.entrySet().iterator();
                    while (it.hasNext()) {
                        RenamedLongSparseArray<C1643590slO> value = it.next().getValue();
                        int size = value.size();
                        if (size > 0) {
                            for (int i3 = 0; i3 < size; i3++) {
                                C1643590slO c1643590slOValueAt = value.valueAt(i3);
                                if (c1643590slOValueAt != null && c1643550slK.g == c1643590slOValueAt.LJ) {
                                    JSONObject jSONObject6 = new JSONObject();
                                    jSONObject6.put("id", c1643590slOValueAt.LIZ);
                                    jSONObject6.put("price", c1643590slOValueAt.LIZIZ);
                                    jSONObject6.put("index", c1643590slOValueAt.LIZJ);
                                    jSONObject6.put("force_insert", c1643590slOValueAt.LIZLLL);
                                    jSONObject6.put("sort_extra", c1643590slOValueAt.LJFF);
                                    jSONObject6.put("page_type", c1643590slOValueAt.LJI);
                                    jSONArray.put(jSONObject6);
                                }
                            }
                        }
                    }
                    jSONObject5.put("gift_list_scores", jSONArray);
                    jSONObject3.put("strategy_context", jSONObject5);
                    return jSONObject3;
                }
                return null;
            }
        });
    }

    @Override // X.C07VH
    public final void onStop() {
        if (!this.b.LIZIZ()) {
            return;
        }
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).removeGiftAsyncSortCallback();
    }

    public final String LIZJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<IGiftSortStrategy> list = this.o;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<IGiftSortStrategy> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getScene());
        }
        linkedHashSet.addAll(arrayList);
        String str = this.h;
        if (str != null) {
            linkedHashSet.add(str);
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SERVER, linkedHashSet);
    }

    public final String LIZIZ(long j) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (IGiftSortStrategy iGiftSortStrategy : this.o) {
            if (iGiftSortStrategy.getEffectedGiftIds().contains(Long.valueOf(j))) {
                linkedHashSet.add(iGiftSortStrategy.getScene());
            }
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SERVER, linkedHashSet);
    }

    public final boolean LIZLLL(long j) {
        Iterator<IGiftSortStrategy> it = this.o.iterator();
        while (it.hasNext()) {
            if (it.next().getEffectedGiftIds().contains(Long.valueOf(j))) {
                return true;
            }
        }
        return false;
    }

    public C1643550slK(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        C1643460slB c1643460slB = (C1643460slB) C1646440spz.LJJLI.getValue(null, C1646440spz.LIZ[57]);
        this.b = c1643460slB;
        this.c = c1643460slB.LIZ();
        this.d = new ConcurrentHashMap<>();
        this.e = new RenamedLongSparseArray<>(10);
        this.n = "";
        this.o = new ArrayList();
        this.p = new LinkedHashSet();
        this.q = new ArrayList();
    }

    public final void LJFF(List<? extends IGiftSortStrategy> giftSortStrategyList) {
        Intrinsics.checkNotNullParameter(giftSortStrategyList, "giftSortStrategyList");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("version", 2);
            jSONObject.putOpt("room_id", Long.valueOf(this.a.k6().getRoomId()));
            jSONObject.putOpt("gift_sort_strategy", new JSONArray(GsonProtectorUtils.toJson(GsonHelper.get(), giftSortStrategyList)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.sco.se.gif4", "trigiassor", "org/json/JSONException", ProfileManager.VERSION);
        }
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).triggerGiftAsyncSort(jSONObject);
    }

    public final String LIZ(int i, long j) {
        C1643590slO c1643590slO;
        RenamedLongSparseArray<C1643590slO> renamedLongSparseArray = this.d.get(Integer.valueOf(i));
        if (renamedLongSparseArray != null && (c1643590slO = renamedLongSparseArray.get(j)) != null) {
            return c1643590slO.LJFF;
        }
        return null;
    }
}
