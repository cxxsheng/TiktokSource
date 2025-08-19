package X;

import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.view.render.controller.common.YataViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IteratorsJVMKt;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829950xby {
    public final ConcurrentHashMap<String, LinkedHashSet<InterfaceC1829780xbh>> LIZ = new ConcurrentHashMap<>();
    public final HashMap<String, AbstractC1829870xbq<?>> LIZIZ = new HashMap<>();
    public final InterfaceC1829970xc0 LIZJ;

    public C1829950xby(InterfaceC1829970xc0 interfaceC1829970xc0) {
        this.LIZJ = interfaceC1829970xc0;
    }

    public final void LIZ(String str, AbstractC1829870xbq<?> abstractC1829870xbq) {
        this.LIZIZ.put(str, abstractC1829870xbq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(YataStoreData yataStoreData, Map map, C1829960xbz c1829960xbz) {
        String strLIZIZ;
        String lowerCase;
        C363290E6a c363290E6aLJIIJJI;
        String strLJI;
        Strategy strategy = yataStoreData.LIZJ;
        c1829960xbz.LIZJ(C0E7I.LIZ);
        Iterator<Map.Entry<String, LinkedHashSet<InterfaceC1829780xbh>>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            List<C0E77> list = (List) entry.getValue();
            ConcurrentHashMap<String, LinkedHashSet<InterfaceC1829780xbh>> concurrentHashMap = this.LIZ;
            HashSet linkedHashSet = (HashSet) concurrentHashMap.get(key);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                concurrentHashMap.put(key, linkedHashSet);
            }
            for (C0E77 c0e77 : list) {
                if (c0e77.LJIIJJI() == null) {
                    YataErrorManager yataErrorManagerLIZLLL = this.LIZJ.getInstance().LIZLLL();
                    C363660E7l c363660E7l = new C363660E7l(1401, "PROTOCOL_CONTAINER_ERROR");
                    c363660E7l.LIZ("container_is_null");
                    c363660E7l.LJII(c0e77.LJIJ());
                    c363660E7l.LJIIIIZZ("strategy", strategy.getMode());
                    c363660E7l.LJIIIZ = true;
                    c363660E7l.LJIIJ = "找不到对应的container数据";
                    yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
                } else {
                    C363290E6a c363290E6aLJIIJJI2 = c0e77.LJIIJJI();
                    if (c363290E6aLJIIJJI2 != null && (strLIZIZ = c363290E6aLJIIJJI2.LIZIZ()) != null && strLIZIZ.length() != 0) {
                        C363290E6a c363290E6aLJIIJJI3 = c0e77.LJIIJJI();
                        if (c363290E6aLJIIJJI3 != null) {
                            String strLIZIZ2 = c363290E6aLJIIJJI3.LIZIZ();
                            Locale locale = Locale.ROOT;
                            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                            lowerCase = strLIZIZ2.toLowerCase(locale);
                            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        } else {
                            lowerCase = null;
                        }
                        if (Intrinsics.areEqual(lowerCase, "slice") && ((c363290E6aLJIIJJI = c0e77.LJIIJJI()) == null || (strLJI = c363290E6aLJIIJJI.LJI()) == null || strLJI.length() == 0)) {
                            YataErrorManager yataErrorManagerLIZLLL2 = this.LIZJ.getInstance().LIZLLL();
                            C363660E7l c363660E7l2 = new C363660E7l(1401, "PROTOCOL_CONTAINER_ERROR");
                            c363660E7l2.LIZ("container_url_is_empty");
                            c363660E7l2.LJII(c0e77.LJIJ());
                            c363660E7l2.LJIIIIZZ("strategy", strategy.getMode());
                            c363660E7l2.LJIIIZ = true;
                            c363660E7l2.LJIIJ = "节点对应的container.url为空";
                            yataErrorManagerLIZLLL2.LIZIZ(c363660E7l2);
                        } else {
                            linkedHashSet.add(new YataViewHolder(this.LIZJ, c0e77));
                        }
                    } else {
                        YataErrorManager yataErrorManagerLIZLLL3 = this.LIZJ.getInstance().LIZLLL();
                        C363660E7l c363660E7l3 = new C363660E7l(1401, "PROTOCOL_CONTAINER_ERROR");
                        c363660E7l3.LIZ("container_type_is_empty");
                        c363660E7l3.LJII(c0e77.LJIJ());
                        c363660E7l3.LJIIIIZZ("strategy", strategy.getMode());
                        c363660E7l3.LJIIIZ = true;
                        c363660E7l3.LJIIJ = "节点对应的container.type为空";
                        yataErrorManagerLIZLLL3.LIZIZ(c363660E7l3);
                    }
                }
            }
        }
        Enumeration<String> enumerationKeys = this.LIZ.keys();
        Intrinsics.checkExpressionValueIsNotNull(enumerationKeys, "containerSourceMap.keys()");
        Iterator it2 = CollectionsKt__IteratorsJVMKt.iterator(enumerationKeys);
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (this.LIZIZ.get(str) == null) {
                YataErrorManager yataErrorManagerLIZLLL4 = this.LIZJ.getInstance().LIZLLL();
                C363660E7l c363660E7l4 = new C363660E7l(3101, "VIEW_POSITION_CONTAINER_NOT_FOUND");
                c363660E7l4.LIZJ();
                c363660E7l4.LIZ("observer_is_null");
                c363660E7l4.LJIIIIZZ("strategy", strategy.getMode());
                c363660E7l4.LJIIIIZZ("position", str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("渲染引擎异常 容器 ");
                sb.append(str);
                sb.append(" 的observer丢失");
                String strRelease = StringBuilderCache.release(sb);
                c363660E7l4.LJIIIZ = true;
                c363660E7l4.LJIIJ = strRelease;
                yataErrorManagerLIZLLL4.LIZIZ(c363660E7l4);
            }
        }
        for (Map.Entry<String, AbstractC1829870xbq<?>> entry2 : this.LIZIZ.entrySet()) {
            String key2 = entry2.getKey();
            AbstractC1829870xbq<?> value = entry2.getValue();
            LinkedHashSet<InterfaceC1829780xbh> linkedHashSet2 = this.LIZ.get(key2);
            if (linkedHashSet2 == null) {
                linkedHashSet2 = new LinkedHashSet<>();
            }
            ALambdaS281S0300000_7 aLambdaS281S0300000_7 = new ALambdaS281S0300000_7(this, c1829960xbz, yataStoreData, 3);
            if (!Intrinsics.areEqual(key2, "body")) {
                aLambdaS281S0300000_7 = null;
            }
            value.LIZLLL(yataStoreData, linkedHashSet2, aLambdaS281S0300000_7);
        }
        c1829960xbz.LIZ(C0E7I.LIZ);
    }
}
