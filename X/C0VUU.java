package X;

import android.accounts.Account;
import android.accounts.AccountAuthenticatorActivity;
import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.account.business.login.AddAccountActivity;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;

/* renamed from: X.0VUU, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VUU extends AccountAuthenticatorActivity {
    public C810020VjJ a;
    public String b;
    public boolean c;

    public static void LIZ(AccountManager accountManager, Account account) {
        if (HeliosOptimize.shouldSkip(102504, accountManager)) {
            accountManager.addAccountExplicitly(account, null, null);
            return;
        }
        Object[] objArr = {account, null, null};
        if (HeliosOptimize.shouldSkip(102504, accountManager, objArr)) {
            accountManager.addAccountExplicitly(account, null, null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;)Z");
        extraInfo.setHashTokenValue(-294234349);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102504, "android/accounts/AccountManager", "addAccountExplicitly", accountManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            accountManager.addAccountExplicitly(account, null, null);
        }
    }

    public static void LIZIZ(AccountManager accountManager, Account account) {
        if (HeliosOptimize.shouldSkip(102504, accountManager)) {
            accountManager.addAccountExplicitly(account, null, null);
            return;
        }
        Object[] objArr = {account, null, null};
        if (HeliosOptimize.shouldSkip(102504, accountManager, objArr)) {
            accountManager.addAccountExplicitly(account, null, null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;Landroid/os/Bundle;)Z");
        extraInfo.setHashTokenValue(866599825);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102504, "android/accounts/AccountManager", "addAccountExplicitly", accountManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            accountManager.addAccountExplicitly(account, null, null);
        }
    }

    public String LIZJ() {
        return null;
    }

    public abstract void LIZLLL();

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.BaseAddAccountActivity", "com_bytedance_sdk_account_sync_BaseAddAccountActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.accounts.AccountAuthenticatorActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String strLJIILIIL;
        long j;
        super.onCreate(bundle);
        this.c = this instanceof AddAccountActivity;
        this.b = getIntent().getStringExtra("accountType");
        C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(this);
        this.a = c810020VjJLJIILJJIL;
        if (c810020VjJLJIILJJIL.isLogin()) {
            try {
                if (this.c) {
                    strLJIILIIL = LIZJ();
                } else {
                    strLJIILIIL = this.a.LJIILIIL();
                }
                if (!TextUtils.isEmpty(strLJIILIIL)) {
                    Account account = new Account(strLJIILIIL, this.b);
                    LIZIZ(AccountManager.get(this), account);
                    C0VUT c0vut = C0VUT.h;
                    Context context = c0vut.c;
                    ((C802740VUf) ((C802710VUc) c0vut.d).LIZ).getClass();
                    if (C447700HaH.LIZLLL().LJI) {
                        j = 900;
                    } else {
                        j = 0;
                    }
                    C0VUT.LIZJ(account, context, j);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.BaseAddAccountActivity", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            }
            finish();
            return;
        }
        LIZLLL();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String strLJIILIIL;
        long j;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 111) {
            try {
                if (this.a.isLogin()) {
                    if (this.c) {
                        strLJIILIIL = LIZJ();
                    } else {
                        strLJIILIIL = this.a.LJIILIIL();
                    }
                    if (!TextUtils.isEmpty(strLJIILIIL)) {
                        Account account = new Account(strLJIILIIL, this.b);
                        LIZ(AccountManager.get(this), account);
                        C0VUT c0vut = C0VUT.h;
                        Context context = c0vut.c;
                        ((C802740VUf) ((C802710VUc) c0vut.d).LIZ).getClass();
                        if (C447700HaH.LIZLLL().LJI) {
                            j = 900;
                        } else {
                            j = 0;
                        }
                        C0VUT.LIZJ(account, context, j);
                        Bundle bundle = new Bundle();
                        bundle.putString("authAccount", strLJIILIIL);
                        bundle.putString("accountType", this.b);
                        setAccountAuthenticatorResult(bundle);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.sy.BaseAddAccountActivity", "com_bytedance_sdk_account_sync_BaseAddAccountActivity__onActivityResult$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        finish();
        SceneContextTracker.pop(zPush);
    }
}
