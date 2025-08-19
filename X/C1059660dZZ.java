package X;

import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059660dZZ {
    public final FastSafeIterableMap<Consumer<InterfaceC1042890d8W>, Consumer<InterfaceC1042890d8W>> LIZ = new FastSafeIterableMap<>();
    public final FastSafeIterableMap<Function<InterfaceC1042890d8W, Object>, Function<InterfaceC1042890d8W, Object>> LIZIZ = new FastSafeIterableMap<>();

    public final void LIZ(C1059720dZf observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.LIZ.contains(observer)) {
            this.LIZ.LIZ(observer, observer);
        }
    }

    public final void LIZIZ(C1059700dZd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.LIZIZ.contains(observer)) {
            this.LIZIZ.LIZ(observer, observer);
        }
    }

    public final void LIZJ(AbstractC1042870d8U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Map.Entry<Consumer<InterfaceC1042890d8W>, Consumer<InterfaceC1042890d8W>>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getValue().accept(event);
        }
    }

    public final Object LIZLLL(AbstractC1042870d8U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<Map.Entry<Function<InterfaceC1042890d8W, Object>, Function<InterfaceC1042890d8W, Object>>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Object objApply = it.next().getValue().apply(event);
            if (objApply != null && !Intrinsics.areEqual(objApply, Boolean.FALSE)) {
                return objApply;
            }
        }
        return null;
    }
}
