package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ej3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103980ej3 {
    public static final ConcurrentHashMap<String, InterfaceC1103990ej4> LIZ = new ConcurrentHashMap<>();

    public static InterfaceC1103990ej4 LIZ(String taskTypeKey) {
        Intrinsics.checkNotNullParameter(taskTypeKey, "taskTypeKey");
        return LIZ.get(taskTypeKey);
    }

    public static boolean LIZIZ(String taskTypeKey, InterfaceC1103990ej4 handler) {
        boolean z;
        Intrinsics.checkNotNullParameter(taskTypeKey, "taskTypeKey");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ConcurrentHashMap<String, InterfaceC1103990ej4> concurrentHashMap = LIZ;
        synchronized (concurrentHashMap) {
            if (concurrentHashMap.containsKey(taskTypeKey)) {
                z = false;
            } else {
                handler.init();
                concurrentHashMap.put(taskTypeKey, handler);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register handler for task ");
                sb.append(taskTypeKey);
                sb.append(" success");
                ALog.d("TaskHandlerManager", StringBuilderCache.release(sb));
                z = true;
            }
        }
        return z;
    }
}
