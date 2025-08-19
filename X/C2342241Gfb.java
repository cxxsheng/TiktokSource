package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* renamed from: X.1Gfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342241Gfb {
    public final int LIZ;
    public final int LIZIZ;
    public final LiveLocalLifeShelfDSLEngine LIZJ;
    public final LiveGoodsShelvesResponse LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Map<String, Object> LJI;
    public List<Map<String, Object>> LJII;
    public final int LJIIIIZZ;
    public volatile List<Map<String, Object>> LJIIIZ;
    public volatile String LJIIJ;
    public final Map<String, Function0<Unit>> LJIIJJI;
    public final Map<String, Long> LJIIL;
    public final C1FAR LJIILIIL;

    public final List<Map<String, Object>> LIZJ() {
        List<Map<String, Object>> list = this.LJIIIZ;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dslCardList");
        return null;
    }

    public final List<Map<String, Object>> LIZLLL() {
        List<Map<String, Object>> list = this.LJII;
        if (list == null) {
            return LIZ();
        }
        return list;
    }

    public final List<Map<String, Object>> LIZ() {
        Object obj = this.LJI.get("card_list");
        if (TypeIntrinsics.isMutableList(obj)) {
            return (List) obj;
        }
        return null;
    }

    public static String LIZIZ(Map map) {
        String string;
        String strLJFF = C513001sT.LJFF(map, "card_id");
        String str = "";
        if (strLJFF == null) {
            strLJFF = "";
        }
        Object obj = map.get("clone_flag");
        if (obj != null && (string = obj.toString()) != null) {
            str = string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJFF);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LJ(int i) {
        Map<String, Object> map;
        Map mapLJ;
        Map mapLJ2;
        if (i < 0) {
            return;
        }
        int i2 = 0;
        if (LIZLLL() != null) {
            List<Map<String, Object>> list = this.LJII;
            if (list != null && i <= CollectionsKt__CollectionsKt.getLastIndex(list) && (mapLJ2 = C513001sT.LJ("native_data", list.get(i))) != null) {
                mapLJ2.put("is_top_item", Boolean.TRUE);
            }
            List<Map<String, Object>> list2 = this.LJII;
            if (list2 != null && (map = list2.get(0)) != null) {
                Object obj = map.get("card_atmosphere");
                if (obj != null && (mapLJ = C513001sT.LJ("card_data", map)) != null) {
                    mapLJ.put("card_atmosphere", obj);
                }
                map.remove("card_atmosphere");
            }
        }
        List<Map<String, Object>> list3 = this.LJII;
        if (list3 != null) {
            for (Object obj2 : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Map) obj2).put("native_list_index", Integer.valueOf(i2));
                i2 = i3;
            }
        }
    }

    public final boolean LJFF(boolean z) {
        boolean z2;
        if (z && this.LJIIIZ == null) {
            Pair[] pairArr = new Pair[3];
            if (this.LJIIIZ != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            pairArr[0] = TuplesKt.to("is_dsl_shelf_data_ready", String.valueOf(z2));
            pairArr[1] = TuplesKt.to("error_code", "-90");
            pairArr[2] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "dsl_data_failed");
            C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(pairArr), true);
        }
        if (this.LJIIIZ == null) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ(Integer num, Function0<Unit> function0) {
        List<Map<String, Object>> listLIZLLL = LIZLLL();
        if (listLIZLLL != null) {
            int i = 0;
            for (Object obj : listLIZLLL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((Map) obj).put("native_list_index", Integer.valueOf(i));
                i = i2;
            }
        }
        List<Map<String, Object>> listLIZLLL2 = LIZLLL();
        if (listLIZLLL2 != null) {
            if (num != null) {
                LJIIIIZZ(listLIZLLL2.subList(0, Math.min(num.intValue(), listLIZLLL2.size())), "all", null, function0);
            } else {
                LJIIIIZZ(listLIZLLL2, "all", null, function0);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJI(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<Map<String, Object>> list = null;
        switch (key.hashCode()) {
            case -450766506:
                if (key.equals("lynx_common_data")) {
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.LIZLLL;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    liveGoodsShelvesResponse.setLynxCommonData((Map) obj);
                    LJII(this, key, obj);
                    return;
                }
                break;
            case -245278611:
                if (key.equals("card_list")) {
                    if (TypeIntrinsics.isMutableList(obj)) {
                        list = (List) obj;
                    }
                    LJIIJJI(list, AFLambdaS462S0000000_48.get$arr$(6));
                    return;
                }
                break;
            case -42218558:
                if (key.equals("lynx_bottom_bar_data")) {
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = this.LIZLLL;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    liveGoodsShelvesResponse2.setLynxBottomBarData((Map) obj);
                    LJII(this, key, obj);
                    return;
                }
                break;
            case 816725123:
                if (key.equals("lynx_topbar_data")) {
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = this.LIZLLL;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                    liveGoodsShelvesResponse3.setLynx_topbar_data((Map) obj);
                    this.LIZLLL.setLynxTopbarData(null);
                    LJII(this, key, obj);
                    return;
                }
                break;
            case 1313026319:
                if (key.equals("card_list_by_clone_flag_card_id")) {
                    if (TypeIntrinsics.isMutableList(obj)) {
                        list = (List) obj;
                    }
                    LJIIJJI(list, new ALambdaS984S0100000_48(this, 32));
                    return;
                }
                break;
        }
        LJII(this, key, obj);
    }

    public final void LJIIJJI(List<Map<String, Object>> list, Function2<? super Map<String, Object>, ? super Map<String, Object>, Boolean> function2) {
        boolean z;
        List list2;
        Object next;
        Object next2;
        List<Map<String, Object>> list3 = this.LJII;
        int i = -1;
        if (list3 != null) {
            Iterator it = ((ArrayList) list3).iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next3 = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Map map = (Map) next3;
                if (list != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (function2.invoke(next2, map).booleanValue()) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    Map map2 = (Map) next2;
                    if (map2 != null) {
                        Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(map, "native_data");
                        if (mapLIZLLL != null) {
                            map2.put("native_data", mapLIZLLL);
                        }
                        List<Map<String, Object>> list4 = this.LJII;
                        if (list4 != null) {
                            ((ArrayList) list4).set(i2, map2);
                        }
                        i = i2;
                    }
                }
                i2 = i3;
            }
        }
        Object obj = this.LJI.get("card_list");
        if (TypeIntrinsics.isMutableList(obj) && (list2 = (List) obj) != null) {
            int i4 = 0;
            for (Object obj2 : list2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Map map3 = (Map) obj2;
                if (list != null) {
                    Iterator<T> it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (function2.invoke(next, map3).booleanValue()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Map map4 = (Map) next;
                    if (map4 != null) {
                        Map<String, Object> mapLIZLLL2 = C513001sT.LIZLLL(map3, "native_data");
                        if (mapLIZLLL2 != null) {
                            map4.put("native_data", mapLIZLLL2);
                        }
                        list2.set(i4, map4);
                    }
                }
                i4 = i5;
            }
        }
        if (i >= 0) {
            if (list != null && list.size() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                MsgCenter msgCenter = MsgCenter.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("shelf_id", String.valueOf(this.LJIIIIZZ));
                linkedHashMap.put("refresh_index", Integer.valueOf(i));
                msgCenter.LJFF(new C2236861Ca1("event_live_reload_shelf", linkedHashMap, null, 4));
                return;
            }
            if (list == null || list.size() <= 1) {
                return;
            }
            MsgCenter msgCenter2 = MsgCenter.a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("shelf_id", String.valueOf(this.LJIIIIZZ));
            msgCenter2.LJFF(new C2236861Ca1("event_live_reload_shelf", linkedHashMap2, null, 4));
        }
    }

    public static final void LJII(C2342241Gfb c2342241Gfb, String str, Object obj) {
        c2342241Gfb.LJI.put(str, obj);
        MsgCenter msgCenter = MsgCenter.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("shelf_id", String.valueOf(c2342241Gfb.LJIIIIZZ));
        linkedHashMap.put("data_name", str);
        linkedHashMap.put("data", obj);
        msgCenter.LJFF(new C2236861Ca1("event_live_shelf_data_changed", linkedHashMap, null, 4));
    }

    public final void LJIIIIZZ(List<Map<String, Object>> list, String str, Map<String, Object> map, Function0<Unit> function0) {
        List<Map<String, Object>> listLIZLLL;
        if (!C01JR.LIZ()) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "all") || (LJFF(false) && (listLIZLLL = LIZLLL()) != null && LIZJ().size() == listLIZLLL.size())) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.LJIIJ = string;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendDataUpdateEventToJS ");
            sb.append(this.LJIIJ);
            sb.append(' ');
            sb.append(hashCode());
            ALog.i("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb));
            if (function0 != null) {
                this.LJIIJJI.put(this.LJIIJ, function0);
            }
            this.LJIIL.put(this.LJIIJ, Long.valueOf(SystemClock.elapsedRealtime()));
            LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = this.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("call_id", this.LJIIJ);
            linkedHashMap.put("data_update_type", str);
            linkedHashMap.put("card_list", list);
            linkedHashMap.put("message_info", map);
            if (!liveLocalLifeShelfDSLEngine.LIZIZ("shelfDataUpdate", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap)) && function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("数据ready之前，收到了消息 ");
        sb2.append(str);
        ALog.i("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb2));
        C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-88"), TuplesKt.to("errr_msg", "数据完全刷新前收到了消息")), true);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1FAR] */
    public C2342241Gfb(String liveGoodsShelvesRawData, C1GS9 couponMigrationInfo, int i, int i2, LiveLocalLifeShelfDSLEngine dslCardEngine, LiveGoodsShelvesResponse nativeParsedData, String uniqueKey, int i3) throws JSONException {
        Map<String, Object> linkedHashMap;
        Map<String, Object> linkedHashMap2;
        long jLongValue;
        int iIntValue;
        Map<String, Object> mapLJII;
        Map<String, Object> mapLIZ;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        String str;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesRawData, "liveGoodsShelvesRawData");
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        Intrinsics.checkNotNullParameter(dslCardEngine, "dslCardEngine");
        Intrinsics.checkNotNullParameter(nativeParsedData, "nativeParsedData");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = dslCardEngine;
        this.LIZLLL = nativeParsedData;
        this.LJ = uniqueKey;
        this.LJFF = i3;
        int i4 = 2;
        if (!Intrinsics.areEqual((Object) couponMigrationInfo.LIZIZ, (Object) 2)) {
            i4 = 3;
            if (!Intrinsics.areEqual((Object) couponMigrationInfo.LIZIZ, (Object) 3)) {
                i4 = 1;
            }
        }
        this.LJIIIIZZ = i4;
        this.LJIIJ = "";
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new LinkedHashMap();
        this.LJIILIIL = new InterfaceC1511440pKF() { // from class: X.1FAR
            @Override // X.InterfaceC1511440pKF
            public final boolean LIZIZ() {
                if (!LiveLocalLifeMultiThreadOPT.LIZIZ()) {
                    return false;
                }
                return !this.LIZ.LJIIJJI.isEmpty();
            }

            @Override // X.InterfaceC1511440pKF
            public final void LIZ(Object obj) {
                List<Map<String, Object>> list;
                if (!TypeIntrinsics.isMutableMap(obj)) {
                    return;
                }
                Object obj2 = ((Map) obj).get("call_id");
                try {
                    Object obj3 = ((Map) obj).get("card_list");
                    if (TypeIntrinsics.isMutableList(obj3)) {
                        list = (List) obj3;
                    } else {
                        list = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start processing data ");
                    sb.append(obj2);
                    ALog.i("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb));
                } catch (Exception e) {
                    e = e;
                }
                if (LiveLocalLifeMultiThreadOPT.LIZIZ() && !Intrinsics.areEqual(obj2, "") && obj2 != null && !this.LIZ.LJIIJJI.containsKey(obj2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("callbackMap 不包含回调 lastUuid: ");
                    sb2.append(this.LIZ.LJIIJ);
                    sb2.append(" newUuid: ");
                    sb2.append(obj2);
                    sb2.append(" hashCode: ");
                    sb2.append(hashCode());
                    ALog.e("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb2));
                    C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", "callbackMap 不包含回调")), false);
                    return;
                }
                if (list != null && !list.isEmpty()) {
                    if (Intrinsics.areEqual("all", ((Map) obj).get("data_update_type"))) {
                        try {
                            C2342241Gfb c2342241Gfb = this.LIZ;
                            c2342241Gfb.getClass();
                            Intrinsics.checkNotNullParameter(list, "<set-?>");
                            c2342241Gfb.LJIIIZ = list;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("lynxModule 返回结果 ");
                            sb3.append(this.LIZ.LIZJ().size());
                            sb3.append(" newUUid:");
                            sb3.append(obj2);
                            sb3.append(" isHit:");
                            sb3.append(this.LIZ.LJIIJJI.containsKey(obj2));
                            ALog.i("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb3));
                            Function0 function0 = (Function0) TypeIntrinsics.asMutableMap(this.LIZ.LJIIJJI).remove(obj2);
                            if (function0 != null) {
                                function0.invoke();
                            }
                            Long l = (Long) TypeIntrinsics.asMutableMap(this.LIZ.LJIIL).remove(obj2);
                            if (l != null) {
                                C2340401Gcd.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l.longValue())), TuplesKt.to("count", String.valueOf(this.LIZ.LIZJ().size())), TuplesKt.to("location", "shelf")), true);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } else {
                        try {
                            try {
                                if ((Intrinsics.areEqual("message", ((Map) obj).get("data_update_type")) || Intrinsics.areEqual("part", ((Map) obj).get("data_update_type"))) && this.LIZ.LJFF(false)) {
                                    C2342241Gfb c2342241Gfb2 = this.LIZ;
                                    for (Map<String, Object> map : list) {
                                        Object obj4 = map.get("native_list_index");
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Double");
                                        c2342241Gfb2.LIZJ().set((int) ((Double) obj4).doubleValue(), map);
                                    }
                                    Function0 function02 = (Function0) TypeIntrinsics.asMutableMap(this.LIZ.LJIIJJI).remove(obj2);
                                    if (function02 != null) {
                                        function02.invoke();
                                    }
                                    Long l2 = (Long) TypeIntrinsics.asMutableMap(this.LIZ.LJIIL).remove(obj2);
                                    if (l2 != null) {
                                        C2340401Gcd.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l2.longValue())), TuplesKt.to("count", String.valueOf(this.LIZ.LIZJ().size())), TuplesKt.to("location", "shelf")), true);
                                        return;
                                    }
                                    return;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("从 lynxModule 解析数据错误 ");
                                sb4.append(obj);
                                sb4.append(' ');
                                sb4.append(this.LIZ.LJFF(false));
                                ALog.e("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb4));
                                Pair[] pairArr = new Pair[2];
                                try {
                                    pairArr[0] = TuplesKt.to("error_code", "-85");
                                    try {
                                        pairArr[1] = TuplesKt.to("error_msg", "data_update_type 无法识别 或 尚未全量刷新过dsl数据。可能是因为全量刷新出现错误");
                                        try {
                                            C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(pairArr), true);
                                            return;
                                        } catch (Exception e3) {
                                            e = e3;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                }
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                    }
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.be.LiveGoodsShelvesLynxDSLResponse$dataReceiver$1", "onDataReceived", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("从 lynxModule 解析数据错误 ");
                    sb5.append(obj);
                    sb5.append(' ');
                    sb5.append(this.LIZ.LJFF(false));
                    ALog.e("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb5), e);
                    C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("从 lynxModule 返回结果不包含数据列表 ");
                sb6.append(obj);
                ALog.e("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb6));
                Function0 function03 = (Function0) TypeIntrinsics.asMutableMap(this.LIZ.LJIIJJI).remove(obj2);
                if (function03 != null) {
                    function03.invoke();
                }
            }
        };
        if (liveGoodsShelvesRawData.length() == 0) {
            this.LJI = new LinkedHashMap();
        } else {
            Gson gson = GsonProvider.CC.get().getGson();
            Type type = new TypeToken<Map<String, Object>>() { // from class: X.01o1
            }.getType();
            Intrinsics.checkNotNull(gson);
            Intrinsics.checkNotNull(type);
            Map<String, Object> map = (Map) C2322041Fo7.LIZ(gson, liveGoodsShelvesRawData, type, new LinkedHashMap(), "LiveGoodsShelvesLynxDSLResponse#originServerData");
            this.LJI = map == null ? new LinkedHashMap<>() : map;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (C2342311Gfi.LJIIL()) {
                linkedHashMap = C2340461Gcj.LIZ(uniqueKey);
            } else {
                linkedHashMap = new LinkedHashMap<>();
            }
            if (C2342311Gfi.LJIIL()) {
                linkedHashMap2 = LiveLocalLifeUtil.LJII(uniqueKey);
            } else {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            List<Map<String, Object>> listLIZ = LIZ();
            if (listLIZ != null) {
                int i5 = 0;
                for (Object obj : listLIZ) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Map map2 = (Map) obj;
                    String strLJFF = C513001sT.LJFF(map2, "card_data");
                    if (StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
                        Object objLIZ = C2322041Fo7.LIZ(gson, strLJFF, type, new LinkedHashMap(), "LiveGoodsShelvesLynxDSLResponse#init_card_data");
                        map2.put("card_data", objLIZ == null ? new LinkedHashMap() : objLIZ);
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put("origin_index", Integer.valueOf(i6));
                    Long lLIZJ = C513001sT.LIZJ("server_time", this.LJI);
                    if (lLIZJ != null) {
                        jLongValue = lLIZJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    linkedHashMap3.put("server_time", Long.valueOf(jLongValue));
                    Integer numLIZIZ = C513001sT.LIZIZ("live_room_type", this.LJI);
                    if (numLIZIZ != null) {
                        iIntValue = numLIZIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    linkedHashMap3.put("live_room_type", Integer.valueOf(iIntValue));
                    linkedHashMap3.put("native_time", Long.valueOf(jCurrentTimeMillis));
                    linkedHashMap3.put("page_type", Integer.valueOf(this.LJIIIIZZ));
                    if (C2342311Gfi.LJIIL()) {
                        mapLJII = linkedHashMap2;
                    } else {
                        mapLJII = LiveLocalLifeUtil.LJII(this.LJ);
                    }
                    linkedHashMap3.put("track_data", mapLJII);
                    linkedHashMap3.put("shelf_action_type", Integer.valueOf(this.LIZ));
                    linkedHashMap3.put("shelf_data_type", Integer.valueOf(this.LIZIZ));
                    linkedHashMap3.put("shelf_id", String.valueOf(this.LJIIIIZZ));
                    linkedHashMap3.put("is_location_enabled", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LJ);
                    linkedHashMap3.put("btm_page_id", (liveLocalLifeViewModelLIZ == null || (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) == null || (str = liveGoodsShelvesViewModelDl1.z) == null) ? "" : str);
                    linkedHashMap3.put("tab_id", Integer.valueOf(this.LJFF));
                    linkedHashMap3.put("room_unique_key", this.LJ);
                    map2.put("native_data", linkedHashMap3);
                    Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(this.LJI, "lynx_common_data");
                    if (mapLIZLLL != null) {
                        map2.put("lynx_common_data", mapLIZLLL);
                    }
                    if (C2342311Gfi.LJIIL()) {
                        mapLIZ = linkedHashMap;
                    } else {
                        mapLIZ = C2340461Gcj.LIZ(this.LJ);
                    }
                    map2.put("room_data", mapLIZ);
                    i5 = i6;
                }
            }
        }
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = this.LIZJ;
        C1FAR dataReceiver = this.LJIILIIL;
        liveLocalLifeShelfDSLEngine.getClass();
        Intrinsics.checkNotNullParameter(dataReceiver, "dataReceiver");
        if (C01JR.LIZ()) {
            liveLocalLifeShelfDSLEngine.LJIIL.add(dataReceiver);
        }
    }
}
