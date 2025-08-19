package com.bytedance.android.anniex.engine;

import android.util.LruCache;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AnnieXLynxEngineManager {
    public static final AnnieXLynxEngineManager LIZ = new AnnieXLynxEngineManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(0));

    public static ConcurrentHashMap LIZIZ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    public final synchronized void LIZJ() {
        Iterator it = LIZIZ().entrySet().iterator();
        while (it.hasNext()) {
            LruCache lruCache = (LruCache) ((Map.Entry) it.next()).getValue();
            Map mapSnapshot = lruCache.snapshot();
            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "lruCache.snapshot()");
            for (Map.Entry entry : mapSnapshot.entrySet()) {
                String str = (String) entry.getKey();
                AnnieXLynxEngine annieXLynxEngine = (AnnieXLynxEngine) entry.getValue();
                if (annieXLynxEngine.LJIIIIZZ > 0 && System.currentTimeMillis() - annieXLynxEngine.LJI > annieXLynxEngine.LJIIIIZZ) {
                    lruCache.remove(str);
                }
            }
        }
    }

    public final synchronized AnnieXLynxEngine LIZ(String bid, String sessionId) {
        AnnieXLynxEngine annieXLynxEngine;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LIZJ();
        LruCache lruCache = (LruCache) LIZIZ().get(bid);
        AnnieXLynxEngine annieXLynxEngine2 = null;
        if (lruCache == null || (annieXLynxEngine = (AnnieXLynxEngine) lruCache.get(sessionId)) == null) {
            return null;
        }
        if (annieXLynxEngine.LJIIIIZZ > 0 && System.currentTimeMillis() - annieXLynxEngine.LJI > annieXLynxEngine.LJIIIIZZ) {
            lruCache.remove(sessionId);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieXLynxEngine expired, bid: ");
            sb.append(bid);
            sb.append(", sessionId: ");
            sb.append(sessionId);
            hybridLogger.e("AnnieXLynxEngineManager", StringBuilderCache.release(sb), null, null);
        } else {
            lruCache.remove(sessionId);
            annieXLynxEngine2 = annieXLynxEngine;
        }
        return annieXLynxEngine2;
    }

    public final synchronized void LIZLLL(String bid, String sessionId, AnnieXLynxEngine annieXLynxEngine) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(annieXLynxEngine, "annieXLynxEngine");
        Integer numValueOf = null;
        if (LIZIZ().containsKey(bid)) {
            LruCache lruCache = (LruCache) LIZIZ().get(bid);
            if (lruCache != null) {
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieXLynxEngine Count, bid: ");
            sb.append(bid);
            sb.append(", count: ");
            LruCache lruCache2 = (LruCache) LIZIZ().get(bid);
            if (lruCache2 != null) {
                numValueOf = Integer.valueOf(lruCache2.size());
            }
            sb.append(numValueOf);
            hybridLogger.i("AnnieXLynxEngineManager", StringBuilderCache.release(sb), null, null);
        } else {
            LruCache lruCache3 = new LruCache(annieXLynxEngine.LJII);
            lruCache3.put(sessionId, annieXLynxEngine);
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AnnieXLynxEngine Count, bid: ");
            sb2.append(bid);
            sb2.append(", count: ");
            LruCache lruCache4 = (LruCache) LIZIZ().get(bid);
            if (lruCache4 != null) {
                numValueOf = Integer.valueOf(lruCache4.size());
            }
            sb2.append(numValueOf);
            hybridLogger2.i("AnnieXLynxEngineManager", StringBuilderCache.release(sb2), null, null);
            LIZIZ().put(bid, lruCache3);
        }
    }
}
