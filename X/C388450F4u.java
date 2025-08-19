package X;

import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388450F4u implements Function3<InterfaceC386700EzB<ToggleableState>, C0F5S, Integer, InterfaceC386160EyJ<Float>> {
    public static final C388450F4u a = new C388450F4u();

    @Override // kotlin.jvm.functions.Function3
    public final InterfaceC386160EyJ<Float> invoke(InterfaceC386700EzB<ToggleableState> interfaceC386700EzB, C0F5S c0f5s, Integer num) {
        InterfaceC386160EyJ<Float> interfaceC386160EyJLIZJ;
        InterfaceC386700EzB<ToggleableState> animateFloat = interfaceC386700EzB;
        C0F5S c0f5s2 = c0f5s;
        num.intValue();
        Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
        c0f5s2.LJIILJJIL(-1977771509);
        ToggleableState toggleableStateLIZ = animateFloat.LIZ();
        ToggleableState toggleableState = ToggleableState.Off;
        if (toggleableStateLIZ == toggleableState) {
            interfaceC386160EyJLIZJ = new C386130EyG<>(0);
        } else if (animateFloat.LIZJ() == toggleableState) {
            interfaceC386160EyJLIZJ = new C386130EyG<>(100);
        } else {
            interfaceC386160EyJLIZJ = C386030Ey6.LIZJ(100, 0, null, 6);
        }
        c0f5s2.LJJIJIIJI();
        return interfaceC386160EyJLIZJ;
    }
}
