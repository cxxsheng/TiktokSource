package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20665115mw {
    public final HashMap<String, Long> LIZ;
    public final HashMap<String, Long> LIZIZ;
    public final String LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final String LJ;

    public final void LIZLLL() {
        HashMap map = new HashMap();
        for (Map.Entry<String, Long> entry : this.LIZIZ.entrySet()) {
            map.put(entry.getKey(), String.valueOf(entry.getValue().longValue()));
        }
        for (Map.Entry<String, String> entry2 : this.LIZLLL.entrySet()) {
            map.put(entry2.getKey(), entry2.getValue());
        }
        String eventName = this.LIZJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C20665215mx c20665215mx = new C20665215mx(eventName);
        c20665215mx.LIZIZ.putAll(map);
        c20665215mx.LJI();
        this.LIZIZ.clear();
        this.LIZLLL.clear();
        this.LIZ.clear();
        Log log = Log.INSTANCE;
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportEventAndClearCache,");
        sb.append(this.LIZJ);
        log.d(str, StringBuilderCache.release(sb));
    }

    public final void LIZ(Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        for (Map.Entry<String, String> entry : logMap.entrySet()) {
            this.LIZLLL.put(entry.getKey(), entry.getValue());
        }
        Log.INSTANCE.d(this.LJ, "appendLogExtra");
    }

    public final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ.put(name, Long.valueOf(System.currentTimeMillis()));
        Log log = Log.INSTANCE;
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beginMetric,");
        sb.append(name);
        log.d(str, StringBuilderCache.release(sb));
    }

    public final void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Long lRemove = this.LIZ.remove(name);
        if (lRemove != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
            if (jCurrentTimeMillis > 0) {
                this.LIZIZ.put(name, Long.valueOf(jCurrentTimeMillis));
            }
            Log log = Log.INSTANCE;
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("endMetric,");
            sb.append(name);
            log.d(str, StringBuilderCache.release(sb));
        }
    }

    public C20665115mw(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap<String, Long> map = new HashMap<>();
        this.LIZ = map;
        HashMap<String, Long> map2 = new HashMap<>();
        this.LIZIZ = map2;
        this.LIZJ = "";
        HashMap<String, String> map3 = new HashMap<>();
        this.LIZLLL = map3;
        this.LJ = "ECShareDurationMonitor";
        this.LIZJ = eventName;
        map.clear();
        map2.clear();
        map3.clear();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("constructor(eventName: String),");
        sb.append(eventName);
        log.d("ECShareDurationMonitor", StringBuilderCache.release(sb));
    }
}
