package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210231BVq {
    public static final int LIZJ(C1791600wc7 c1791600wc7, InterfaceC1790950wb4 interfaceC1790950wb4) {
        Intrinsics.checkNotNullParameter(c1791600wc7, "<this>");
        if (c1791600wc7.LIZ()) {
            return 3;
        }
        if (c1791600wc7.LJ()) {
            return 0;
        }
        if (interfaceC1790950wb4 != null) {
            if (c1791600wc7.LIZJ()) {
                return 1;
            }
            if (c1791600wc7.LIZLLL()) {
                return 2;
            }
            return 999;
        }
        return 999;
    }

    public static void LIZIZ(Function1 function1, int i, InterfaceC1790950wb4 interfaceC1790950wb4, String str, int i2) {
        if ((i2 & 2) != 0) {
            interfaceC1790950wb4 = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(function1, "<this>");
        function1.invoke(new C972920bJf(i, interfaceC1790950wb4, str));
    }

    public static void LIZ(Function1 function1, int i, InterfaceC1790950wb4 interfaceC1790950wb4, C1791600wc7 c1791600wc7, String str, AbstractC1022140cb3 abstractC1022140cb3, int i2) {
        String str2 = str;
        C1791600wc7 c1791600wc72 = c1791600wc7;
        InterfaceC1790950wb4 interfaceC1790950wb42 = interfaceC1790950wb4;
        AbstractC1022140cb3 abstractC1022140cb32 = null;
        if ((i2 & 2) != 0) {
            interfaceC1790950wb42 = null;
        }
        if ((i2 & 4) != 0) {
            c1791600wc72 = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) == 0) {
            abstractC1022140cb32 = abstractC1022140cb3;
        }
        Intrinsics.checkNotNullParameter(function1, "<this>");
        function1.invoke(new C972920bJf(i, interfaceC1790950wb42, str2, abstractC1022140cb32, c1791600wc72));
    }
}
