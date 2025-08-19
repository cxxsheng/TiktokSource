package X;

import com.bytedance.ies.ugc.aweme.dito.utils.DiffResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZD {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZ(JsonElement jsonElement, JsonElement jsonElement2, List<DiffResult> results, String path, JsonElement jsonElement3, JsonElement jsonElement4) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(path, "path");
        if (jsonElement != 0 ? jsonElement2 != null || jsonElement == 0 : jsonElement2 == null) {
            if (!Intrinsics.areEqual(jsonElement, jsonElement2)) {
                Intrinsics.checkNotNull(jsonElement);
                Class<?> cls = jsonElement.getClass();
                Intrinsics.checkNotNull(jsonElement2);
                if (!Intrinsics.areEqual(cls, jsonElement2.getClass())) {
                    ((ArrayList) results).add(new DiffResult("class type diff", jsonElement, jsonElement2, path, jsonElement3, jsonElement4));
                    return false;
                }
                if ((jsonElement instanceof JsonArray) && (jsonElement2 instanceof JsonArray)) {
                    JsonArray jsonArray = (JsonArray) jsonElement;
                    JsonArray jsonArray2 = (JsonArray) jsonElement2;
                    if (jsonArray.size() != jsonArray2.size()) {
                        ((ArrayList) results).add(new DiffResult("array length diff", jsonElement, jsonElement2, path, jsonElement3, jsonElement4));
                        return false;
                    }
                    Iterable<IndexedValue> iterableWithIndex = CollectionsKt___CollectionsKt.withIndex((Iterable) jsonElement);
                    if ((iterableWithIndex instanceof Collection) && ((Collection) iterableWithIndex).isEmpty()) {
                        return true;
                    }
                    for (IndexedValue indexedValue : iterableWithIndex) {
                        JsonElement jsonElement5 = jsonArray.get(indexedValue.getIndex());
                        JsonElement jsonElement6 = jsonArray2.get(indexedValue.getIndex());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(path);
                        sb.append('.');
                        sb.append(indexedValue.getIndex());
                        if (!LIZ(jsonElement5, jsonElement6, results, StringBuilderCache.release(sb), jsonElement, jsonElement2)) {
                            return false;
                        }
                    }
                    return true;
                }
                if ((jsonElement instanceof JsonObject) && (jsonElement2 instanceof JsonObject)) {
                    JsonObject jsonObject = (JsonObject) jsonElement;
                    Set<String> setKeySet = jsonObject.keySet();
                    JsonObject jsonObject2 = (JsonObject) jsonElement2;
                    if (setKeySet.size() != jsonObject2.keySet().size()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("object size diff, ");
                        sb2.append(jsonObject.size());
                        sb2.append(' ');
                        sb2.append(jsonObject2.size());
                        ((ArrayList) results).add(new DiffResult(StringBuilderCache.release(sb2), jsonElement, jsonElement2, path, jsonElement3, jsonElement4));
                        return false;
                    }
                    Intrinsics.checkNotNull(setKeySet);
                    if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                        for (String str : setKeySet) {
                            JsonElement jsonElement7 = jsonObject.get(str);
                            JsonElement jsonElement8 = jsonObject2.get(str);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(path);
                            sb3.append('.');
                            sb3.append(str);
                            if (!LIZ(jsonElement7, jsonElement8, results, StringBuilderCache.release(sb3), jsonElement, jsonElement2)) {
                                return false;
                            }
                        }
                        return true;
                    }
                    return true;
                }
                if ((jsonElement instanceof JsonPrimitive) && (jsonElement2 instanceof JsonPrimitive)) {
                    if (!Intrinsics.areEqual(jsonElement, jsonElement2)) {
                        ((ArrayList) results).add(new DiffResult("primitive type or value diff", jsonElement, jsonElement2, path, jsonElement3, jsonElement4));
                        return false;
                    }
                    return true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("unexpected type: ");
                sb4.append(jsonElement.getClass());
                sb4.append(", ");
                sb4.append(jsonElement2.getClass());
                sb4.append(", ");
                sb4.append(jsonElement);
                sb4.append(", ");
                sb4.append(jsonElement2);
                sb4.append(", ");
                sb4.append(Intrinsics.areEqual(jsonElement, jsonElement2));
                throw new IllegalArgumentException(StringBuilderCache.release(sb4));
            }
            return true;
        }
        ((ArrayList) results).add(new DiffResult("null, not-null diff", jsonElement, jsonElement2, path, jsonElement3, jsonElement4));
        return false;
    }
}
