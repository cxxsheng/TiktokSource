package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2PreHomepageApiExp;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.02J0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02J0 {
    public static final C02J0 LIZ = new C02J0();
    public static final HashMap<String, C02J1> LIZIZ = new HashMap<>();

    public final void LIZJ(C02J1 c02j1, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        LIZLLL(this, null, c02j1, errorMessage, 1);
    }

    public final boolean LIZ(C02J1 newCheckParams, C02J1 oldCheckParams) {
        List<String> listEmptyList;
        boolean z;
        Intrinsics.checkNotNullParameter(newCheckParams, "newCheckParams");
        Intrinsics.checkNotNullParameter(oldCheckParams, "oldCheckParams");
        C01QB c01qb = (C01QB) NearbyC2PreHomepageApiExp.LIZIZ.getValue();
        if (c01qb == null || (listEmptyList = c01qb.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(listEmptyList);
        HashMap map = new HashMap();
        if (LIZIZ(newCheckParams.LIZ, oldCheckParams.LIZ, hashSet, map) && LIZIZ(newCheckParams.LIZIZ, oldCheckParams.LIZIZ, hashSet, map)) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL(this, map, newCheckParams, null, 4);
        return z;
    }

    public static boolean LIZIZ(Map map, Map map2, HashSet hashSet, HashMap map3) {
        if (map.size() != map2.size()) {
            return false;
        }
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (!hashSet.contains(key)) {
                    if (Intrinsics.areEqual(key, "guide_param")) {
                        try {
                            if (!Intrinsics.areEqual(new Regex("\"bubble_duration\":\\d+,?").replace(value.toString(), ""), new Regex("\"bubble_duration\":\\d+,?").replace(String.valueOf(map2.get(key)), ""))) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((char) 12304);
                                sb.append(value);
                                sb.append("】 --- 【");
                                sb.append(map2.get(key));
                                sb.append((char) 12305);
                                map3.put(key, StringBuilderCache.release(sb));
                                return false;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.ref.nea142", "com13map", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("崩溃：【");
                            sb2.append(th.getMessage());
                            sb2.append("】【");
                            sb2.append(value);
                            sb2.append("】 --- 【");
                            sb2.append(map2.get(key));
                            sb2.append((char) 12305);
                            map3.put("guideParam", StringBuilderCache.release(sb2));
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(map2.get(key), value)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append((char) 12304);
                        sb3.append(value);
                        sb3.append("】 --- 【");
                        sb3.append(map2.get(key));
                        sb3.append((char) 12305);
                        map3.put(key, StringBuilderCache.release(sb3));
                        return false;
                    }
                }
            }
            return true;
        }
        return true;
    }

    public static void LIZLLL(C02J0 c02j0, HashMap unEqParamMap, C02J1 c02j1, String errorMessage, int i) {
        Object obj;
        Object obj2;
        Map<String, Object> map;
        Map<String, Object> map2;
        Map<String, Object> map3;
        if ((i & 1) != 0) {
            unEqParamMap = new HashMap();
        }
        Object obj3 = null;
        if ((i & 2) != 0) {
            c02j1 = null;
        }
        if ((i & 4) != 0) {
            errorMessage = "";
        }
        c02j0.getClass();
        Intrinsics.checkNotNullParameter(unEqParamMap, "unEqParamMap");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("un_eq_map", unEqParamMap.toString());
        if (c02j1 != null && (map3 = c02j1.LIZ) != null) {
            obj = map3.get("page_type");
        } else {
            obj = null;
        }
        pairArr[1] = TuplesKt.to("page_type", String.valueOf(obj));
        if (c02j1 != null && (map2 = c02j1.LIZ) != null) {
            obj2 = map2.get("first_pull_scene");
        } else {
            obj2 = null;
        }
        pairArr[2] = TuplesKt.to("first_pull_scene", String.valueOf(obj2));
        if (c02j1 != null && (map = c02j1.LIZ) != null) {
            obj3 = map.get("load_brush");
        }
        pairArr[3] = TuplesKt.to("load_brush", String.valueOf(obj3));
        pairArr[4] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        C1002310c54.LIZJ("nearby_feed_request_params_check", MapsKt__MapsKt.mapOf(pairArr));
    }
}
