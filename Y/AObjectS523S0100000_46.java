package Y;

import X.C1346390l22;
import X.C1ANX;
import X.C1BT4;
import X.C2182511ANa;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.main.BaseMainHelper;
import com.ss.android.ugc.aweme.main.MainFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class AObjectS523S0100000_46 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS523S0100000_46 aObjectS523S0100000_46) {
        ((MainFragment) aObjectS523S0100000_46.l0).wV();
        return 0;
    }

    public static final Object invoke$4(AObjectS523S0100000_46 aObjectS523S0100000_46) {
        ((MainFragment) aObjectS523S0100000_46.l0).wV();
        return null;
    }

    public static final Object invoke$0(AObjectS523S0100000_46 aObjectS523S0100000_46) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObjectS523S0100000_46.l0;
        return Boolean.valueOf(C1ANX.LIZIZ(c2182511ANa.LJIJI, c2182511ANa.LJJIJIIJI, c2182511ANa.LJJIFFI()));
    }

    public static final Object invoke$2(AObjectS523S0100000_46 aObjectS523S0100000_46) {
        ((BaseMainHelper) aObjectS523S0100000_46.l0).getClass();
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        iLegouBizServiceLJJIJLIJ.LJIILL();
        iLegouBizServiceLJJIJLIJ.LJJI();
        return null;
    }

    public static final Object invoke$1(AObjectS523S0100000_46 aObjectS523S0100000_46) {
        BaseMainHelper baseMainHelper = (BaseMainHelper) aObjectS523S0100000_46.l0;
        baseMainHelper.getClass();
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null && !ComplianceServiceProvider.teenModeService().isTeenModeON() && C1346390l22.LIZ(baseMainHelper.LIZ) && iGoldBoosterServiceLIZ.isRetainDialogShouldShow()) {
            boolean zTryShowRetainDialog = iGoldBoosterServiceLIZ.tryShowRetainDialog(baseMainHelper.LIZ);
            if (iGoldBoosterServiceLIZ.isRetainDialogFinishActivity()) {
                C1BT4.LIZIZ.LIZLLL("BaseMainHelper", "onBackPressedContinuous() api.isRetainDialogFinishActivity()");
                return Boolean.TRUE;
            }
            if (zTryShowRetainDialog) {
                return Boolean.FALSE;
            }
            return null;
        }
        return null;
    }

    public AObjectS523S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
