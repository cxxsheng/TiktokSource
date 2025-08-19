package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC440701go {
    public final HashMap<Integer, LinkedHashMap<String, Pair<String, Long>>> LIZ = new HashMap<>(6);

    public abstract Set<Integer> LIZIZ();

    public final void LIZ(Object obj) {
        if (obj == null) {
            return;
        }
        if (this.LIZ.isEmpty() || this.LIZ.size() != LIZIZ().size()) {
            Iterator<T> it = LIZIZ().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                this.LIZ.put(Integer.valueOf(iIntValue), new LinkedHashMap<>(iIntValue + 1));
            }
        }
        String string = obj.toString();
        Set<Integer> setKeySet = this.LIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Integer num : setKeySet) {
            LinkedHashMap<String, Pair<String, Long>> linkedHashMap = this.LIZ.get(num);
            if (linkedHashMap != null) {
                Pair<String, Long> pair = linkedHashMap.get(string);
                if (pair != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jLongValue = jCurrentTimeMillis - pair.getSecond().longValue();
                    linkedHashMap.remove(string);
                    linkedHashMap.put(string, new Pair<>(string, Long.valueOf(jCurrentTimeMillis)));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache_");
                    sb.append(num.intValue());
                    C1002310c54.LIZJ("REPEAT_ENTER_MOB", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, C440801gp.LIZJ), TuplesKt.to("type", StringBuilderCache.release(sb)), TuplesKt.to("interval_time", String.valueOf(jLongValue))));
                } else {
                    linkedHashMap.put(string, new Pair<>(string, Long.valueOf(System.currentTimeMillis())));
                    if (linkedHashMap.size() > num.intValue()) {
                        Set<String> setKeySet2 = linkedHashMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(setKeySet2);
                        if (objFirstOrNull == null) {
                            objFirstOrNull = "";
                        }
                        linkedHashMap.remove(objFirstOrNull);
                    }
                }
            }
        }
    }
}
