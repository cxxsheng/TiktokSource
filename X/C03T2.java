package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceResultUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.03T2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03T2 implements InterfaceC888303Sk<Map<String, ? extends Map<String, ? extends Object>>> {
    public final C03TG[] LIZ;
    public final CopyOnWriteArrayList<C809502zC> LIZIZ;
    public final ConcurrentHashMap<String, InterfaceC888203Sj<Map<String, Map<String, Object>>>> LIZJ;

    @Override // X.InterfaceC888303Sk
    public final List<C809502zC> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC888303Sk
    public final Collection<InterfaceC888203Sj<Map<String, ? extends Map<String, ? extends Object>>>> LIZIZ() {
        Collection<InterfaceC888203Sj<Map<String, Map<String, Object>>>> collectionValues = this.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    @Override // X.InterfaceC888303Sk
    public final InterfaceC888203Sj<Map<String, ? extends Map<String, ? extends Object>>> LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZJ.get(name);
    }

    public C03T2(C03TG[] config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        CopyOnWriteArrayList<C809502zC> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (final C03TG c03tg : config) {
            copyOnWriteArrayList.add(new C809502zC(c03tg.LIZLLL(), new C036U() { // from class: X.03T3
                @Override // X.C036U
                public final Object LIZ(Object obj, Object obj2) {
                    return obj2 != null ? obj2 : obj;
                }

                @Override // X.C036U
                public final Object LIZIZ(Aweme aweme, String tab) {
                    Map<String, Map<String, Object>> mapLIZIZ;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Lazy lazy = SequenceResultUtil.LIZ;
                    InterfaceC888203Sj<Map<String, Map<String, Object>>> interfaceC888203Sj = this.LIZ.LIZJ.get(c03tg.LIZLLL());
                    if (interfaceC888203Sj == null || (mapLIZIZ = interfaceC888203Sj.LIZIZ(aweme.getAid())) == null || mapLIZIZ.isEmpty()) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = mapLIZIZ.keySet().iterator();
                    while (it.hasNext()) {
                        Map<String, Object> map = mapLIZIZ.get(it.next());
                        if (map != null) {
                            arrayList.add(new JSONObject(map));
                        }
                    }
                    return new JSONArray((Collection) arrayList);
                }
            }));
        }
        this.LIZIZ = copyOnWriteArrayList;
        ConcurrentHashMap<String, InterfaceC888203Sj<Map<String, Map<String, Object>>>> concurrentHashMap = new ConcurrentHashMap<>();
        for (C03TG c03tg2 : this.LIZ) {
            concurrentHashMap.put(c03tg2.LIZLLL(), new C03TI(c03tg2));
        }
        this.LIZJ = concurrentHashMap;
    }
}
