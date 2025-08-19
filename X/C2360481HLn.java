package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360481HLn {
    public static C2360461HLl LIZ(String text, Function1 function1) {
        Intrinsics.checkNotNullParameter(text, "text");
        C2360491HLo c2360491HLo = new C2360491HLo();
        c2360491HLo.LIZIZ = text;
        c2360491HLo.LIZJ = true;
        if (function1 != null) {
            function1.invoke(c2360491HLo);
        }
        return new C2360461HLl(c2360491HLo);
    }
}
