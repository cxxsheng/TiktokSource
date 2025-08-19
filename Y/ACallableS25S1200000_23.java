package Y;

import X.AbstractC1022050cau;
import X.AbstractC1022140cb3;
import X.AbstractC1022410cbU;
import X.C1022060cav;
import X.C1FKK;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS25S1200000_23 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS25S1200000_23 aCallableS25S1200000_23) {
        Continuation continuation = (Continuation) aCallableS25S1200000_23.l1;
        C1022060cav c1022060cav = new C1022060cav(aCallableS25S1200000_23.s0, ((AbstractC1022410cbU) aCallableS25S1200000_23.l2).LJIJJLI, 4);
        Result.m1866constructorimpl(c1022060cav);
        continuation.resumeWith(c1022060cav);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS25S1200000_23 aCallableS25S1200000_23) {
        final AbstractC1022140cb3 abstractC1022140cb3 = ((AbstractC1022410cbU) aCallableS25S1200000_23.l1).LJIJJLI;
        if (abstractC1022140cb3 instanceof C1FKK) {
            Continuation continuation = (Continuation) aCallableS25S1200000_23.l2;
            final String str = aCallableS25S1200000_23.s0;
            AbstractC1022050cau abstractC1022050cau = new AbstractC1022050cau(str, abstractC1022140cb3) { // from class: X.0caw
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str, abstractC1022140cb3, 4);
                    Intrinsics.checkNotNullParameter(str, "message");
                }
            };
            Result.m1866constructorimpl(abstractC1022050cau);
            continuation.resumeWith(abstractC1022050cau);
        } else {
            Continuation continuation2 = (Continuation) aCallableS25S1200000_23.l2;
            C1022060cav c1022060cav = new C1022060cav(aCallableS25S1200000_23.s0, abstractC1022140cb3, 4);
            Result.m1866constructorimpl(c1022060cav);
            continuation2.resumeWith(c1022060cav);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS25S1200000_23(X.AbstractC1022410cbU r2, java.lang.String r3, kotlin.coroutines.Continuation r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            if (r5 == 0) goto Lf
            r0 = r1
            r0.l1 = r4
            r0.s0 = r3
            r0.l2 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l1 = r2
            r0.l2 = r4
            r0.s0 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS25S1200000_23.<init>(X.0cbU, java.lang.String, kotlin.coroutines.Continuation, int):void");
    }
}
