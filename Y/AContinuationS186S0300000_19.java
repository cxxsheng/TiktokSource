package Y;

import X.C0V7F;
import X.C0VLU;
import X.C0VMS;
import X.C0VO9;
import X.C0VQK;
import X.C675920QWl;
import X.C800380VLd;
import X.C800460VLl;
import android.content.Context;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.flavor.IAccountFlavorService$showForceUpdateDialog$1$tag$1;
import com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog;
import com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl;
import com.ss.android.ugc.aweme.main.service.IAppUpdateService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import kotlin.Unit;

/* loaded from: classes13.dex */
public class AContinuationS186S0300000_19 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task<Boolean> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS186S0300000_19 aContinuationS186S0300000_19, Task task) {
        String str;
        if (!C0VO9.LJ(task)) {
            DmtToast.makeNegativeToast(((C0V7F) aContinuationS186S0300000_19.l0).LIZ.getContext(), R.string.__res_0x7f11622c).show();
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Update");
        if (((Boolean) task.getResult()).booleanValue()) {
            str = "found";
        } else {
            str = "not found";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (((Boolean) task.getResult()).booleanValue()) {
            ((IAppUpdateService) aContinuationS186S0300000_19.l1).downloadThenInstall((IBDNetworkTagContextProvider) aContinuationS186S0300000_19.l2);
        } else {
            DmtToast.makeNegativeToast(((C0V7F) aContinuationS186S0300000_19.l0).LIZ.getContext(), R.string.__res_0x7f11306c).show();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS186S0300000_19 aContinuationS186S0300000_19, Task task) {
        if (task.isFaulted()) {
            final Bundle bundle = (Bundle) aContinuationS186S0300000_19.l0;
            if (bundle.getBoolean("need_restart", false)) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "AuthSequenceManager_tryRestartApp");
                transmitHandler.post(new Runnable() { // from class: X.0VLe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LoginUtilsServiceImpl.LJ().LIZJ(bundle);
                    }
                });
            }
            C0VQK c0vqk = (C0VQK) aContinuationS186S0300000_19.l1;
            if (c0vqk != null) {
                c0vqk.onSuccess();
            }
            return task;
        }
        C0VMS.LIZLLL(C0VLU.LIZ());
        C800460VLl.LJIIIZ(((IAccountUserService) aContinuationS186S0300000_19.l2).getCurUser(), true);
        C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
        Bundle bundle2 = (Bundle) aContinuationS186S0300000_19.l0;
        C0VQK c0vqk2 = (C0VQK) aContinuationS186S0300000_19.l1;
        c800380VLdLJIILJJIL.getClass();
        AccountLog.LIZJ("AccountServiceUserOperate", "run after switch");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putInt("auth_transition_state", 1);
        return LoginUtilsServiceImpl.LJ().LIZIZ(bundle2).continueWith(new AContinuationS668S0100000_19(c0vqk2, 24), Task.UI_THREAD_EXECUTOR);
    }

    public static final Object then$2(AContinuationS186S0300000_19 aContinuationS186S0300000_19, Task task) {
        if (!C0VO9.LJ(task)) {
            DmtToast.makeNegativeToast(((BaseAccountFlowFragment) aContinuationS186S0300000_19.l0).getContext(), R.string.__res_0x7f11622c).show();
            return null;
        }
        if (((Boolean) task.getResult()).booleanValue()) {
            ((IAppUpdateService) aContinuationS186S0300000_19.l1).downloadThenInstall((IAccountFlavorService$showForceUpdateDialog$1$tag$1) aContinuationS186S0300000_19.l2);
        } else {
            DmtToast.makeNegativeToast(((BaseAccountFlowFragment) aContinuationS186S0300000_19.l0).getContext(), R.string.__res_0x7f11306c).show();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS186S0300000_19 aContinuationS186S0300000_19, Task task) {
        String str;
        if (!C0VO9.LJ(task)) {
            C675920QWl c675920QWl = ((ForceUpdateDialog) aContinuationS186S0300000_19.l0).LIZLLL;
            if (c675920QWl != null) {
                c675920QWl.setButtonState(AccountActionState.NORMAL);
            }
            DuxBasicPanel duxBasicPanel = ((ForceUpdateDialog) aContinuationS186S0300000_19.l0).LIZJ;
            if (duxBasicPanel != null) {
                duxBasicPanel.dismissAllowingStateLoss();
            }
            DmtToast.makeNegativeToast((Context) aContinuationS186S0300000_19.l1, R.string.__res_0x7f11622c).show();
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Update");
        if (((Boolean) task.getResult()).booleanValue()) {
            str = "found";
        } else {
            str = "not found";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (((Boolean) task.getResult()).booleanValue()) {
            ((ForceUpdateDialog) aContinuationS186S0300000_19.l0).LIZ().downloadThenInstall((IBDNetworkTagContextProvider) aContinuationS186S0300000_19.l2);
            return Unit.INSTANCE;
        }
        DuxBasicPanel duxBasicPanel2 = ((ForceUpdateDialog) aContinuationS186S0300000_19.l0).LIZJ;
        if (duxBasicPanel2 != null) {
            duxBasicPanel2.dismissAllowingStateLoss();
        }
        DmtToast.makeNegativeToast((Context) aContinuationS186S0300000_19.l1, R.string.__res_0x7f11306c).show();
        C675920QWl c675920QWl2 = ((ForceUpdateDialog) aContinuationS186S0300000_19.l0).LIZLLL;
        if (c675920QWl2 == null) {
            return null;
        }
        c675920QWl2.setButtonState(AccountActionState.NORMAL);
        return Unit.INSTANCE;
    }

    public AContinuationS186S0300000_19(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
