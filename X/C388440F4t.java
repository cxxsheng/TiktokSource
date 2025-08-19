package X;

import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388440F4t implements Function3<InterfaceC386700EzB<ToggleableState>, C0F5S, Integer, InterfaceC386160EyJ<Float>> {
    public static final C388440F4t a = new C388440F4t();

    @Override // kotlin.jvm.functions.Function3
    public final InterfaceC386160EyJ<Float> invoke(InterfaceC386700EzB<ToggleableState> interfaceC386700EzB, C0F5S c0f5s, Integer num) {
        InterfaceC386160EyJ<Float> interfaceC386160EyJLIZIZ;
        InterfaceC386700EzB<ToggleableState> animateFloat = interfaceC386700EzB;
        C0F5S c0f5s2 = c0f5s;
        num.intValue();
        Intrinsics.checkNotNullParameter(animateFloat, "$this$animateFloat");
        c0f5s2.LJIILJJIL(1037802690);
        ToggleableState toggleableStateLIZ = animateFloat.LIZ();
        ToggleableState toggleableState = ToggleableState.Off;
        if (toggleableStateLIZ == toggleableState) {
            interfaceC386160EyJLIZIZ = C386030Ey6.LIZJ(100, 0, null, 6);
        } else if (animateFloat.LIZJ() == toggleableState) {
            interfaceC386160EyJLIZIZ = new C386130EyG<>(100);
        } else {
            interfaceC386160EyJLIZIZ = C386030Ey6.LIZIZ(0.0f, 0.0f, null, 7);
        }
        c0f5s2.LJJIJIIJI();
        return interfaceC386160EyJLIZIZ;
    }
}
