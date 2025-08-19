package X;

import com.google.gson.JsonObject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972520bJ1 {
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<JsonObject>> LIZ = new ConcurrentHashMap<>();

    public final void LIZ(JsonObject element, String key) {
        CopyOnWriteArrayList<JsonObject> copyOnWriteArrayListPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        CopyOnWriteArrayList<JsonObject> copyOnWriteArrayList = this.LIZ.get(key);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = this.LIZ.putIfAbsent(key, (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        copyOnWriteArrayList.add(element);
    }
}
