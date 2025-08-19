package X;

import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchTask;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563980qgz {
    public static final ConcurrentHashMap<String, PrefetchTask> LIZ = new ConcurrentHashMap<>(16);
    public static final Object LIZIZ = new Object();

    public static void LIZ(PrefetchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        synchronized (LIZIZ) {
            LIZ.remove(request.LJIIJJI);
        }
    }

    public static void LIZIZ(PrefetchRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        synchronized (LIZIZ) {
            PrefetchTask prefetchTaskRemove = LIZ.remove(request.LJIIJJI);
            if (prefetchTaskRemove != null) {
                prefetchTaskRemove.LIZ();
            }
        }
    }
}
