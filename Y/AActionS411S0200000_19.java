package Y;

import X.C795360V1v;
import X.C801070VNu;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.experiment.AccountIntegratedLoginStateFixSettings;
import io.reactivex.functions.Action;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class AActionS411S0200000_19 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public static final void run$0(AActionS411S0200000_19 aActionS411S0200000_19) {
        Function0 function0;
        if (C795360V1v.LIZIZ(((Ref.BooleanRef) aActionS411S0200000_19.l0).element) && (function0 = (Function0) aActionS411S0200000_19.l1) != null) {
            function0.invoke();
        }
    }

    public static final void run$1(AActionS411S0200000_19 aActionS411S0200000_19) {
        Function0 function0;
        if (C795360V1v.LIZIZ(((Ref.BooleanRef) aActionS411S0200000_19.l0).element) && (function0 = (Function0) aActionS411S0200000_19.l1) != null) {
            function0.invoke();
        }
    }

    public static final void run$5(AActionS411S0200000_19 aActionS411S0200000_19) {
        if (!((Ref.BooleanRef) aActionS411S0200000_19.l0).element) {
            C801070VNu c801070VNu = (C801070VNu) aActionS411S0200000_19.l1;
            String string = c801070VNu.LIZ.getString(R.string.__res_0x7f116154);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c801070VNu.LIZ(-1, string);
        }
    }

    public static final void run$2(AActionS411S0200000_19 aActionS411S0200000_19) {
        Lazy lazy = AccountIntegratedLoginStateFixSettings.LIZ;
        if (((Number) AccountIntegratedLoginStateFixSettings.LIZ.getValue()).intValue() > 0 && !((IntegratedUser) aActionS411S0200000_19.l0).LIZ()) {
            ((IntegratedLoginViewModel) aActionS411S0200000_19.l1).Zk1();
        }
    }

    public static final void run$3(AActionS411S0200000_19 aActionS411S0200000_19) {
        if (((Ref.BooleanRef) aActionS411S0200000_19.l0).element) {
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ModifyMobileInputPhoneFragment) aActionS411S0200000_19.l1)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.NORMAL);
            }
            ((ModifyMobileInputPhoneFragment) aActionS411S0200000_19.l1).hideLoading();
        }
    }

    public static final void run$4(AActionS411S0200000_19 aActionS411S0200000_19) {
        if (((Ref.BooleanRef) aActionS411S0200000_19.l0).element) {
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ModifyMobileInputPhoneFragment) aActionS411S0200000_19.l1)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.NORMAL);
            }
            ((ModifyMobileInputPhoneFragment) aActionS411S0200000_19.l1).hideLoading();
        }
    }

    public AActionS411S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
