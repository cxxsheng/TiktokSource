package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.impl.xiaoyi_suggestion.SmartXiaoyiCardRankConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.135B, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135B extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int k = 0;
    public boolean e;
    public SmartXiaoyiCardRankConfig f;
    public boolean g;
    public C135F h;
    public boolean i;
    public int j;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return null;
    }

    public C135B() {
        super("smart_xiaoyi_card_rank_service");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        if (this.f != null) {
            return !r0.getDisable();
        }
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        Map<Integer, Float> map;
        System.currentTimeMillis();
        SmartOutputData smartOutputData = new SmartOutputData(0);
        try {
            Pair[] pairArr = new Pair[3];
            C135C c135c = C135H.LIZ;
            if (!Intrinsics.areEqual(c135c.LJIIIIZZ, GeckoXAdapter.INVALID_BUCKET_ID)) {
                map = c135c.LJIIJJI;
            } else {
                map = c135c.LJIIJ;
            }
            pairArr[0] = TuplesKt.to("click_time_list", map);
            c135c.getClass();
            boolean z = C20011013Bh.LIZ;
            pairArr[1] = TuplesKt.to("app_start_time_list", c135c.LJIIL);
            pairArr[2] = TuplesKt.to("click_activate_type", c135c.LIZ());
            smartOutputData.LIZLLL = MapsKt__MapsKt.mutableMapOf(pairArr);
            return smartOutputData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.xia3.sma78", "rusy", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) throws JSONException {
        List<? extends List<? extends Pair<String, ? extends Object>>> listListOf;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        float f;
        int iIntValue4;
        int iIntValue5;
        float fMin;
        int iIntValue6;
        int iIntValue7;
        float fMin2;
        int iIntValue8;
        int iIntValue9;
        int i;
        int iIntValue10;
        int iIntValue11;
        int iIntValue12;
        int iIntValue13;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "play_first_frame")) {
            int i2 = this.j;
            if (i2 >= 2) {
                boolean z = C20011013Bh.LIZ;
                if (!this.i && C135E.LIZIZ()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AnonymousClass1359.LIZIZ();
                    C135C c135c = C135H.LIZ;
                    String lastShowStrInfo = C199926134f.LJI("xiaoyi_show_info_store_key", "");
                    c135c.getClass();
                    Intrinsics.checkNotNullParameter(lastShowStrInfo, "lastShowStrInfo");
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("3", 0), TuplesKt.to("4", 0), TuplesKt.to("6", 0));
                    String strLJFF = C199926134f.LJFF("xiaoyi_card_show_count_map");
                    Map map = mapMutableMapOf;
                    if (!Intrinsics.areEqual(strLJFF, "")) {
                        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJFF, new TypeToken<Map<String, Integer>>() { // from class: X.01oC
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        map = (Map) objFromJson;
                    }
                    Map<Integer, Integer> linkedHashMap = new LinkedHashMap<>();
                    String strLJFF2 = C199926134f.LJFF("xiaoyi_card_show_time_count_map_v1");
                    if (!Intrinsics.areEqual(strLJFF2, "")) {
                        Object objFromJson2 = GsonProtectorUtils.fromJson(new Gson(), strLJFF2, new TypeToken<Map<Integer, Integer>>() { // from class: X.08Ay
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                        linkedHashMap = (Map) objFromJson2;
                    }
                    if (!Intrinsics.areEqual(lastShowStrInfo, "")) {
                        Object objFromJson3 = GsonProtectorUtils.fromJson(new Gson(), lastShowStrInfo, new TypeToken<List<Pair<? extends Long, ? extends String>>>() { // from class: X.01Ri
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                        for (Pair pair : (List) objFromJson3) {
                            long jLongValue = ((Number) pair.getFirst()).longValue();
                            Object second = pair.getSecond();
                            int iLIZJ = C135C.LIZJ(jLongValue);
                            if (map.containsKey(second)) {
                                Integer num = (Integer) map.get(second);
                                if (num != null) {
                                    iIntValue13 = num.intValue();
                                } else {
                                    iIntValue13 = 0;
                                }
                                map.put(second, Integer.valueOf(iIntValue13 + 1));
                            }
                            if (iLIZJ >= 8 && iLIZJ < 24) {
                                if (iLIZJ == 23) {
                                    linkedHashMap.put(Integer.valueOf(iLIZJ), 0);
                                }
                                int i3 = iLIZJ - 1;
                                Integer numValueOf = Integer.valueOf(i3);
                                Integer num2 = linkedHashMap.get(Integer.valueOf(i3));
                                if (num2 != null) {
                                    iIntValue12 = num2.intValue();
                                } else {
                                    iIntValue12 = 0;
                                }
                                linkedHashMap.put(numValueOf, Integer.valueOf(iIntValue12 + 1));
                            }
                        }
                        String json = GsonProtectorUtils.toJson(new Gson(), map);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        C199926134f.LJIILIIL("xiaoyi_card_show_count_map", json);
                        String json2 = GsonProtectorUtils.toJson(new Gson(), linkedHashMap);
                        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                        C199926134f.LJIILIIL("xiaoyi_card_show_time_count_map_v1", json2);
                        boolean z2 = C20011013Bh.LIZ;
                    }
                    c135c.LIZ = map;
                    c135c.LIZIZ = linkedHashMap;
                    ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
                    AnonymousClass1359.LIZJ = C199926134f.LJI("xiaoyi_click_info_store_key", "");
                    AnonymousClass1359.LJII = 0L;
                    String lastClickStrInfo = AnonymousClass1359.LIZJ;
                    Intrinsics.checkNotNullParameter(lastClickStrInfo, "lastClickStrInfo");
                    String strLJI = C199926134f.LJI("xiaoyi_card_click_count_map", "");
                    Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("3", 0), TuplesKt.to("4", 0), TuplesKt.to("6", 0));
                    if (!Intrinsics.areEqual(strLJI, "")) {
                        Object objFromJson4 = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<Map<String, Integer>>() { // from class: X.01oB
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson4, "fromJson(...)");
                        mapMutableMapOf2 = (Map) objFromJson4;
                    }
                    Map<Integer, Integer> linkedHashMap2 = new LinkedHashMap<>();
                    String strLJFF3 = C199926134f.LJFF("xiaoyi_card_click_time_count_map_v1");
                    if (!Intrinsics.areEqual(strLJFF3, "")) {
                        Object objFromJson5 = GsonProtectorUtils.fromJson(new Gson(), strLJFF3, new TypeToken<Map<Integer, Integer>>() { // from class: X.08Aw
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson5, "fromJson(...)");
                        linkedHashMap2 = (Map) objFromJson5;
                    }
                    if (!Intrinsics.areEqual(lastClickStrInfo, "")) {
                        Object objFromJson6 = GsonProtectorUtils.fromJson(new Gson(), lastClickStrInfo, new TypeToken<List<Pair<? extends Long, ? extends String>>>() { // from class: X.01Rh
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson6, "fromJson(...)");
                        List list = (List) objFromJson6;
                        int iLIZJ2 = C135C.LIZJ(((Number) ((Pair) CollectionsKt___CollectionsKt.first(list)).getFirst()).longValue());
                        Object second2 = ((Pair) CollectionsKt___CollectionsKt.first(list)).getSecond();
                        if (mapMutableMapOf2.containsKey(second2)) {
                            Integer num3 = (Integer) mapMutableMapOf2.get(second2);
                            if (num3 != null) {
                                iIntValue11 = num3.intValue();
                            } else {
                                iIntValue11 = 0;
                            }
                            i = 1;
                            mapMutableMapOf2.put(second2, Integer.valueOf(iIntValue11 + 1));
                        } else {
                            i = 1;
                        }
                        if (iLIZJ2 == 23) {
                            linkedHashMap2.put(Integer.valueOf(iLIZJ2), 0);
                        }
                        int i4 = iLIZJ2 - i;
                        Integer numValueOf2 = Integer.valueOf(i4);
                        Integer num4 = linkedHashMap2.get(Integer.valueOf(i4));
                        if (num4 != null) {
                            iIntValue10 = num4.intValue();
                        } else {
                            iIntValue10 = 0;
                        }
                        linkedHashMap2.put(numValueOf2, Integer.valueOf(iIntValue10 + 1));
                        String json3 = GsonProtectorUtils.toJson(new Gson(), mapMutableMapOf2);
                        Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
                        C199926134f.LJIILIIL("xiaoyi_card_click_count_map", json3);
                        String json4 = GsonProtectorUtils.toJson(new Gson(), linkedHashMap2);
                        Intrinsics.checkNotNullExpressionValue(json4, "toJson(...)");
                        C199926134f.LJIILIIL("xiaoyi_card_click_time_count_map_v1", json4);
                    }
                    c135c.LIZJ = mapMutableMapOf2;
                    c135c.LIZLLL = linkedHashMap2;
                    int iLIZJ3 = C135C.LIZJ(jCurrentTimeMillis);
                    int i5 = -1;
                    if (iLIZJ3 >= 8 && iLIZJ3 < 24) {
                        Iterator<String> it = c135c.LJIILIIL.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        int i6 = 0;
                        int i7 = -1;
                        String str = GeckoXAdapter.INVALID_BUCKET_ID;
                        while (it.hasNext()) {
                            String next = it.next();
                            Integer num5 = c135c.LIZJ.get(next);
                            if (num5 != null) {
                                iIntValue9 = num5.intValue();
                            } else {
                                iIntValue9 = 0;
                            }
                            if (i7 < iIntValue9) {
                                str = next;
                                i7 = iIntValue9;
                            }
                            i6 += iIntValue9;
                            ((ArrayList) c135c.LJFF).add(Integer.valueOf(iIntValue9));
                            boolean z3 = C20011013Bh.LIZ;
                        }
                        float fMin3 = 1.0f;
                        if (i7 != 0 && i7 != -1 && i6 != 0) {
                            fMin3 = Math.min(i7 / i6, 1.0f);
                        } else {
                            str = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        boolean z4 = C20011013Bh.LIZ;
                        int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(c135c.LIZLLL.values());
                        String strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                        for (Integer num6 : c135c.LIZLLL.keySet()) {
                            Intrinsics.checkNotNullExpressionValue(num6, "next(...)");
                            int iIntValue14 = num6.intValue();
                            if (iIntValue14 < 24 && iIntValue14 >= 8) {
                                Integer num7 = c135c.LIZLLL.get(Integer.valueOf(iIntValue14));
                                if (num7 != null) {
                                    iIntValue8 = num7.intValue();
                                } else {
                                    iIntValue8 = 0;
                                }
                                ((ArrayList) c135c.LJFF).add(Integer.valueOf(iIntValue8));
                                if (iSumOfInt != 0) {
                                    c135c.LJIIJ.put(Integer.valueOf(iIntValue14), Float.valueOf(iIntValue8 / iSumOfInt));
                                } else {
                                    c135c.LJIIJ.put(Integer.valueOf(iIntValue14), Float.valueOf(0.0f));
                                }
                                if (i5 < iIntValue8) {
                                    strValueOf = String.valueOf(iIntValue14);
                                    i5 = iIntValue8;
                                }
                            }
                        }
                        if (i5 != 0 && i5 != -1 && iSumOfInt != 0) {
                            f = i5 / iSumOfInt;
                        } else {
                            f = 0.0f;
                            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        boolean z5 = C20011013Bh.LIZ;
                        c135c.LJ = str;
                        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(str, Float.valueOf(fMin3)), new Pair(strValueOf, Float.valueOf(f))});
                        Iterator<String> it2 = c135c.LJIILIIL.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        float f2 = -1.0f;
                        float f3 = -1.0f;
                        String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        while (it2.hasNext()) {
                            String next2 = it2.next();
                            Integer num8 = c135c.LIZ.get(next2);
                            if (num8 != null) {
                                iIntValue6 = num8.intValue();
                            } else {
                                iIntValue6 = 0;
                            }
                            Integer num9 = c135c.LIZJ.get(next2);
                            if (num9 != null) {
                                iIntValue7 = num9.intValue();
                            } else {
                                iIntValue7 = 0;
                            }
                            if (iIntValue6 != 0 && iIntValue7 != 0) {
                                fMin2 = Math.min(iIntValue7 / iIntValue6, 1.0f);
                            } else {
                                fMin2 = 0.0f;
                            }
                            ((ArrayList) c135c.LJI).add(Float.valueOf(fMin2));
                            if (f3 < fMin2) {
                                str2 = next2;
                                f3 = fMin2;
                            }
                            boolean z6 = C20011013Bh.LIZ;
                        }
                        if (f3 == 0.0f || f3 == -1.0f) {
                            str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        boolean z7 = C20011013Bh.LIZ;
                        String strValueOf2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        for (Integer num10 : c135c.LIZLLL.keySet()) {
                            Intrinsics.checkNotNullExpressionValue(num10, "next(...)");
                            int iIntValue15 = num10.intValue();
                            if (iIntValue15 < 24 && iIntValue15 >= 8) {
                                Integer num11 = c135c.LIZIZ.get(Integer.valueOf(iIntValue15));
                                if (num11 != null) {
                                    iIntValue4 = num11.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                Integer num12 = c135c.LIZLLL.get(Integer.valueOf(iIntValue15));
                                if (num12 != null) {
                                    iIntValue5 = num12.intValue();
                                } else {
                                    iIntValue5 = 0;
                                }
                                if (iIntValue4 != 0 && iIntValue5 != 0) {
                                    fMin = Math.min(iIntValue5 / iIntValue4, 1.0f);
                                } else {
                                    fMin = 0.0f;
                                }
                                ((ArrayList) c135c.LJI).add(Float.valueOf(fMin));
                                c135c.LJIIJJI.put(Integer.valueOf(iIntValue15), Float.valueOf(fMin));
                                if (f2 < fMin) {
                                    strValueOf2 = String.valueOf(iIntValue15);
                                    f2 = fMin;
                                }
                            }
                        }
                        if (f2 == 0.0f || f2 == -1.0f) {
                            strValueOf2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        boolean z8 = C20011013Bh.LIZ;
                        c135c.LJII = str2;
                        c135c.LJIIIIZZ = strValueOf2;
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{listListOf2, CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(str2, Float.valueOf(f3)), new Pair(strValueOf2, Float.valueOf(f2))})});
                    } else {
                        listListOf = null;
                    }
                    String cardPortraits = c135c.LIZIZ();
                    Intrinsics.checkNotNullParameter(cardPortraits, "cardPortraits");
                    AnonymousClass1359.LJ = cardPortraits;
                    String strLJFF4 = C199926134f.LJFF("xiaoyi_card_app_start_time_count_map");
                    if (!Intrinsics.areEqual(strLJFF4, "")) {
                        Object objFromJson7 = GsonProtectorUtils.fromJson(new Gson(), strLJFF4, new TypeToken<Map<Integer, Integer>>() { // from class: X.08Ax
                        }.getType());
                        Intrinsics.checkNotNullExpressionValue(objFromJson7, "fromJson(...)");
                        c135c.LJIIIZ = (Map) objFromJson7;
                    }
                    int iLIZJ4 = C135C.LIZJ(jCurrentTimeMillis);
                    if (iLIZJ4 == 23) {
                        Map<Integer, Integer> map2 = c135c.LJIIIZ;
                        Integer numValueOf3 = Integer.valueOf(iLIZJ4);
                        Integer num13 = c135c.LJIIIZ.get(Integer.valueOf(iLIZJ4));
                        if (num13 != null) {
                            iIntValue3 = num13.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        map2.put(numValueOf3, Integer.valueOf(iIntValue3 + 1));
                    }
                    Map<Integer, Integer> map3 = c135c.LJIIIZ;
                    int i8 = iLIZJ4 - 1;
                    Integer numValueOf4 = Integer.valueOf(i8);
                    Integer num14 = c135c.LJIIIZ.get(Integer.valueOf(i8));
                    if (num14 != null) {
                        iIntValue = num14.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    map3.put(numValueOf4, Integer.valueOf(iIntValue + 1));
                    String json5 = GsonProtectorUtils.toJson(new Gson(), c135c.LJIIIZ);
                    Intrinsics.checkNotNullExpressionValue(json5, "toJson(...)");
                    C199926134f.LJIILIIL("xiaoyi_card_app_start_time_count_map", json5);
                    int iSumOfInt2 = CollectionsKt___CollectionsKt.sumOfInt(c135c.LJIIIZ.values());
                    for (Integer num15 : c135c.LJIIIZ.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(num15, "next(...)");
                        int iIntValue16 = num15.intValue();
                        if (iSumOfInt2 != 0) {
                            Map<Integer, Float> map4 = c135c.LJIIL;
                            Integer numValueOf5 = Integer.valueOf(iIntValue16);
                            Integer num16 = c135c.LJIIIZ.get(Integer.valueOf(iIntValue16));
                            if (num16 != null) {
                                iIntValue2 = num16.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            map4.put(numValueOf5, Float.valueOf(iIntValue2 / iSumOfInt2));
                        } else {
                            c135c.LJIIL.put(Integer.valueOf(iIntValue16), Float.valueOf(0.0f));
                        }
                    }
                    boolean z9 = C20011013Bh.LIZ;
                    Map<Integer, Float> map5 = c135c.LJIIL;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (this.g) {
                        C135F c135f = this.h;
                        if (c135f == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f = null;
                        }
                        C135E.LIZIZ();
                        c135f.getClass();
                        C135F c135f2 = this.h;
                        if (c135f2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f2 = null;
                        }
                        c135f2.LIZIZ = jCurrentTimeMillis2;
                        if (listListOf != null) {
                            C135F c135f3 = this.h;
                            if (c135f3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                                c135f3 = null;
                            }
                            c135f3.getClass();
                            c135f3.LIZJ = listListOf;
                        }
                        C135F c135f4 = this.h;
                        if (c135f4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f4 = null;
                        }
                        String strLIZIZ = c135c.LIZIZ();
                        c135f4.getClass();
                        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                        C135F c135f5 = this.h;
                        if (c135f5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f5 = null;
                        }
                        String string = map5.toString();
                        c135f5.getClass();
                        Intrinsics.checkNotNullParameter(string, "<set-?>");
                        c135f5.LIZLLL = string;
                    }
                    this.i = true;
                    if (this.g) {
                        C135F c135f6 = this.h;
                        if (c135f6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f6 = null;
                        }
                        List<? extends List<? extends Pair<String, ? extends Object>>> list2 = c135f6.LIZJ;
                        JSONObject jSONObject = new JSONObject();
                        C135F c135f7 = this.h;
                        if (c135f7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f7 = null;
                        }
                        jSONObject.put("init_cost", c135f7.LIZ);
                        C135F c135f8 = this.h;
                        if (c135f8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f8 = null;
                        }
                        jSONObject.put("portraits_cost", c135f8.LIZIZ);
                        C135F c135f9 = this.h;
                        if (c135f9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                            c135f9 = null;
                        }
                        jSONObject.put("app_start_time_map", c135f9.LIZLLL);
                        jSONObject.put("click_type", ((Pair) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.first((List) list2))).getFirst());
                        jSONObject.put("click_type_score", ((Pair) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.first((List) list2))).getSecond().toString());
                        jSONObject.put("click_time", ((Pair) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.first((List) list2))).getFirst());
                        jSONObject.put("click_time_score", ((Pair) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.first((List) list2))).getSecond().toString());
                        jSONObject.put("conversion_rate_type", ((Pair) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.last((List) list2))).getFirst());
                        jSONObject.put("conversion_rate_type_score", ((Pair) CollectionsKt___CollectionsKt.first((List) CollectionsKt___CollectionsKt.last((List) list2))).getSecond().toString());
                        jSONObject.put("conversion_rate_time", ((Pair) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.last((List) list2))).getFirst());
                        jSONObject.put("conversion_rate_time_score", ((Pair) CollectionsKt___CollectionsKt.last((List) CollectionsKt___CollectionsKt.last((List) list2))).getSecond().toString());
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(Scene.SCENE_SERVICE, "smart_xiaoyi_card_rank_service");
                        jSONObject2.put("ext_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject2, "com.ss.android.ugc.aweme.ml.impl.xiaoyi_suggestion.SmartXiaoyiCardRankImpl", "com.ss.android.ugc.aweme.ml.impl.xiaoyi_suggestion.SmartXiaoyiCardRankImpl", "reportData", "()V", "0");
                        return;
                    }
                    return;
                }
                return;
            }
            this.j = i2 + 1;
            return;
        }
        if (Intrinsics.areEqual(event, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                Task.callInBackground(new Callable() { // from class: X.135A
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        AnonymousClass1359.LJFF = 0L;
                        boolean z10 = C20011013Bh.LIZ;
                        ArrayList<InterfaceC20018113Ea> arrayList2 = C135E.LIZ;
                        C199926134f.LJIILIIL("xiaoyi_show_info_store_key", "");
                        C199926134f.LJIILIIL("xiaoyi_show_report_store_key", "");
                        AnonymousClass1359.LJI = 0L;
                        C135E.LIZIZ.clear();
                        C199926134f.LJIILIIL("xiaoyi_click_info_store_key", "");
                        C199926134f.LJIILIIL("xiaoyi_click_report_store_key", "");
                        AnonymousClass1359.LJII = 0L;
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            this.i = false;
            this.j = 0;
            this.h = new C135F();
        }
    }
}
