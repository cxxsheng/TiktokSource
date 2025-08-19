package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.layout.CircleDependException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C804602yP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Map map, ElementType elementType, ElementType elementType2) {
        List list = (List) ((LinkedHashMap) map).get(elementType);
        if (list == null) {
            return false;
        }
        if (list.contains(elementType2)) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (LIZ(map, (ElementType) it.next(), elementType2)) {
                return true;
            }
        }
        return false;
    }

    public static void LIZJ(Map map, Map map2, ElementType elementType) {
        int iIntValue;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        Integer num = (Integer) linkedHashMap.get(elementType);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (!map2.containsKey(elementType)) {
            map2.put(elementType, Integer.valueOf(iIntValue));
        }
        List<ElementType> list = (List) ((LinkedHashMap) map).get(elementType);
        if (list != null) {
            for (ElementType elementType2 : list) {
                if (map2.containsKey(elementType2)) {
                    Object obj = linkedHashMap.get(elementType2);
                    Intrinsics.checkNotNull(obj);
                    if (iIntValue >= ((Number) obj).intValue()) {
                        map2.put(elementType2, Integer.valueOf(iIntValue + 1));
                        LIZJ(map, map2, elementType2);
                    }
                } else {
                    map2.put(elementType2, Integer.valueOf(iIntValue + 1));
                    LIZJ(map, map2, elementType2);
                }
            }
        }
    }

    public static void LIZIZ(Map map, Map map2, ElementType elementType, ElementType elementType2) {
        if (!LIZ(map, elementType2, elementType)) {
            if (LIZ(map, elementType, elementType2)) {
                return;
            }
            if (!map.containsKey(elementType)) {
                map.put(elementType, new ArrayList());
            }
            List list = (List) ((LinkedHashMap) map).get(elementType);
            if (list != null) {
                list.add(elementType2);
            }
            LIZJ(map, map2, elementType);
            return;
        }
        throw new CircleDependException("发现了循环依赖");
    }
}
