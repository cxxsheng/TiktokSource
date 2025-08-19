package X;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Jkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505060Jkb {
    public static final boolean LIZ(Map<String, C526220Kdd> map) {
        if (map == null || map.size() <= 1) {
            return false;
        }
        if (map.keySet().contains("全部") && map.size() <= 2) {
            return false;
        }
        return true;
    }

    public static final Map<String, C526220Kdd> LIZIZ(Map<String, ? extends Pair<String, ? extends List<MyMediaModel>>> map) {
        Object next;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Pair<String, ? extends List<MyMediaModel>>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null && !StringsKt__StringsKt.isBlank(key) && (!entry.getValue().getSecond().isEmpty())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            String str = (String) entry2.getKey();
            Iterator it = ((Iterable) ((Pair) entry2.getValue()).getSecond()).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(String.valueOf(((MediaModel) next).getId()), ((Pair) entry2.getValue()).getFirst())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            linkedHashMap2.put(key2, new C526220Kdd(str, (MyMediaModel) next, (List) ((Pair) entry2.getValue()).getSecond()));
        }
        return linkedHashMap2;
    }
}
