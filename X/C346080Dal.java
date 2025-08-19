package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346080Dal {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(ITracePoint iTracePoint, final AbstractC351290DjA ds) {
        Intrinsics.checkNotNullParameter(iTracePoint, "<this>");
        Intrinsics.checkNotNullParameter(ds, "ds");
        C346070Dak c346070Dak = C346070Dak.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iTracePoint.getClass());
        sb.append('_');
        sb.append(iTracePoint.hashCode());
        final String k = StringBuilderCache.release(sb);
        c346070Dak.getClass();
        Intrinsics.checkNotNullParameter(k, "k");
        C346090Dam<InterfaceC351220Dj3<?, ?>> c346090Dam = c346070Dak.LIZ;
        c346090Dam.getClass();
        ConcurrentHashMap<String, WeakReference<InterfaceC351220Dj3<?, ?>>> concurrentHashMap = c346090Dam.LIZ;
        final ReferenceQueue<InterfaceC351220Dj3<?, ?>> referenceQueue = c346090Dam.LIZIZ;
        concurrentHashMap.put(k, new WeakReference<V>(k, ds, referenceQueue) { // from class: X.0Dan
            public final K LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(ds, referenceQueue);
                Intrinsics.checkNotNullParameter(referenceQueue, "q");
                this.LIZ = k;
            }
        });
    }
}
