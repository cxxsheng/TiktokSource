package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobInterceptor;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.mob.interceptor.NetworkAwemeInterceptor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697130u9k {
    public static Map LIZ(MobTrackerChain mobTrackerChain, boolean z, Map map, int i) {
        IMobInterceptor iMobInterceptorLJ;
        List<String> list;
        InterfaceC1697150u9m interfaceC1697150u9m;
        String strKey;
        String aid;
        IMobInterceptor iMobInterceptor;
        InterfaceC1697150u9m interfaceC1697150u9m2;
        Iterator it;
        IMobInterceptor iMobInterceptor2;
        Map<String, String> mapLIZ;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        Intrinsics.checkNotNullParameter(mobTrackerChain, "<this>");
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_entertainment_mob_spi_IMobNodeExtension = MonsterSingleTon.com_ss_android_ugc_aweme_entertainment_mob_spi_IMobNodeExtension(true);
        Intrinsics.checkNotNull(setCom_ss_android_ugc_aweme_entertainment_mob_spi_IMobNodeExtension);
        Iterator it2 = setCom_ss_android_ugc_aweme_entertainment_mob_spi_IMobNodeExtension.iterator();
        Map<String, String> map4 = null;
        C03O2 c03o2 = null;
        while (it2.hasNext()) {
            C03O2 c03o2LIZ = ((IMobNodeExtension) it2.next()).LIZ(mobTrackerChain.LJFF, mobTrackerChain.LIZJ, mobTrackerChain.LIZLLL, mobTrackerChain.LJIIJ);
            if (c03o2LIZ != null) {
                mapLIZ = c03o2LIZ.LIZ();
            } else {
                mapLIZ = null;
            }
            if (map4 != null && c03o2 != null) {
                if (mapLIZ != null) {
                    C1697220u9t c1697220u9t = C1697210u9s.LIZ;
                    String simpleName = c03o2.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    String simpleName2 = c03o2LIZ.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    c1697220u9t.getClass();
                    C1697220u9t.LIZ(simpleName, map4, mapLIZ, map3, simpleName2);
                    map2.putAll(mapLIZ);
                    c03o2 = c03o2LIZ;
                    map4 = mapLIZ;
                }
            } else if (mapLIZ != null) {
                map2.putAll(mapLIZ);
                c03o2 = c03o2LIZ;
                map4 = mapLIZ;
            }
        }
        for (C03O2 c03o22 : mobTrackerChain.LJIIIIZZ) {
            Map<String, String> mapLIZ2 = c03o22.LIZ();
            if (map4 != null && c03o2 != null) {
                C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
                String string = c03o2.getClass().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = c03o22.getClass().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                c1697220u9t2.getClass();
                C1697220u9t.LIZ(string, map4, mapLIZ2, map3, string2);
            }
            map2.putAll(mapLIZ2);
            c03o2 = c03o22;
            map4 = mapLIZ2;
        }
        Map<String, String> map5 = mobTrackerChain.LJII;
        if (map5 != null) {
            for (Map.Entry<String, String> entry : map5.entrySet()) {
                if (entry.getKey() != null) {
                    C1697220u9t c1697220u9t3 = C1697210u9s.LIZ;
                    String firstKey = entry.getKey();
                    String value = entry.getValue();
                    c1697220u9t3.getClass();
                    Intrinsics.checkNotNullParameter(firstKey, "firstKey");
                    if (map2.containsKey(firstKey)) {
                        String str = (String) map2.get(firstKey);
                        if (value != null && value.length() != 0 && str != null && str.length() != 0 && !Intrinsics.areEqual(value, str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("covered key:");
                            sb.append(firstKey);
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" value is diff ");
                            sb2.append(MiPushMessage.KEY_EXTRA);
                            sb2.append(':');
                            sb2.append(value);
                            sb2.append(' ');
                            sb2.append("MobEventParamNode");
                            sb2.append(':');
                            sb2.append(str);
                            map3.put(strRelease, StringBuilderCache.release(sb2));
                        }
                    }
                    if (entry.getValue() != null) {
                        String key = entry.getKey();
                        String value2 = entry.getValue();
                        Intrinsics.checkNotNull(value2);
                        map2.put(key, value2);
                    }
                }
            }
        }
        Map<String, String> map6 = mobTrackerChain.LJI;
        if (map6 != null) {
            Map mutableMap = MapsKt__MapsKt.toMutableMap(map6);
            if (mutableMap != null && (it = mutableMap.entrySet().iterator()) != null) {
                while (it.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    if (!mobTrackerChain.LJIIIZ.contains(entry2.getKey()) && (iMobInterceptor2 = (IMobInterceptor) ServiceManager.get().getService(IMobInterceptor.class, (String) entry2.getKey())) != null) {
                        Object obj = mobTrackerChain.LIZLLL;
                        if (obj == null) {
                            obj = mobTrackerChain.LJIIJ;
                        }
                        InterfaceC1697150u9m interfaceC1697150u9m3 = mobTrackerChain.LIZJ;
                        if (interfaceC1697150u9m3 != null && iMobInterceptor2.LIZLLL(interfaceC1697150u9m3, (String) entry2.getKey(), (String) entry2.getValue(), obj)) {
                            it.remove();
                        }
                    }
                }
            }
            C1697220u9t c1697220u9t4 = C1697210u9s.LIZ;
            Map<String, String> map7 = mobTrackerChain.LJI;
            c1697220u9t4.getClass();
            C1697220u9t.LIZ("global", map7, map2, map3, "extra and node");
            map2.putAll(mobTrackerChain.LJI);
        }
        HashMap map8 = new HashMap();
        Iterator it3 = map2.entrySet().iterator();
        if (it3 != null) {
            while (it3.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it3.next();
                if (!mobTrackerChain.LJIIIZ.contains(entry3.getKey()) && (iMobInterceptor = (IMobInterceptor) ServiceManager.get().getService(IMobInterceptor.class, (String) entry3.getKey())) != null && (interfaceC1697150u9m2 = mobTrackerChain.LIZJ) != null) {
                    Object obj2 = mobTrackerChain.LIZLLL;
                    if (obj2 == null) {
                        obj2 = mobTrackerChain.LJIIJ;
                    }
                    String str2 = (String) entry3.getKey();
                    entry3.getValue();
                    iMobInterceptor.LIZJ(interfaceC1697150u9m2, str2);
                    if (iMobInterceptor.LIZIZ(interfaceC1697150u9m2, (String) entry3.getKey(), (String) entry3.getValue(), obj2)) {
                        it3.remove();
                    }
                    Map<String, Object> mapLIZ3 = iMobInterceptor.LIZ(interfaceC1697150u9m2, (String) entry3.getKey(), (String) entry3.getValue(), obj2, map2);
                    if (mapLIZ3 != null) {
                        for (Map.Entry<String, Object> entry4 : mapLIZ3.entrySet()) {
                            if (entry4.getValue() != null) {
                                map8.put(entry4.getKey(), String.valueOf(entry4.getValue()));
                            }
                        }
                    }
                }
            }
        }
        ServiceManager.get();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMobInterceptor.class, "__network", false);
        if (serviceFromMap != null) {
            iMobInterceptorLJ = (IMobInterceptor) serviceFromMap;
        } else {
            iMobInterceptorLJ = NetworkAwemeInterceptor.LJ();
        }
        if (iMobInterceptorLJ != null && mobTrackerChain.LIZJ != null) {
            if (mobTrackerChain.LIZLLL == null && mobTrackerChain.LJIIJ == null && !z) {
                C1697220u9t c1697220u9t5 = C1697210u9s.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(mobTrackerChain.LJFF);
                sb3.append(" aweme or paymentData is null, please check");
                String strRelease2 = StringBuilderCache.release(sb3);
                c1697220u9t5.getClass();
                C1697220u9t.LIZJ("MobErrorReport", strRelease2);
            }
            Map<String, Object> mapLIZ4 = iMobInterceptorLJ.LIZ(mobTrackerChain.LIZJ, "", "", mobTrackerChain.LIZLLL, MapsKt__MapsKt.emptyMap());
            if (mapLIZ4 != null && mapLIZ4.size() > 0) {
                for (Map.Entry<String, Object> entry5 : mapLIZ4.entrySet()) {
                    if (entry5.getValue() != null) {
                        map2.put(entry5.getKey(), String.valueOf(entry5.getValue()));
                    }
                }
            } else {
                C1697220u9t c1697220u9t6 = C1697210u9s.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                Aweme aweme = mobTrackerChain.LIZLLL;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb4.append(aid);
                sb4.append(' ');
                sb4.append(mobTrackerChain.LJFF);
                sb4.append(" net data is empty");
                String strRelease3 = StringBuilderCache.release(sb4);
                c1697220u9t6.getClass();
                C1697220u9t.LIZJ("MobErrorReport", strRelease3);
            }
        }
        if (map != null) {
            for (Map.Entry entry6 : map.entrySet()) {
                if (entry6.getKey() != null && entry6.getValue() != null) {
                    Object key2 = entry6.getKey();
                    Object value3 = entry6.getValue();
                    Intrinsics.checkNotNull(value3);
                    map2.put(key2, value3);
                }
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m4 = mobTrackerChain.LIZJ;
        if (interfaceC1697150u9m4 != null) {
            interfaceC1697150u9m4.LJIILL(map3, mobTrackerChain.LIZIZ);
        }
        map2.putAll(map8);
        String str3 = mobTrackerChain.LJ;
        String strRelease4 = "";
        if (str3 == null) {
            str3 = "";
        }
        map2.put("show_tracker_transmission_chain", str3);
        C1697220u9t c1697220u9t7 = C1697210u9s.LIZ;
        c1697220u9t7.getClass();
        C1697220u9t.LIZ("interceptor map", map8, map2, map3, "fixed map");
        if (map3.size() > 0) {
            C1697220u9t.LIZLLL(c1697220u9t7, mobTrackerChain, 4, map3);
        }
        if (!z) {
            C1697180u9p mobConfig = mobTrackerChain.LIZIZ;
            Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
            List<String> list2 = mobConfig.LIZLLL;
            if (list2 != null) {
                for (String str4 : list2) {
                    if (TextUtils.isEmpty((CharSequence) map2.get(str4))) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease4);
                        sb5.append(str4);
                        sb5.append(", ");
                        strRelease4 = StringBuilderCache.release(sb5);
                    }
                }
            }
            if (!mobTrackerChain.LJIIL && (list = mobConfig.LIZIZ) != null) {
                for (String str5 : list) {
                    if (TextUtils.isEmpty((CharSequence) map2.get(str5)) && ((interfaceC1697150u9m = mobTrackerChain.LIZJ) == null || !interfaceC1697150u9m.LJIILLIIL())) {
                        List<String> list3 = mobConfig.LIZJ;
                        InterfaceC1697150u9m interfaceC1697150u9m5 = mobTrackerChain.LIZJ;
                        if (interfaceC1697150u9m5 != null) {
                            strKey = interfaceC1697150u9m5.key();
                        } else {
                            strKey = null;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(list3, strKey)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease4);
                            sb6.append(str5);
                            sb6.append(", ");
                            strRelease4 = StringBuilderCache.release(sb6);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(strRelease4)) {
                C1697220u9t.LIZLLL(C1697210u9s.LIZ, mobTrackerChain, 5, MapsKt__MapsKt.hashMapOf(TuplesKt.to("value is null", strRelease4)));
            }
        }
        return map2;
    }
}
