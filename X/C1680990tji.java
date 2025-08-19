package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680990tji<K, V> extends QLiveData<Map<K, ? extends V>> {
    public static final /* synthetic */ int LIZIZ = 0;
    public Map<K, V> LIZ;

    public C1680990tji() {
        setValue(MapsKt__MapsKt.emptyMap());
    }

    public final V LIZ(K k) {
        Map<K, V> map = this.LIZ;
        if (map != null) {
            return map.get(k);
        }
        return null;
    }

    public static void LIZIZ(C1680990tji c1680990tji, Object obj, Object obj2) {
        Map<K, V> linkedHashMap;
        Map<K, V> map = c1680990tji.LIZ;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put(obj, obj2);
        Map<K, V> map2 = c1680990tji.LIZ;
        AFLambdaS331S0000000_33 aFLambdaS331S0000000_33 = AFLambdaS331S0000000_33.get$arr$(9);
        if (map2 != null && linkedHashMap.size() == map2.size()) {
            for (Map.Entry<K, V> entry : map2.entrySet()) {
                if (!Intrinsics.areEqual(linkedHashMap.get(entry.getKey()), entry.getValue())) {
                }
            }
            aFLambdaS331S0000000_33.invoke();
            return;
        }
        c1680990tji.LIZ = linkedHashMap;
        c1680990tji.postValue(linkedHashMap);
    }
}
