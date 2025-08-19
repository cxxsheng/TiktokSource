package Y;

import X.AbstractC210088173b;
import X.C173Z;
import X.C20901916k2;
import X.C20952116s8;
import X.InterfaceC20901816k1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS0S1102200_43 implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public long j5;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1102200_43 aObjectS0S1102200_43, Object obj) {
        C20952116s8 c20952116s8LLLLLLZ;
        C173Z c173z = (C173Z) aObjectS0S1102200_43.l1;
        int i = aObjectS0S1102200_43.i2;
        long j = aObjectS0S1102200_43.j4;
        int i2 = aObjectS0S1102200_43.i3;
        String str = aObjectS0S1102200_43.s0;
        long j2 = aObjectS0S1102200_43.j5;
        Throwable th = (Throwable) obj;
        c173z.LIZLLL(th);
        AbstractC210088173b abstractC210088173b = (AbstractC210088173b) c173z.LIZJ;
        if (abstractC210088173b != null) {
            Intrinsics.checkNotNull(th);
            abstractC210088173b.EV(th);
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20952116s8LLLLLLZ = interfaceC20901816k1LJIIJ.LLLLLLZ()) != null) {
            c20952116s8LLLLLLZ.LIZ(i, j, i2, str, j2, th, "click");
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1102200_43 aObjectS0S1102200_43, Object obj) {
        C20952116s8 c20952116s8LLLLLLZ;
        C173Z c173z = (C173Z) aObjectS0S1102200_43.l1;
        int i = aObjectS0S1102200_43.i2;
        long j = aObjectS0S1102200_43.j4;
        int i2 = aObjectS0S1102200_43.i3;
        String str = aObjectS0S1102200_43.s0;
        long j2 = aObjectS0S1102200_43.j5;
        AbstractC210088173b abstractC210088173b = (AbstractC210088173b) c173z.LIZJ;
        if (abstractC210088173b != null) {
            abstractC210088173b.FV(i);
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20952116s8LLLLLLZ = interfaceC20901816k1LJIIJ.LLLLLLZ()) != null) {
            c20952116s8LLLLLLZ.LIZ(i, j, i2, str, j2, null, "click");
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S1102200_43(C173Z c173z, int i, long j, int i2, String str, long j2, int i3) {
        this.$t = i3;
        this.l1 = c173z;
        this.i2 = i;
        this.j4 = j;
        this.i3 = i2;
        this.s0 = str;
        this.j5 = j2;
    }
}
