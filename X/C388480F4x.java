package X;

import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS117S0110000_1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* renamed from: X.0F4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388480F4x {
    public static final InterfaceC387190Ezy LIZ(C387180Ezx c387180Ezx, boolean z, InterfaceC370670EYk interfaceC370670EYk, boolean z2, C393320FNn c393320FNn, Function1 function1) {
        ToggleableState toggleableState;
        Function1<C387140Ezt, Unit> function12 = InspectableValueKt.LIZ;
        C387180Ezx c387180Ezx2 = InterfaceC387190Ezy.LIZ;
        if (z) {
            toggleableState = ToggleableState.On;
        } else {
            toggleableState = ToggleableState.Off;
        }
        return InspectableValueKt.LIZ(c387180Ezx, function12, LIZIZ(c387180Ezx2, toggleableState, interfaceC370670EYk, z2, c393320FNn, new ALambdaS117S0110000_1(function1, (Function1<? super Boolean, Unit>) z, false)));
    }

    public static final InterfaceC387190Ezy LIZIZ(C387180Ezx c387180Ezx, ToggleableState toggleableState, InterfaceC370670EYk interfaceC370670EYk, boolean z, C393320FNn c393320FNn, Function0 function0) {
        return InspectableValueKt.LIZ(c387180Ezx, InspectableValueKt.LIZ, C388890F6m.LIZ(C387080Ezn.LIZ(InterfaceC387190Ezy.LIZ, interfaceC370670EYk, null, z, null, c393320FNn, function0), new ALambdaS892S0100000_8(toggleableState, 36)));
    }
}
