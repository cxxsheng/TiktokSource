package Y;

import X.C17A1;
import X.C21165317lQ;
import com.bytedance.android.live.recharge.CustomRechargeDialogFragment;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class AObjectS32S0210000_43 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    public static final Object invoke$0(AObjectS32S0210000_43 aObjectS32S0210000_43) {
        return CustomRechargeDialogFragment.preBuyDiamond$lambda$2((CustomRechargeDialogFragment) aObjectS32S0210000_43.l0, (C21165317lQ) aObjectS32S0210000_43.l1, aObjectS32S0210000_43.z2);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS32S0210000_43 aObjectS32S0210000_43) {
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aObjectS32S0210000_43.l0;
        PkPanelType pkPanelType = (PkPanelType) aObjectS32S0210000_43.l1;
        boolean z = aObjectS32S0210000_43.z2;
        toolbarPkIdleHolder.LJFF = ToolbarPkIdleHolder.PkIconStatus.OTHERS;
        toolbarPkIdleHolder.LIZ.getClass();
        String strLJ = C17A1.LJ(pkPanelType);
        toolbarPkIdleHolder.LIZ.getClass();
        C17A1.LJIIIIZZ(pkPanelType, strLJ, C17A1.LJFF(pkPanelType));
        if (z) {
            toolbarPkIdleHolder.LIZ.getClass();
            C17A1.LJII();
        }
        return Unit.INSTANCE;
    }

    public AObjectS32S0210000_43(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
