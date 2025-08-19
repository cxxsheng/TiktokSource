package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21331818Th {
    public static HashMap LIZ() throws JSONException {
        int i;
        HashMap map = new HashMap();
        SplashAdRealtimeRepertory splashAdRealtimeRepertoryLJ = SplashAdRealtimeManager.LJ();
        HashMap map2 = (HashMap) splashAdRealtimeRepertoryLJ.LJIIIZ().LIZIZ();
        if (!map2.isEmpty()) {
            C18TM c18tm = C18WZ.LJIILLIIL;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = map2.entrySet().iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((C21331918Ti) entry.getValue()).LIZLLL() == 1) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.add(((C21331918Ti) ((Map.Entry) it2.next()).getValue()).LIZJ());
            }
            c18tm.getClass();
            if (arrayList.size() != 0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (SplashAdDataManagerSelector.LIZ.LJIILJJIL(str)) {
                        arrayList2.add(str);
                    }
                }
                SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkAwemeModelsExist ads ");
                sb.append(arrayList);
                sb.append(" ");
                sb.append(arrayList2);
                splashAdLogger.d(StringBuilderCache.release(sb));
                arrayList = arrayList2;
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
            if (set == null) {
                set = SetsKt__SetsKt.emptySet();
            }
            JSONArray jSONArray = new JSONArray();
            int size = map2.size();
            for (Map.Entry entry2 : map2.entrySet()) {
                String id = (String) entry2.getKey();
                C21331918Ti c21331918Ti = (C21331918Ti) entry2.getValue();
                Intrinsics.checkNotNullParameter(id, "id");
                if (!splashAdRealtimeRepertoryLJ.LJ().contains(id)) {
                    i++;
                    com.ss.android.ad.splash.utils.SplashAdLogger splashAdLogger2 = com.ss.android.ad.splash.utils.SplashAdLogger.DEFAULT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("modelNoExistSize: cid: ");
                    sb2.append(id);
                    sb2.append(", qNew is ");
                    sb2.append(map2.keySet());
                    com.ss.android.ad.splash.utils.SplashAdLogger.aLogI$default(splashAdLogger2, "VersionControl", StringBuilderCache.release(sb2), 0L, 4, null);
                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                    C21331618Tf.LIZ().getClass();
                    HashMap map3 = new HashMap();
                    map3.put("cid", id);
                    SplashMonitorEventManager.LIZ("bdas_splash_model_no_exist", map3);
                }
                if (c21331918Ti.LIZLLL() == 1 && !set.contains(c21331918Ti.LIZJ())) {
                    com.ss.android.ad.splash.utils.SplashAdLogger splashAdLogger3 = com.ss.android.ad.splash.utils.SplashAdLogger.DEFAULT;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aweme not exist splashId: ");
                    sb3.append(c21331918Ti.LIZJ());
                    com.ss.android.ad.splash.utils.SplashAdLogger.aLogI$default(splashAdLogger3, "VersionControl", StringBuilderCache.release(sb3), 0L, 4, null);
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", c21331918Ti.LIZ());
                    jSONObject.put("version", c21331918Ti.LJ());
                    jSONArray.put(jSONObject);
                }
            }
            Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            HashMap map4 = new HashMap();
            map4.put("model_no_exist_size", Integer.valueOf(i));
            map4.put("size", Integer.valueOf(size));
            SplashMonitorEventManager.LIZ("bdas_splash_model_count", map4);
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "versionListJsonArray.toString()");
            map.put("cache_ads", string);
        }
        return map;
    }
}
