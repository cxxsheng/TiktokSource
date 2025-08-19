package X;

import com.bytedance.ies.xbridge.model.idl.IDLXDynamic;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600702Fu {
    @JvmStatic
    public static final JSONArray LIZ(List<?> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONArray jSONArray = new JSONArray();
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(source);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Object objLIZ : listFilterNotNull) {
            if (!(objLIZ instanceof Integer) && !(objLIZ instanceof Long) && !(objLIZ instanceof String) && !(objLIZ instanceof Boolean) && !(objLIZ instanceof Double)) {
                objLIZ = objLIZ instanceof List ? LIZ((List) objLIZ) : objLIZ instanceof Map ? LIZIZ((Map) objLIZ) : objLIZ instanceof IDLXDynamic ? C600902Fw.LIZIZ((IDLXDynamic) objLIZ) : objLIZ instanceof XBaseModel ? ((XBaseModel) objLIZ).toJSON() : null;
            }
            arrayList.add(objLIZ);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                jSONArray.put(next);
            }
        }
        return jSONArray;
    }

    @JvmStatic
    public static final JSONObject LIZIZ(Map<?, ?> source) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(source.size());
        for (Map.Entry<?, ?> entry : source.entrySet()) {
            Object value = entry.getValue();
            Object key = entry.getKey();
            if (!(value instanceof Integer) && !(value instanceof Long) && !(value instanceof String) && !(value instanceof Boolean) && !(value instanceof Double)) {
                value = value instanceof List ? LIZ((List) value) : value instanceof Map ? LIZIZ((Map) value) : value instanceof IDLXDynamic ? C600902Fw.LIZIZ((IDLXDynamic) value) : value instanceof XBaseModel ? ((XBaseModel) value).toJSON() : null;
            }
            arrayList.add(TuplesKt.to(key, value));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.getFirst();
            if (first != null && (first instanceof String)) {
                jSONObject.put((String) first, pair.getSecond());
            }
        }
        return jSONObject;
    }
}
