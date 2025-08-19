package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.OptionalFormatStructure;

/* renamed from: X.1F4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305001F4d {
    public static <Target, ActualSelf extends InterfaceC2305011F4e<Target, ActualSelf>> C1F4Q<Target> LIZJ(InterfaceC2305011F4e<Target, ActualSelf> interfaceC2305011F4e) {
        C2304991F4c<Target> c2304991F4cLIZJ = interfaceC2305011F4e.LIZJ();
        c2304991F4cLIZJ.getClass();
        return new C1F4Q<>(new C1F4M(c2304991F4cLIZJ.LIZ).LIZ);
    }

    public static <Target, ActualSelf extends InterfaceC2305011F4e<Target, ActualSelf>> void LIZLLL(InterfaceC2305011F4e<Target, ActualSelf> interfaceC2305011F4e, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        interfaceC2305011F4e.LIZJ().LIZ(new C1F46(value));
    }

    public static <Target, ActualSelf extends InterfaceC2305011F4e<Target, ActualSelf>> void LIZIZ(InterfaceC2305011F4e<Target, ActualSelf> interfaceC2305011F4e, String onZero, Function1<? super ActualSelf, Unit> format) {
        Intrinsics.checkNotNullParameter(onZero, "onZero");
        Intrinsics.checkNotNullParameter(format, "format");
        C2304991F4c<Target> c2304991F4cLIZJ = interfaceC2305011F4e.LIZJ();
        InterfaceC2305011F4e interfaceC2305011F4eLJIILLIIL = interfaceC2305011F4e.LJIILLIIL();
        format.invoke(interfaceC2305011F4eLJIILLIIL);
        C2304991F4c<Target> c2304991F4cLIZJ2 = interfaceC2305011F4eLJIILLIIL.LIZJ();
        c2304991F4cLIZJ2.getClass();
        c2304991F4cLIZJ.LIZ(new OptionalFormatStructure(onZero, new C1F4M(c2304991F4cLIZJ2.LIZ)));
    }

    public static <Target, ActualSelf extends InterfaceC2305011F4e<Target, ActualSelf>> void LIZ(InterfaceC2305011F4e<Target, ActualSelf> interfaceC2305011F4e, Function1<? super ActualSelf, Unit>[] otherFormats, Function1<? super ActualSelf, Unit> mainFormat) {
        Intrinsics.checkNotNullParameter(otherFormats, "otherFormats");
        Intrinsics.checkNotNullParameter(mainFormat, "mainFormat");
        ArrayList arrayList = new ArrayList(otherFormats.length);
        for (Function1<? super ActualSelf, Unit> function1 : otherFormats) {
            InterfaceC2305011F4e interfaceC2305011F4eLJIILLIIL = interfaceC2305011F4e.LJIILLIIL();
            function1.invoke(interfaceC2305011F4eLJIILLIIL);
            C2304991F4c<Target> c2304991F4cLIZJ = interfaceC2305011F4eLJIILLIIL.LIZJ();
            c2304991F4cLIZJ.getClass();
            arrayList.add(new C1F4M(c2304991F4cLIZJ.LIZ));
        }
        InterfaceC2305011F4e interfaceC2305011F4eLJIILLIIL2 = interfaceC2305011F4e.LJIILLIIL();
        mainFormat.invoke(interfaceC2305011F4eLJIILLIIL2);
        C2304991F4c<Target> c2304991F4cLIZJ2 = interfaceC2305011F4eLJIILLIIL2.LIZJ();
        c2304991F4cLIZJ2.getClass();
        interfaceC2305011F4e.LIZJ().LIZ(new C1F4N(arrayList, new C1F4M(c2304991F4cLIZJ2.LIZ)));
    }
}
