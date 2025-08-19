package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.als.monitor.ComponentLifecycle;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882930yzQ {
    public final LogicComponent<?> LIZ;
    public final HashMap<ComponentLifecycle, Long> LIZIZ;
    public long LIZJ;

    public C1882930yzQ(LogicComponent<?> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = new HashMap<>();
    }

    public final void LIZ(LogicComponent<?> component, ComponentLifecycle lifecycle, long j) {
        if (this.LIZIZ.get(lifecycle) == null) {
            this.LIZIZ.put(lifecycle, Long.valueOf(j));
        }
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Function3<? super LogicComponent<?>, ? super ComponentLifecycle, ? super Long, Unit> function3 = C1882920yzP.LIZ;
        if (function3 != null) {
            function3.invoke(component, lifecycle, Long.valueOf(j));
        }
    }
}
