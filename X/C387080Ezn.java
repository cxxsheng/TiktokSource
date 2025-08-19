package X;

import androidx.compose.foundation.ClickableElement;
import androidx.compose.foundation.FocusableElement;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1;
import androidx.compose.foundation.HoverableElement;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S1210000_8;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.ALambdaS79S0110000_8;

/* renamed from: X.0Ezn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387080Ezn {
    public static InterfaceC387190Ezy LIZJ(InterfaceC387190Ezy interfaceC387190Ezy, boolean z, Function0 function0, int i) {
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = true;
        }
        return interfaceC387190Ezy.LJIIIZ(new C387090Ezo(InspectableValueKt.LIZ, new ALambdaS27S1210000_8(z2, (boolean) null, (String) null, (C393320FNn) function0, (Function0<Unit>) 0)));
    }

    public static final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC370670EYk interfaceC370670EYk, InterfaceC385180Ewj interfaceC385180Ewj, boolean z, String str, C393320FNn c393320FNn, Function0<Unit> function0) {
        InterfaceC387190Ezy hoverableElement;
        Function1<C387140Ezt, Unit> function1 = InspectableValueKt.LIZ;
        InterfaceC387190Ezy interfaceC387190EzyLIZ = InterfaceC387190Ezy.LIZ;
        C385940Exx c385940Exx = IndicationKt.LIZ;
        C387090Ezo c387090Ezo = new C387090Ezo(function1, new ALambdaS630S0200000_8(interfaceC385180Ewj, interfaceC370670EYk, 0));
        interfaceC387190EzyLIZ.LJIIIZ(c387090Ezo);
        if (z) {
            hoverableElement = new HoverableElement(interfaceC370670EYk);
        } else {
            hoverableElement = interfaceC387190EzyLIZ;
        }
        InterfaceC387190Ezy interfaceC387190EzyLJIIIZ = c387090Ezo.LJIIIZ(hoverableElement);
        ALambdaS79S0110000_8 aLambdaS79S0110000_8 = new ALambdaS79S0110000_8(z, interfaceC370670EYk, 0);
        FocusableKt$FocusableInNonTouchModeElement$1 focusableKt$FocusableInNonTouchModeElement$1 = FocusableKt.LIZ;
        if (z) {
            interfaceC387190EzyLIZ = C0F0A.LIZ(new FocusableElement(interfaceC370670EYk), FocusTargetNode.FocusTargetElement.LIZIZ);
        }
        focusableKt$FocusableInNonTouchModeElement$1.getClass();
        return InspectableValueKt.LIZ(interfaceC387190Ezy, function1, InspectableValueKt.LIZ(interfaceC387190EzyLJIIIZ, aLambdaS79S0110000_8, C0F0A.LIZ(focusableKt$FocusableInNonTouchModeElement$1, interfaceC387190EzyLIZ)).LJIIIZ(new ClickableElement(interfaceC370670EYk, z, str, c393320FNn, function0)));
    }
}
