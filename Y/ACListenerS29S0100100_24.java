package Y;

import X.C1042630d86;
import X.C1042640d87;
import android.content.DialogInterface;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class ACListenerS29S0100100_24 implements DialogInterface.OnClickListener {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0003: IPUT (r2 I:long), (r0 I:Y.ACListenerS29S0100100_24) (LINE:50462723) Y.ACListenerS29S0100100_24.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0005: IPUT (r4 I:java.lang.Object), (r0 I:Y.ACListenerS29S0100100_24) (LINE:50462725) Y.ACListenerS29S0100100_24.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.ACListenerS29S0100100_24, java.lang.Object] */
    public ACListenerS29S0100100_24(long j, long j2, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        long j3;
        Object obj;
        obj.$t = function2;
        obj.j1 = j3;
        obj.l0 = obj;
        ?? obj2 = new Object();
    }

    public static final void onClick$0(ACListenerS29S0100100_24 aCListenerS29S0100100_24, DialogInterface dialogInterface, int i) {
        C1042640d87 c1042640d87 = new C1042640d87();
        c1042640d87.LJ = "confirm";
        c1042640d87.LJI();
        C1042630d86 c1042630d86 = C1042630d86.LIZ;
        long j = aCListenerS29S0100100_24.j1;
        c1042630d86.getClass();
        C1042630d86.LIZJ(j);
        Function2 function2 = (Function2) aCListenerS29S0100100_24.l0;
        Boolean bool = Boolean.TRUE;
        function2.invoke(bool, bool);
    }

    public static final void onClick$1(ACListenerS29S0100100_24 aCListenerS29S0100100_24, DialogInterface dialogInterface, int i) {
        C1042640d87 c1042640d87 = new C1042640d87();
        c1042640d87.LJ = "confirm";
        c1042640d87.LJI();
        C1042630d86 c1042630d86 = C1042630d86.LIZ;
        long j = aCListenerS29S0100100_24.j1;
        c1042630d86.getClass();
        C1042630d86.LIZJ(j);
        Function2 function2 = (Function2) aCListenerS29S0100100_24.l0;
        Boolean bool = Boolean.TRUE;
        function2.invoke(bool, bool);
    }
}
