package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Cvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333680Cvr {
    public static final LinkedHashMap<String, C334280Cwp> LIZ = new LinkedHashMap<>();

    public static C334280Cwp LIZ(String str) {
        C334280Cwp c334280Cwp;
        if (str == null || (c334280Cwp = LIZ.get(str)) == null) {
            return null;
        }
        return c334280Cwp;
    }

    public static void LIZIZ(String str) {
        Object key;
        LinkedHashMap<String, C334280Cwp> linkedHashMap = LIZ;
        TypeIntrinsics.asMutableMap(linkedHashMap).remove(str);
        if (!linkedHashMap.isEmpty()) {
            Set<Map.Entry<String, C334280Cwp>> setEntrySet = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.lastOrNull(setEntrySet);
            if (entry != null) {
                key = entry.getKey();
            } else {
                key = null;
            }
            Iterator<Map.Entry<String, C334280Cwp>> it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(it.next().getKey(), key) && !it.next().getValue().LIZ) {
                    it.remove();
                }
            }
        }
    }
}
