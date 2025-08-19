package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0V5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC796380V5t implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ModifyMobileInputPhoneFragment a;
    public final /* synthetic */ AccountActionState b;

    public RunnableC796380V5t(ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment, AccountActionState accountActionState) {
        this.a = modifyMobileInputPhoneFragment;
        this.b = accountActionState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.a._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(this.b);
        }
    }
}
