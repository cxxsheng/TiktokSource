package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1DCN, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DCN {
    @JvmStatic
    public static C1DCL LIZ(int i, C1DCO c1dco, C1DCO c1dco2, Function1 function1) {
        C1DCM c1dcm = new C1DCM(i, c1dco, c1dco2);
        if (function1 != null) {
            function1.invoke(c1dcm);
        }
        return new C1DCL(c1dcm);
    }
}
