package X;

import com.bytedance.ies.nle.editor_jni.NLEMonitor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0IV0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IV0 {
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<Long>> LIZ = new ConcurrentHashMap<>();
    public static long LIZIZ;

    public static void LIZ() {
        LIZIZ = System.currentTimeMillis();
        for (Map.Entry<String, CopyOnWriteArrayList<Long>> entry : LIZ.entrySet()) {
            if (entry.getValue().size() > 0) {
                NLEMonitor.LIZ().onEvent(entry.getKey(), 0, "", (long) CollectionsKt___CollectionsKt.averageOfLong(entry.getValue()));
                entry.getValue().clear();
            }
        }
    }
}
