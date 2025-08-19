package Y;

import X.C20868716eg;
import X.C20901916k2;
import X.C20947916rS;
import X.C21030917Bo;
import X.C21223317um;
import X.InterfaceC20896516jA;
import X.InterfaceC20946916rI;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS285S0000000_43 implements Observer {
    public final int $t;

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

    public AObjectS285S0000000_43(int i) {
        this.$t = i;
    }

    public static final void onChanged$1(AObjectS285S0000000_43 aObjectS285S0000000_43, Object obj) {
        C21030917Bo c21030917Bo = (C21030917Bo) obj;
        if (c21030917Bo != null) {
            C21223317um.LIZJ(4, "xuzr", c21030917Bo.toString(), null);
        }
    }

    public static final void onChanged$0(AObjectS285S0000000_43 aObjectS285S0000000_43, Object obj) {
        InterfaceC20946916rI interfaceC20946916rILJJIL;
        InterfaceC20896516jA interfaceC20896516jALIZ;
        NextLiveData<Integer> nextLiveDataES;
        if (Intrinsics.areEqual(obj, C20947916rS.LIZIZ) && (interfaceC20946916rILJJIL = C20901916k2.LJJIL()) != null && !interfaceC20946916rILJJIL.isInviting() && (interfaceC20896516jALIZ = C20868716eg.LIZ()) != null && (nextLiveDataES = interfaceC20896516jALIZ.ES()) != null) {
            nextLiveDataES.setValue(1);
        }
    }
}
