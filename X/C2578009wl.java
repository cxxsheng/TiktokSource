package X;

import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* renamed from: X.09wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2578009wl {
    public static final String LIZ(String str) {
        if (str != null && str.length() != 0) {
            return str;
        }
        return null;
    }

    public static final List LJ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            return arrayList;
        }
        return null;
    }

    public static final Map LJFF(Map map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(String.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
            }
            return MapsKt__MapsKt.toMutableMap(linkedHashMap);
        }
        return null;
    }

    public static final String LIZLLL(Long l, String str) {
        return UserIdCompat.Companion.userId(l, str);
    }

    public static final void LIZIZ(String value, MutablePropertyReference0Impl uid, MutablePropertyReference0Impl uidString) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        uid.set(Long.valueOf(KtExtFunsKt.parseLong(value)));
        uidString.set(value);
    }

    public static final void LIZJ(Map map, MutablePropertyReference0Impl uidMap, MutablePropertyReference0Impl uidStringMap) {
        Map mutableMap;
        Intrinsics.checkNotNullParameter(uidMap, "uidMap");
        Intrinsics.checkNotNullParameter(uidStringMap, "uidStringMap");
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(Long.valueOf(KtExtFunsKt.parseLong((String) entry.getKey())), entry.getValue());
            }
            mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        } else {
            mutableMap = null;
        }
        uidMap.set(mutableMap);
        uidStringMap.set(map);
    }
}
