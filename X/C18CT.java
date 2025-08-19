package X;

import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdkapi.service.IPerformanceEventKitService;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18CT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CT implements IPerformanceEventKitService {
    @Override // com.bytedance.android.livesdkapi.service.IPerformanceEventKitService
    public final void trigger(String event, Object obj) {
        Intrinsics.checkNotNullParameter(event, "event");
        ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
        if (C18CU.LIZIZ.LIZ()) {
            Lazy<List<EventType<? extends Object>>> lazy = EventType.LIZIZ;
            EventType<?> eventType = EventType.LIZJ.getValue().get(event);
            if (eventType != null) {
                C18CU.LIZ(eventType, obj);
            }
        }
    }
}
