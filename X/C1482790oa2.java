package X;

import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.config.PrerenderConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oa2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482790oa2 {
    public final String LIZ;
    public final C1483000oaN LIZIZ;
    public final C1429820nCb LIZJ;
    public final C1429920nCl LIZLLL;
    public final PrerenderConfig LJ;

    public final void LIZ() {
        Iterator it;
        ConcurrentHashMap<String, C1483070oaU> concurrentHashMap = C1482800oa3.LIZLLL;
        if (concurrentHashMap.get(this.LIZ) != null) {
            Intrinsics.checkNotNull(concurrentHashMap.get(this.LIZ));
            return;
        }
        List<String> list = C1482800oa3.LJFF;
        if (!list.contains(this.LIZ)) {
            list.add(this.LIZ);
        }
        final String str = this.LIZ;
        AnnieBizConfig annieBizConfig = new AnnieBizConfig(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
        new Object(str) { // from class: X.0oaU
            {
                Intrinsics.checkNotNullParameter(str, "bizKey");
            }
        };
        C1482800oa3.LIZJ.put(this.LIZ, annieBizConfig);
        Map<String, Map<String, InterfaceC1483130oaa>> map = C1482900oaD.LIZ;
        synchronized (map) {
            Map map2 = (Map) ((LinkedHashMap) map).get(this.LIZ);
            if (map2 != null && (it = map2.entrySet().iterator()) != null) {
                while (it.hasNext()) {
                    ((InterfaceC1483130oaa) ((Map.Entry) it.next()).getValue()).LIZ();
                }
            }
        }
    }

    public C1482790oa2(String bizKey) {
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        this.LIZ = bizKey;
        this.LIZIZ = new C1483000oaN();
        this.LIZJ = new C1429820nCb(0);
        this.LIZLLL = new C1429920nCl(0);
        this.LJ = new PrerenderConfig();
    }
}
