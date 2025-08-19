package X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361741HQj {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        AtomicBoolean atomicBoolean = LIZ;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            C2246981CqL.LIZ("motion kit init");
            AFLambdaS411S0000000_51 block = AFLambdaS411S0000000_51.get$arr$(65);
            Intrinsics.checkNotNullParameter(block, "block");
            C2361751HQk c2361751HQk = new C2361751HQk();
            block.invoke(c2361751HQk);
            final boolean z = c2361751HQk.LIZ;
            final int i = c2361751HQk.LIZIZ;
            final C1GV0 c1gv0 = c2361751HQk.LIZJ;
            final InterfaceC2361811HQq interfaceC2361811HQq = c2361751HQk.LIZLLL;
            final InterfaceC2361661HQb interfaceC2361661HQb = c2361751HQk.LJ;
            new Object(z, i, c1gv0, interfaceC2361811HQq, interfaceC2361661HQb) { // from class: X.1HQv
                public static final /* synthetic */ int LIZIZ = 0;
                public final InterfaceC2361811HQq LIZ;

                {
                    this.LIZ = interfaceC2361811HQq;
                }
            };
            C2361711HQg.LIZ.getClass();
            C2361851HQu.LIZLLL.getClass();
            C2361801HQp.LIZIZ.getClass();
            C2361801HQp.LIZ = i;
            C2361851HQu.LIZ = c1gv0;
            if (interfaceC2361811HQq != null) {
                C2361851HQu.LIZIZ = interfaceC2361811HQq;
            }
            if (interfaceC2361661HQb != null) {
                C2361851HQu.LIZJ = interfaceC2361661HQb;
            }
        }
    }
}
