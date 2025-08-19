package X;

import com.bytedance.android.scope.PerformanceEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21234517wa implements PerformanceEvent {
    public final String LIZ;
    public final long LIZIZ;
    public final Map<PerformanceEvent.Key<?>, Object> LIZJ;

    @Override // com.bytedance.android.scope.PerformanceEvent
    public final String getEventName() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.scope.PerformanceEvent
    public final Map<PerformanceEvent.Key<?>, Object> getEventParams() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.scope.PerformanceEvent
    public final long getTimestamp() {
        return this.LIZIZ;
    }

    public final <T> void LIZ(PerformanceEvent.Key<T> key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ.put(key, t2);
    }

    public C21234517wa(String eventName, long j) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = j;
        this.LIZJ = new LinkedHashMap();
    }
}
