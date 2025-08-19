package X;

import com.bytedance.android.ec.window.base.shop.PrefetchScene;
import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import io.reactivex.subjects.ReplaySubject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Noq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609610Noq {
    public static final ConcurrentHashMap<PrefetchScene, ConcurrentHashMap<WindowPrefetchJobKey<?>, AbstractC1633080sUR<?>>> LIZ = new ConcurrentHashMap<>();

    public static AbstractC1633080sUR LIZIZ(PrefetchScene scene, WindowPrefetchJobKey windowPrefetchJobKey) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (windowPrefetchJobKey == null) {
            return null;
        }
        ConcurrentHashMap<PrefetchScene, ConcurrentHashMap<WindowPrefetchJobKey<?>, AbstractC1633080sUR<?>>> concurrentHashMap = LIZ;
        ConcurrentHashMap<WindowPrefetchJobKey<?>, AbstractC1633080sUR<?>> concurrentHashMap2 = concurrentHashMap.get(scene);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(scene, concurrentHashMap2);
        }
        AbstractC1633080sUR<?> abstractC1633080sURRemove = concurrentHashMap2.remove(windowPrefetchJobKey);
        if (!(abstractC1633080sURRemove instanceof AbstractC1633080sUR)) {
            return null;
        }
        return abstractC1633080sURRemove;
    }

    public static void LIZ(PrefetchScene scene, WindowPrefetchJobKey key, ReplaySubject subject) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(subject, "subject");
        ConcurrentHashMap<PrefetchScene, ConcurrentHashMap<WindowPrefetchJobKey<?>, AbstractC1633080sUR<?>>> concurrentHashMap = LIZ;
        ConcurrentHashMap<WindowPrefetchJobKey<?>, AbstractC1633080sUR<?>> concurrentHashMap2 = concurrentHashMap.get(scene);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(scene, concurrentHashMap2);
        }
        concurrentHashMap2.put(key, subject);
    }
}
