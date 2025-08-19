package X;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1F4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305071F4k {
    public static final void LIZIZ(C1F7U c1f7u, char c) {
        Intrinsics.checkNotNullParameter(c1f7u, "<this>");
        c1f7u.LJIIJ(String.valueOf(c));
    }

    public static final <T extends C1F7U> void LIZ(T t2, Function1<? super T, Unit>[] alternativeFormats, Function1<? super T, Unit> primaryFormat) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(alternativeFormats, "alternativeFormats");
        Intrinsics.checkNotNullParameter(primaryFormat, "primaryFormat");
        if (t2 instanceof InterfaceC2305011F4e) {
            Function1[] function1Arr = (Function1[]) Arrays.copyOf(alternativeFormats, alternativeFormats.length);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(primaryFormat, 1);
            ((InterfaceC2305011F4e) t2).LJIILJJIL(function1Arr, primaryFormat);
            return;
        }
        throw new IllegalStateException("impossible");
    }

    public static final <T extends C1F7U> void LIZJ(T t2, String ifZero, Function1<? super T, Unit> format) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(ifZero, "ifZero");
        Intrinsics.checkNotNullParameter(format, "format");
        if (t2 instanceof InterfaceC2305011F4e) {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(format, 1);
            ((InterfaceC2305011F4e) t2).LJIIJJI(ifZero, format);
            return;
        }
        throw new IllegalStateException("impossible");
    }
}
