package X;

import com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ZEW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0ZEg] */
    public static final void LIZ(CachalotContext cachalotContext, Object value) {
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZLLL = cachalotContext.LIZLLL(C900510ZEg.class);
        objectRef.element = LIZLLL;
        if (LIZLLL == 0) {
            objectRef.element = new C900510ZEg();
            cachalotContext.LIZIZ(C900510ZEg.class, new ALambdaS852S0100000_21(objectRef, (Ref.ObjectRef<C900510ZEg>) 1127));
        }
        C900510ZEg c900510ZEg = (C900510ZEg) objectRef.element;
        c900510ZEg.getClass();
        ((HashMap) c900510ZEg.LIZ).put("log_pb", value);
    }

    public static final void LIZIZ(BaseMonitorEvent<?> baseMonitorEvent, CachalotContext cachalotContext) {
        C900510ZEg c900510ZEg;
        Intrinsics.checkNotNullParameter(baseMonitorEvent, "<this>");
        if (cachalotContext != null && (c900510ZEg = (C900510ZEg) cachalotContext.LIZLLL(C900510ZEg.class)) != null) {
            Map<String, Object> mapUnmodifiableMap = Collections.unmodifiableMap(c900510ZEg.LIZ);
            Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "getAll(...)");
            baseMonitorEvent.LJ = mapUnmodifiableMap;
            Intrinsics.checkNotNull(baseMonitorEvent, "null cannot be cast to non-null type T of com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent");
        }
    }
}
