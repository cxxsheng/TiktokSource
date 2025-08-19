package Y;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes12.dex */
public class AObjectS4S0410000_1 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS4S0410000_1 r3, java.lang.Object r4) {
        /*
            if (r4 != 0) goto L6
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere()
            return
        L6:
            java.lang.Object r0 = r3.l1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r2 = r0.invoke(r4)
            java.lang.Object r1 = r3.l0
            if (r1 != 0) goto L15
            if (r2 != 0) goto L15
            return
        L15:
            boolean r0 = r3.z4
            if (r0 == 0) goto L38
            if (r1 == 0) goto L2e
            java.lang.Object r0 = r3.l2
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L35
        L2e:
            java.lang.Object r0 = r3.l3
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
        L35:
            r3.l0 = r2
            return
        L38:
            java.lang.Object r0 = r3.l3
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS4S0410000_1.onChanged$0(Y.AObjectS4S0410000_1, java.lang.Object):void");
    }

    public static final void onChanged$1(AObjectS4S0410000_1 aObjectS4S0410000_1, Object obj) {
        Object obj2;
        if (obj == null) {
            EnsureManager.ensureNotReachHere();
            return;
        }
        Object objInvoke = ((Function1) aObjectS4S0410000_1.l1).invoke(obj);
        if (!aObjectS4S0410000_1.z4 || (obj2 = aObjectS4S0410000_1.l0) == null || !((Boolean) ((Function2) aObjectS4S0410000_1.l2).invoke(obj2, objInvoke)).booleanValue()) {
            ((Function1) aObjectS4S0410000_1.l3).invoke(objInvoke);
        }
        aObjectS4S0410000_1.l0 = objInvoke;
    }

    public AObjectS4S0410000_1(Function1 function1, Function1 function12, Function2 function2, boolean z, int i) {
        this.$t = i;
        this.l1 = function1;
        this.z4 = z;
        this.l2 = function2;
        this.l3 = function12;
    }
}
