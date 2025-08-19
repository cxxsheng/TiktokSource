package X;

import androidx.core.view.ViewCompat;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611810NsO {
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, Integer>> LIZ = new ConcurrentHashMap<>();

    public static int LIZ(String scene, String uniqueId) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        ConcurrentHashMap<String, ConcurrentHashMap<String, Integer>> concurrentHashMap = LIZ;
        ConcurrentHashMap<String, Integer> concurrentHashMap2 = concurrentHashMap.get(scene);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(scene, concurrentHashMap2);
        }
        Integer num = concurrentHashMap2.get(uniqueId);
        if (num != null) {
            return num.intValue();
        }
        int iGenerateViewId = ViewCompat.generateViewId();
        concurrentHashMap2.put(uniqueId, Integer.valueOf(iGenerateViewId));
        return iGenerateViewId;
    }
}
