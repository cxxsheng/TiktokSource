package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FN7, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FN7 implements InterfaceC1096980eXl {
    public abstract void LIZIZ(C2309861FMv c2309861FMv, double d);

    public abstract boolean LIZJ(C2309861FMv c2309861FMv, double d);

    public abstract boolean LIZLLL(C2309861FMv c2309861FMv);

    @Override // X.InterfaceC1096980eXl
    public final boolean LIZ(C2309861FMv context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C14HE.LJIIL;
        double d = (C920003bv.LIZ.LIZJ - context.LJIIJJI) / 2;
        if (!LIZJ(context, d) || !LIZLLL(context)) {
            return false;
        }
        LIZIZ(context, d);
        return true;
    }
}
