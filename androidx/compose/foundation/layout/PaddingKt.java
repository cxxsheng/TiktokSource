package androidx.compose.foundation.layout;

import X.C386750EzG;
import X.C387140Ezt;
import X.InterfaceC387050Ezk;
import X.InterfaceC387190Ezy;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class PaddingKt {
    public static final float LIZ(InterfaceC387050Ezk interfaceC387050Ezk, LayoutDirection layoutDirection) {
        if (layoutDirection == LayoutDirection.Ltr) {
            return interfaceC387050Ezk.LIZIZ(layoutDirection);
        }
        return interfaceC387050Ezk.LIZ(layoutDirection);
    }

    public static final float LIZIZ(InterfaceC387050Ezk interfaceC387050Ezk, LayoutDirection layoutDirection) {
        if (layoutDirection == LayoutDirection.Ltr) {
            return interfaceC387050Ezk.LIZ(layoutDirection);
        }
        return interfaceC387050Ezk.LIZIZ(layoutDirection);
    }

    public static final InterfaceC387190Ezy LIZJ(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC387050Ezk interfaceC387050Ezk) {
        return interfaceC387190Ezy.LJIIIZ(new PaddingValuesElement(interfaceC387050Ezk, new ALambdaS892S0100000_8(interfaceC387050Ezk, 20)));
    }

    public static final InterfaceC387190Ezy LIZLLL(InterfaceC387190Ezy interfaceC387190Ezy, final float f) {
        return interfaceC387190Ezy.LJIIIZ(new PaddingElement(f, f, f, f, new Function1<C387140Ezt, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C387140Ezt c387140Ezt) {
                c387140Ezt.getClass();
                return Unit.INSTANCE;
            }
        }));
    }

    public static final InterfaceC387190Ezy LJ(InterfaceC387190Ezy interfaceC387190Ezy, final float f, final float f2) {
        return interfaceC387190Ezy.LJIIIZ(new PaddingElement(f, f2, f, f2, new Function1<C387140Ezt, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C387140Ezt c387140Ezt) {
                C387140Ezt c387140Ezt2 = c387140Ezt;
                c387140Ezt2.getClass();
                c387140Ezt2.LIZ.LIZ("horizontal", new C386750EzG(f));
                c387140Ezt2.LIZ.LIZ("vertical", new C386750EzG(f2));
                return Unit.INSTANCE;
            }
        }));
    }

    public static InterfaceC387190Ezy LJFF(InterfaceC387190Ezy interfaceC387190Ezy, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return LJ(interfaceC387190Ezy, f, f2);
    }

    public static final InterfaceC387190Ezy LJI(InterfaceC387190Ezy interfaceC387190Ezy, final float f, final float f2, final float f3, final float f4) {
        return interfaceC387190Ezy.LJIIIZ(new PaddingElement(f, f2, f3, f4, new Function1<C387140Ezt, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C387140Ezt c387140Ezt) {
                C387140Ezt c387140Ezt2 = c387140Ezt;
                c387140Ezt2.getClass();
                c387140Ezt2.LIZ.LIZ("start", new C386750EzG(f));
                c387140Ezt2.LIZ.LIZ("top", new C386750EzG(f2));
                c387140Ezt2.LIZ.LIZ("end", new C386750EzG(f3));
                c387140Ezt2.LIZ.LIZ("bottom", new C386750EzG(f4));
                return Unit.INSTANCE;
            }
        }));
    }

    public static InterfaceC387190Ezy LJII(InterfaceC387190Ezy interfaceC387190Ezy, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return LJI(interfaceC387190Ezy, f, f2, f3, f4);
    }
}
