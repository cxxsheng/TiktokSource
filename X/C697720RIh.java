package X;

import android.util.SparseArray;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697720RIh {
    public static final SparseArray<HashMap<String, Object>> LIZ = new SparseArray<>();

    public static void LIZIZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> map = LIZ.get(i);
        if (map != null) {
            map.remove(key);
        }
    }

    public static void LIZ(int i, String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        SparseArray<HashMap<String, Object>> sparseArray = LIZ;
        if (sparseArray.get(i) == null) {
            sparseArray.put(i, new HashMap<>());
        }
        HashMap<String, Object> map = sparseArray.get(i);
        Intrinsics.checkNotNullExpressionValue(map, "get(...)");
        map.put(key, obj);
    }
}
