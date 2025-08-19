package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.exception.IllegalOutputParamException;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.IXAssignDir;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0KVV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVV {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static Object LIZIZ(Class cls, Class cls2, Object obj) {
        Object linkedHashMap;
        if (Intrinsics.areEqual(cls2, Object.class) && (obj instanceof IXAssignDir)) {
            return ((IXAssignDir) obj).getValue();
        }
        if ((obj instanceof Integer) || (obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean) || obj == null) {
            return obj;
        }
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            linkedHashMap = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                linkedHashMap.add(LIZIZ(cls, cls2, it.next()));
            }
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), LIZIZ(cls, cls2, entry.getValue()));
            }
        } else {
            if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                return obj;
            }
            XBaseModel xBaseModel = (XBaseModel) cls.cast(obj);
            if (xBaseModel != null) {
                return xBaseModel.convert();
            }
            return null;
        }
        return linkedHashMap;
    }

    public static void LIZ(boolean z, String str, List list, Object obj) throws IllegalOutputParamException {
        if (z) {
            if (obj instanceof Collection) {
                Iterable iterable = (Iterable) obj;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    return;
                }
                for (Object obj2 : iterable) {
                    if (list == null || !(!CollectionsKt___CollectionsKt.contains(list, obj2))) {
                    }
                }
                return;
            }
            if (list == null || !(!CollectionsKt___CollectionsKt.contains(list, obj))) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" is not valid");
            throw new IllegalOutputParamException(StringBuilderCache.release(sb));
        }
    }
}
