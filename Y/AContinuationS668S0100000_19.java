package Y;

import X.AnonymousClass0494;
import X.C01Z8;
import X.C0V6E;
import X.C0V6G;
import X.C0V9R;
import X.C0V9S;
import X.C0VB8;
import X.C0VE2;
import X.C0VE4;
import X.C0VEH;
import X.C0VEJ;
import X.C0VHI;
import X.C0VHL;
import X.C0VHP;
import X.C0VHQ;
import X.C0VID;
import X.C0VIE;
import X.C0VIY;
import X.C0VL1;
import X.C0VLU;
import X.C0VMS;
import X.C0VN5;
import X.C0VN6;
import X.C0VND;
import X.C0VNE;
import X.C0VNF;
import X.C0VNH;
import X.C0VNJ;
import X.C0VNK;
import X.C0VNL;
import X.C0VNU;
import X.C0VNX;
import X.C0VO9;
import X.C0VQK;
import X.C0W32;
import X.C0W3K;
import X.C1146250fpE;
import X.C19343610fH;
import X.C793650Uy0;
import X.C799260VGv;
import X.C799420VHl;
import X.C800340VKz;
import X.C800380VLd;
import X.C800460VLl;
import X.C800900VNd;
import X.C800940VNh;
import X.C801540VPp;
import X.C801550VPq;
import X.C821120W2x;
import X.InterfaceC19333710dg;
import X.InterfaceC799370VHg;
import X.InterfaceC800920VNf;
import android.app.Activity;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.LoginDeeplinkActivity;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneService;
import com.ss.android.ugc.aweme.account.business.prefetchphone.SimStateChangedReceiver;
import com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthListActivity;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment;
import com.ss.android.ugc.aweme.account.common.GlobalListener;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.model.ThirdPartyUserInfo;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bridge.PhoneNumInputDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment;
import com.ss.android.ugc.aweme.profile.model.NewUserCount;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.viewmodel.Resource;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AContinuationS668S0100000_19 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            case 15:
                return then$15(this, task);
            case 16:
                return then$16(this, task);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return then$17(this, task);
            case 18:
                return then$18(this, task);
            case 19:
                return then$19(this, task);
            case 20:
                return then$20(this, task);
            case 21:
                return then$21(this, task);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return then$22(this, task);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return then$23(this, task);
            case 24:
                return then$24(this, task);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return then$25(this, task);
            case 26:
                return then$26(this, task);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return then$27(this, task);
            case 28:
                return then$28(this, task);
            case 29:
                return then$29(this, task);
            case 30:
                return then$30(this, task);
            case 31:
                return then$31(this, task);
            case 32:
                return then$32(this, task);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return then$33(this, task);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return then$34(this, task);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return then$35(this, task);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return then$36(this, task);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return then$37(this, task);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return then$38(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Lazy lazy = LoginShowThemeHelperV2.LIZ;
        ((BaseDYLoginActivity) aContinuationS668S0100000_19.l0).c4();
        LoginShowThemeHelperV2.LJFF();
        return Unit.INSTANCE;
    }

    public static final Object then$13(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        ((TwoStepAuthListActivity) aContinuationS668S0100000_19.l0).onBackPressed();
        return Unit.INSTANCE;
    }

    public static final Object then$25(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Bundle bundle = (Bundle) aContinuationS668S0100000_19.l0;
        List<C0VL1> list = C0VIY.LIZ;
        C800340VKz.LIZIZ(bundle);
        return task.getResult();
    }

    public static final Object then$35(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Runnable runnable = (Runnable) aContinuationS668S0100000_19.l0;
        if (runnable != null) {
            runnable.run();
            return null;
        }
        return null;
    }

    public AContinuationS668S0100000_19(Bundle bundle, int i) {
        this.$t = i;
        if (25 - i != 0) {
            this.l0 = bundle;
        } else {
            this.l0 = bundle;
        }
    }

    public static final Object then$26(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        if (!task.isFaulted()) {
            C0VMS.LIZLLL(C0VLU.LIZ());
            C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
            Bundle bundle = (Bundle) aContinuationS668S0100000_19.l0;
            c800380VLdLJIILJJIL.getClass();
            return C800380VLd.LIZ(bundle);
        }
        return task;
    }

    public static final Object then$27(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Bundle bundle = (Bundle) aContinuationS668S0100000_19.l0;
        if (bundle == null) {
            bundle = new Bundle();
        }
        C800460VLl.LJIILJJIL().getClass();
        return C800380VLd.LIZIZ(bundle);
    }

    public static final Object then$28(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        User userLIZJ = (User) task.getResult();
        if (userLIZJ == null) {
            userLIZJ = C800460VLl.LIZJ();
        }
        C800460VLl.LJII(userLIZJ);
        C0VID c0vid = (C0VID) aContinuationS668S0100000_19.l0;
        if (c0vid != null) {
            Intrinsics.checkNotNull(userLIZJ);
            c0vid.onResponse(userLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$30(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        View viewFindViewById = ((PhoneNumInputDialog) aContinuationS668S0100000_19.l0).findViewById(R.id.hwj);
        if (viewFindViewById != null) {
            viewFindViewById.requestFocus();
            KeyboardUtils.openKeyboardImplicit(viewFindViewById);
            return null;
        }
        return null;
    }

    public static final Object then$33(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        String uid = ((User) aContinuationS668S0100000_19.l0).getUid();
        if (uid == null) {
            uid = "";
        }
        LoginMethodManager.LJIIIZ(uid);
        return Unit.INSTANCE;
    }

    public static final Object then$36(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        if (C0VO9.LJ(task)) {
            ((Function1) aContinuationS668S0100000_19.l0).invoke(task.getResult());
        } else {
            ((Function1) aContinuationS668S0100000_19.l0).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS668S0100000_19(Function1 function1, int i) {
        this.$t = i;
        switch (i) {
            case 7:
            case 8:
                this.l0 = function1;
                break;
            default:
                this.l0 = function1;
                break;
        }
    }

    public static final Object then$12(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Lazy<PrefetchPhoneService> lazy = PrefetchPhoneService.LJII;
        if (!C0VEJ.LIZ().LJ() && !SimStateChangedReceiver.LIZJ.get()) {
            ((SimStateChangedReceiver) aContinuationS668S0100000_19.l0).LIZIZ("SimStateReciever", null, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$24(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        C0VQK c0vqk = (C0VQK) aContinuationS668S0100000_19.l0;
        if (((BaseBundle) task.getResult()).getBoolean("need_restart", false)) {
            if (c0vqk != null) {
                c0vqk.onSuccess();
            }
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "AccountServiceUserOperate_lambda$runAfterSwitchAccount$2");
            transmitHandler.post(new ARunnableS355S0100000_19(task, 10));
            return null;
        }
        if (c0vqk == null) {
            return null;
        }
        c0vqk.onSuccess();
        return null;
    }

    public static final Object then$29(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        boolean z;
        Function function = (Function) aContinuationS668S0100000_19.l0;
        if (C0VO9.LJ(task) && ((Boolean) task.getResult()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        function.apply(Boolean.valueOf(z));
        return null;
    }

    public static final Object then$32(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        MutableLiveData mutableLiveData = (MutableLiveData) aContinuationS668S0100000_19.l0;
        if (task.isFaulted()) {
            task.getError();
            mutableLiveData.setValue(new Resource(Resource.Status.ERROR, null));
            return null;
        }
        mutableLiveData.setValue(new Resource(Resource.Status.SUCCESS, (NewUserCount) task.getResult()));
        return null;
    }

    public static final Object then$4(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        AuthorizeActivity authorizeActivity = (AuthorizeActivity) aContinuationS668S0100000_19.l0;
        authorizeActivity.getClass();
        ((BaseBundle) task.getResult()).putString("platform", authorizeActivity.k.LJ());
        ((BaseBundle) task.getResult()).putBoolean("show_fill_detail", false);
        return task.getResult();
    }

    public static final Object then$5(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        User user = (User) aContinuationS668S0100000_19.l0;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C0VIE.LIZ();
        } else {
            LoginMethodManager.LJIIL(user.getUid());
            LoginMethodManager.LJIILJJIL(user);
        }
        return task.getResult();
    }

    public static final Object then$6(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        User user = (User) aContinuationS668S0100000_19.l0;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            C0VIE.LIZ();
        } else {
            LoginMethodManager.LJIIL(user.getUid());
            LoginMethodManager.LJIILJJIL(user);
        }
        return task.getResult();
    }

    public static final Object then$7(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Function1 function1 = (Function1) aContinuationS668S0100000_19.l0;
        if (task.isCompleted()) {
            try {
                if (C801550VPq.LIZLLL(new JSONObject((String) task.getResult()))) {
                    function1.invoke(Boolean.TRUE);
                } else {
                    function1.invoke(Boolean.FALSE);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.log14", "lam1hot1cal14", "java/lang/Exception", ProfileManager.VERSION);
                function1.invoke(Boolean.FALSE);
                return null;
            }
        }
        function1.invoke(Boolean.FALSE);
        return null;
    }

    public static final Object then$8(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Function1 function1 = (Function1) aContinuationS668S0100000_19.l0;
        if (task.isCompleted()) {
            try {
                if (C801540VPp.LIZLLL(new JSONObject((String) task.getResult()))) {
                    function1.invoke(Boolean.TRUE);
                } else {
                    function1.invoke(Boolean.FALSE);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.DySaasLogoutProcessor", "lam1hot1cal14", "java/lang/Exception", ProfileManager.VERSION);
                function1.invoke(Boolean.FALSE);
                return null;
            }
        }
        function1.invoke(Boolean.FALSE);
        return null;
    }

    public AContinuationS668S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$18(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        TextView textView = null;
        if (!C0VO9.LJ(task)) {
            return null;
        }
        TextView textView2 = ((C0VNK) aContinuationS668S0100000_19.l0).j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsContentText");
            textView2 = null;
        }
        textView2.setText(((C0VNK) aContinuationS668S0100000_19.l0).r);
        TextView textView3 = ((C0VNK) aContinuationS668S0100000_19.l0).k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsTargetText");
        } else {
            textView = textView3;
        }
        textView.setText(((C0VNK) aContinuationS668S0100000_19.l0).s);
        C0VNK c0vnk = (C0VNK) aContinuationS668S0100000_19.l0;
        c0vnk.getClass();
        C800940VNh c800940VNh = new C800940VNh(5000L, new C800900VNd(c0vnk));
        c0vnk.o = c800940VNh;
        c800940VNh.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$19(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        if (C0VO9.LJ(task) && !StringsKt__StringsJVMKt.equals("error", ((C0VNX) task.getResult()).LIZIZ(), true)) {
            C0VNU c0vnuLIZ = ((C0VNX) task.getResult()).LIZ();
            if (c0vnuLIZ == null) {
                return Boolean.FALSE;
            }
            ((C0VNK) aContinuationS668S0100000_19.l0).r = c0vnuLIZ.LIZIZ();
            ((C0VNK) aContinuationS668S0100000_19.l0).s = c0vnuLIZ.LIZ();
            ((C0VNK) aContinuationS668S0100000_19.l0).q = c0vnuLIZ.LIZJ();
            return Boolean.valueOf((!TextUtils.isEmpty(((C0VNK) aContinuationS668S0100000_19.l0).r)) & (!TextUtils.isEmpty(((C0VNK) aContinuationS668S0100000_19.l0).s)) & (!TextUtils.isEmpty(((C0VNK) aContinuationS668S0100000_19.l0).q)));
        }
        return Boolean.FALSE;
    }

    public static final Object then$2(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        ((LoginDeeplinkActivity) aContinuationS668S0100000_19.l0).getIntent().removeExtra("from_deeplink_uri");
        MultiAccountsDataManager multiAccountsDataManager = MultiAccountsDataManager.LIZ;
        int size = ((List) task.getResult()).size();
        multiAccountsDataManager.getClass();
        if (size >= 6) {
            LoginDeeplinkActivity loginDeeplinkActivity = (LoginDeeplinkActivity) aContinuationS668S0100000_19.l0;
            DmtToast.makeNeutralToast(loginDeeplinkActivity, loginDeeplinkActivity.getString(R.string.__res_0x7f110893)).show();
        } else {
            LoginDeeplinkActivity loginDeeplinkActivity2 = (LoginDeeplinkActivity) aContinuationS668S0100000_19.l0;
            loginDeeplinkActivity2.getClass();
            GlobalListener.LIZ(14);
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(loginDeeplinkActivity2);
            loginParamBuilder.setEnterFrom("deeplink");
            loginParamBuilder.setEnterMethod("deeplink");
            loginParamBuilder.LIZLLL = loginDeeplinkActivity2.getIntent().getExtras();
            iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
        }
        ((LoginDeeplinkActivity) aContinuationS668S0100000_19.l0).finish();
        return Unit.INSTANCE;
    }

    public static final Object then$20(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        TextView textView = null;
        if (!C0VO9.LJ(task) || !Intrinsics.areEqual(task.getResult(), Boolean.TRUE)) {
            return null;
        }
        TextView textView2 = ((C0VNK) aContinuationS668S0100000_19.l0).j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsContentText");
            textView2 = null;
        }
        textView2.setText(((C0VNK) aContinuationS668S0100000_19.l0).r);
        TextView textView3 = ((C0VNK) aContinuationS668S0100000_19.l0).k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smsTargetText");
        } else {
            textView = textView3;
        }
        textView.setText(((C0VNK) aContinuationS668S0100000_19.l0).s);
        C0VNK c0vnk = (C0VNK) aContinuationS668S0100000_19.l0;
        c0vnk.getClass();
        C800940VNh c800940VNh = new C800940VNh(5000L, new C800900VNd(c0vnk));
        c0vnk.o = c800940VNh;
        c800940VNh.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object then$38(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Runnable runnable = ((C0VHL) aContinuationS668S0100000_19.l0).LJI;
        if (runnable != null) {
            runnable.run();
        }
        if (C0VO9.LJ(task) && ((Boolean) task.getResult()).booleanValue()) {
            return null;
        }
        C0VHP c0vhp = C0VHQ.LIZ;
        int i = ((C0VHL) aContinuationS668S0100000_19.l0).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel_login: ");
        sb.append(task.getError());
        c0vhp.LJIIJ(i, ((C0VHL) aContinuationS668S0100000_19.l0).LJFF, StringBuilderCache.release(sb), false);
        ToastUtils.showToast(((C0VHL) aContinuationS668S0100000_19.l0).LIZ, R.string.__res_0x7f11549a);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$10(Y.AContinuationS668S0100000_19 r8, bolts.Task r9) {
        /*
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Check phone state result, unusable: "
            r2.append(r0)
            r1 = 0
            r6 = r9
            if (r6 == 0) goto L90
            java.lang.Object r0 = r6.getResult()
            X.0V9S r0 = (X.C0V9S) r0
            if (r0 == 0) goto L90
            X.0V9R r0 = r0.LIZ()
            if (r0 == 0) goto L90
            boolean r0 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L23:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            boolean r0 = X.C0VO9.LJ(r6)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r6.getResult()
            X.0V9S r0 = (X.C0V9S) r0
            if (r0 == 0) goto L82
            X.0V9R r0 = r0.LIZ()
            if (r0 == 0) goto L82
            int r4 = r0.LIZ()
            if (r4 != 0) goto L83
            r3 = 0
        L44:
            java.lang.String r7 = ""
        L46:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic) r0
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic) r0
            X.0VB8 r0 = r0.R
            if (r0 == 0) goto L60
            androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.a
            if (r0 == 0) goto L60
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber r1 = (com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber) r1
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            X.C0V6G.LIZLLL(r2, r1, r0)
            if (r3 == 0) goto L7f
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic) r0
            X.0V6E r0 = r0.P0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.jvm.internal.ALambdaS34S1201000_19 r3 = new kotlin.jvm.internal.ALambdaS34S1201000_19
            java.lang.Object r5 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic r5 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic) r5
            r8 = 1
            r3.<init>(r4, r5, r6, r7, r8)
            r0.LIZ(r3)
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L82:
            r4 = -1
        L83:
            r3 = 1
            r0 = 5
            if (r4 == r0) goto L8d
            r0 = 6
            if (r4 != r0) goto L44
            java.lang.String r7 = "ZJ20007"
            goto L46
        L8d:
            java.lang.String r7 = "ZJ20004"
            goto L46
        L90:
            r0 = r1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS668S0100000_19.then$10(Y.AContinuationS668S0100000_19, bolts.Task):java.lang.Object");
    }

    public static final Object then$11(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Boolean boolValueOf;
        boolean zLIZLLL;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        C0V9R c0v9rLIZ;
        C0V9S c0v9s;
        C0V9R c0v9rLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Check phone state result, unusable: ");
        PhoneNumberUtil.PhoneNumber value = null;
        if (task != null && (c0v9s = (C0V9S) task.getResult()) != null && (c0v9rLIZ2 = c0v9s.LIZ()) != null) {
            boolValueOf = Boolean.valueOf(c0v9rLIZ2.LIZLLL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (C0VO9.LJ(task)) {
            C0V9S c0v9s2 = (C0V9S) task.getResult();
            if (c0v9s2 != null && (c0v9rLIZ = c0v9s2.LIZ()) != null) {
                zLIZLLL = c0v9rLIZ.LIZLLL();
            } else {
                zLIZLLL = false;
            }
            FragmentActivity activity = ((SmsLoginInputSmsPadDialog) aContinuationS668S0100000_19.l0).getActivity();
            C0VB8 c0vb8 = ((SmsLoginInputSmsPadDialog) aContinuationS668S0100000_19.l0).phoneNumber;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
                value = mediatorLiveData.getValue();
            }
            C0V6G.LIZLLL(activity, value, Boolean.valueOf(zLIZLLL));
            if (zLIZLLL) {
                C0V6E c0v6e = ((SmsLoginInputSmsPadDialog) aContinuationS668S0100000_19.l0).showPhoneStateTask;
                Intrinsics.checkNotNull(c0v6e);
                c0v6e.LIZ(new ALambdaS544S0200000_19((SmsLoginInputSmsPadDialog) aContinuationS668S0100000_19.l0, (SmsLoginInputSmsPadDialog) task, (Task<C0V9S>) 28));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$14(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        if (!C0VO9.LJ(task)) {
            return null;
        }
        int iDp2px = UnitUtils.dp2px(20.0d);
        Iterator it = ((ArrayList) task.getResult()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0VNH c0vnh = (C0VNH) next;
            AnonymousClass0494 anonymousClass0494 = new AnonymousClass0494(((C0VNF) aContinuationS668S0100000_19.l0).LIZIZ());
            int i = c0vnh.LIZ;
            anonymousClass0494.c = c0vnh.LIZIZ;
            anonymousClass0494.a.setImageResource(i);
            anonymousClass0494.b.setText(anonymousClass0494.c);
            anonymousClass0494.setId(c0vnh.LIZ);
            SceneContextHookUtil.setViewInvokePoint(anonymousClass0494, "com.ss.android.ugc.aweme.account.business.twostep.ThirdPartyAuthenticator$loadAppList$2.then()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0494, new LinearLayout.LayoutParams(-1, -2));
            anonymousClass0494.setBackgroundResource(R.color.BGPrimary);
            anonymousClass0494.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
            ACListenerS56S0100000_19 aCListenerS56S0100000_19 = ((C0VNF) aContinuationS668S0100000_19.l0).i;
            if (aCListenerS56S0100000_19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemClickListener");
                aCListenerS56S0100000_19 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anonymousClass0494, aCListenerS56S0100000_19);
            LinearLayout linearLayout = ((C0VNF) aContinuationS668S0100000_19.l0).h;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appListLayout");
                linearLayout = null;
            }
            linearLayout.addView(anonymousClass0494);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$15(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        String lowerCase;
        Integer numLIZ;
        String strLIZIZ;
        if (!C0VO9.LJ(task)) {
            ((C0VNF) aContinuationS668S0100000_19.l0).LJFF(null, "TwoStepAuthApi.verifyThirdParty bolts Task error");
            return null;
        }
        C0VNE c0vne = (C0VNE) task.getResult();
        String strLIZIZ2 = c0vne.LIZIZ();
        if (strLIZIZ2 != null) {
            lowerCase = strLIZIZ2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (TextUtils.equals(lowerCase, "success") && c0vne.LIZ() != null && !TextUtils.isEmpty(c0vne.LIZ().LIZJ())) {
            C0VNF c0vnf = (C0VNF) aContinuationS668S0100000_19.l0;
            String strLIZJ = c0vne.LIZ().LIZJ();
            c0vnf.getClass();
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", c0vnf.g);
            c793650Uy0.LJFF("verify_way", "third_party_verify");
            c793650Uy0.LIZ(1, "verify_pass");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.ThirdPartyAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.ThirdPartyAuthenticator", "onThirdPartySuccess", "(Ljava/lang/String;)V", "0");
            c0vnf.LIZ();
            InterfaceC800920VNf interfaceC800920VNf = c0vnf.b;
            if (interfaceC800920VNf != null) {
                interfaceC800920VNf.onSuccess(strLIZJ);
            }
            return Unit.INSTANCE;
        }
        C0VND c0vndLIZ = c0vne.LIZ();
        if (c0vndLIZ != null) {
            numLIZ = c0vndLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        C0VND c0vndLIZ2 = c0vne.LIZ();
        if (c0vndLIZ2 != null) {
            strLIZIZ = c0vndLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ((C0VNF) aContinuationS668S0100000_19.l0).LJFF(numLIZ, strLIZIZ);
        return null;
    }

    public static final Object then$16(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        String lowerCase;
        Integer numLIZ;
        String strLIZIZ;
        if (!C0VO9.LJ(task)) {
            ((TwoStepAuthListFragment) aContinuationS668S0100000_19.l0).YV(null, "TwoStepAuthApi.verifyThirdParty bolts Task error");
            return null;
        }
        C0VNE c0vne = (C0VNE) task.getResult();
        String strLIZIZ2 = c0vne.LIZIZ();
        if (strLIZIZ2 != null) {
            lowerCase = strLIZIZ2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (TextUtils.equals(lowerCase, "success") && c0vne.LIZ() != null && !TextUtils.isEmpty(c0vne.LIZ().LIZJ())) {
            AccountLog.LIZJ("TwoStepAuthListFragment", "第三方验证成功");
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", ((TwoStepAuthListFragment) aContinuationS668S0100000_19.l0).f8447O);
            c793650Uy0.LJFF("verify_way", "third_party_verify");
            c793650Uy0.LIZ(1, "verify_pass");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment$onThirdPartyAuthSuccessfullyToVerify$1", "then", "(Lbolts/Task;)Ljava/lang/Object;", "0");
            InterfaceC800920VNf interfaceC800920VNf = ((TwoStepAuthListFragment) aContinuationS668S0100000_19.l0).N;
            if (interfaceC800920VNf == null) {
                return null;
            }
            interfaceC800920VNf.onSuccess(c0vne.LIZ().LIZJ());
            return Unit.INSTANCE;
        }
        C0VND c0vndLIZ = c0vne.LIZ();
        if (c0vndLIZ != null) {
            numLIZ = c0vndLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        C0VND c0vndLIZ2 = c0vne.LIZ();
        if (c0vndLIZ2 != null) {
            strLIZIZ = c0vndLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ((TwoStepAuthListFragment) aContinuationS668S0100000_19.l0).YV(numLIZ, strLIZIZ);
        return null;
    }

    public static final Object then$17(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        String lowerCase;
        Integer numLIZ;
        String strLIZIZ;
        if (!C0VO9.LJ(task)) {
            ((C0VNJ) aContinuationS668S0100000_19.l0).LJFF(null, "TwoStepAuthApi.verifyPassword bolts Task error", null);
            return null;
        }
        C0VNE c0vne = (C0VNE) task.getResult();
        String strLIZIZ2 = c0vne.LIZIZ();
        if (strLIZIZ2 != null) {
            lowerCase = strLIZIZ2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (TextUtils.equals(lowerCase, "success") && c0vne.LIZ() != null && !TextUtils.isEmpty(c0vne.LIZ().LIZJ())) {
            C0VNJ c0vnj = (C0VNJ) aContinuationS668S0100000_19.l0;
            String strLIZJ = c0vne.LIZ().LIZJ();
            c0vnj.getClass();
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", c0vnj.g);
            c793650Uy0.LJFF("verify_way", "code_verify");
            c793650Uy0.LIZ(1, "verify_pass");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.PasswordAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.PasswordAuthenticator", "onPasswordVerified", "(Ljava/lang/String;)V", "0");
            c0vnj.LIZ();
            InterfaceC800920VNf interfaceC800920VNf = c0vnj.b;
            if (interfaceC800920VNf != null) {
                interfaceC800920VNf.onSuccess(strLIZJ);
            }
            return Unit.INSTANCE;
        }
        C0VND c0vndLIZ = c0vne.LIZ();
        if (c0vndLIZ != null) {
            numLIZ = c0vndLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        C0VND c0vndLIZ2 = c0vne.LIZ();
        if (c0vndLIZ2 != null) {
            strLIZIZ = c0vndLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ((C0VNJ) aContinuationS668S0100000_19.l0).LJFF(numLIZ, strLIZIZ, strLIZIZ);
        return null;
    }

    public static final Object then$21(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        String lowerCase;
        Integer numLIZ;
        String strLIZIZ;
        if (!C0VO9.LJ(task)) {
            ((C0VNK) aContinuationS668S0100000_19.l0).LJI(null, "TwoStepAuthApi.verifySms bolts Task error", null);
            return null;
        }
        C0VNE c0vne = (C0VNE) task.getResult();
        String strLIZIZ2 = c0vne.LIZIZ();
        if (strLIZIZ2 != null) {
            lowerCase = strLIZIZ2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (TextUtils.equals(lowerCase, "success") && c0vne.LIZ() != null && !TextUtils.isEmpty(c0vne.LIZ().LIZJ())) {
            C0VNK c0vnk = (C0VNK) aContinuationS668S0100000_19.l0;
            String strLIZJ = c0vne.LIZ().LIZJ();
            c0vnk.getClass();
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", c0vnk.g);
            c793650Uy0.LJFF("verify_way", "sms_verify");
            c793650Uy0.LIZ(1, "verify_pass");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "com.ss.android.ugc.aweme.account.business.twostep.SendSmsAuthenticator", "onSmsVerified", "(Ljava/lang/String;)V", "0");
            c0vnk.LIZ();
            DmtToast.makeNeutralToast(c0vnk.LIZIZ(), R.string.__res_0x7f11070d).show();
            c0vnk.f2335t = true;
            Task.delay(1000L).continueWith(new AContinuationS93S1100000_19(c0vnk, strLIZJ, 1));
            return Unit.INSTANCE;
        }
        C0VND c0vndLIZ = c0vne.LIZ();
        if (c0vndLIZ != null) {
            numLIZ = c0vndLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        C0VND c0vndLIZ2 = c0vne.LIZ();
        if (c0vndLIZ2 != null) {
            strLIZIZ = c0vndLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ((C0VNK) aContinuationS668S0100000_19.l0).LJI(numLIZ, strLIZIZ, strLIZIZ);
        return null;
    }

    public static final Object then$22(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        String strLIZ;
        String strLIZ2;
        C800940VNh c800940VNh = null;
        if (C0VO9.LJ(task) && !StringsKt__StringsJVMKt.equals("error", ((C0VN6) task.getResult()).LIZIZ(), true)) {
            ((C0VNL) aContinuationS668S0100000_19.l0).LIZ();
            C800940VNh c800940VNh2 = ((C0VNL) aContinuationS668S0100000_19.l0).i;
            if (c800940VNh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownTimer");
            } else {
                c800940VNh = c800940VNh2;
            }
            c800940VNh.LIZ();
            return c800940VNh;
        }
        TextView textView = ((C0VNL) aContinuationS668S0100000_19.l0).j;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resendCodeBtn");
            textView = null;
        }
        textView.setEnabled(true);
        Exception error = task.getError();
        if (error == null) {
            C0VN5 c0vn5LIZ = ((C0VN6) task.getResult()).LIZ();
            if (c0vn5LIZ != null) {
                strLIZ2 = c0vn5LIZ.LIZ();
            } else {
                strLIZ2 = null;
            }
            error = new Exception(strLIZ2);
        }
        error.toString();
        C0VNL c0vnl = (C0VNL) aContinuationS668S0100000_19.l0;
        Exception error2 = task.getError();
        if (error2 == null || (strLIZ = error2.getMessage()) == null) {
            C0VN5 c0vn5LIZ2 = ((C0VN6) task.getResult()).LIZ();
            if (c0vn5LIZ2 != null) {
                strLIZ = c0vn5LIZ2.LIZ();
            } else {
                strLIZ = null;
            }
        }
        c0vnl.LJII(null, strLIZ);
        return null;
    }

    public static final Object then$23(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        Integer numLIZ;
        String strLIZIZ;
        ((C0VNL) aContinuationS668S0100000_19.l0).LJI(true);
        if (!C0VO9.LJ(task)) {
            ((C0VNL) aContinuationS668S0100000_19.l0).LJII(null, "TwoStepAuthApi.verifySmsCode bolts Task error");
            return null;
        }
        C0VNE c0vne = (C0VNE) task.getResult();
        if (StringsKt__StringsJVMKt.equals("success", c0vne.LIZIZ(), true) && c0vne.LIZ() != null && !TextUtils.isEmpty(c0vne.LIZ().LIZJ())) {
            C0VNL c0vnl = (C0VNL) aContinuationS668S0100000_19.l0;
            String strLIZJ = c0vne.LIZ().LIZJ();
            c0vnl.LIZ();
            if (c0vnl.h) {
                DmtToast.makeNeutralToast(c0vnl.LIZIZ(), R.string.__res_0x7f113430).show();
            }
            c0vnl.o = true;
            Task.delay(1000L).continueWith(new AContinuationS93S1100000_19(c0vnl, strLIZJ, 2));
            return Unit.INSTANCE;
        }
        C0VND c0vndLIZ = c0vne.LIZ();
        if (c0vndLIZ != null) {
            numLIZ = c0vndLIZ.LIZ();
        } else {
            numLIZ = null;
        }
        C0VND c0vndLIZ2 = c0vne.LIZ();
        if (c0vndLIZ2 != null) {
            strLIZIZ = c0vndLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        ((C0VNL) aContinuationS668S0100000_19.l0).LJII(numLIZ, strLIZIZ);
        ((C0VNL) aContinuationS668S0100000_19.l0).LJI(true);
        return null;
    }

    public static final Object then$3(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        AuthorizeActivity authorizeActivity = (AuthorizeActivity) aContinuationS668S0100000_19.l0;
        authorizeActivity.getClass();
        boolean z = false;
        if (task.isFaulted()) {
            AccountLoginAlogHelper.LIZJ("", "cancel", AccountLoginAlogHelper.ALogLoginPart.USER_OPERATOR_AFTER_LOGIN, AccountLoginAlogHelper.ALogLoginMethod.THIRD_PARTY);
            authorizeActivity.Y3(0, new Intent());
            return null;
        }
        C800460VLl.LJII(C800460VLl.LIZJ());
        authorizeActivity.Y3(-1, new Intent());
        GlobalListener.LIZ(1);
        User userLIZJ = C800460VLl.LIZJ();
        if (authorizeActivity.getIntent().getBooleanExtra("need_remember_login_method", true)) {
            String uid = userLIZJ.getUid();
            String str = authorizeActivity.c;
            ThirdPartyUserInfo thirdPartyUserInfoFrom = ThirdPartyUserInfo.from(userLIZJ);
            if (!TextUtils.isEmpty(authorizeActivity.getIntent().getStringExtra("setting_page")) && authorizeActivity.getIntent().getStringExtra("setting_page").equals("feedback_faq_list_page")) {
                z = true;
            }
            LoginMethodManager.LJIIJJI(new TPLoginMethod(uid, str, thirdPartyUserInfoFrom, z));
        }
        if (C800460VLl.LJI()) {
            AccountLoginAlogHelper accountLoginAlogHelper = AccountLoginAlogHelper.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("login success, extra: ");
            sb.append("");
            accountLoginAlogHelper.LIZIZ(StringBuilderCache.release(sb));
            C800460VLl.LJIIL(1, 1, "");
        }
        return task.getResult();
    }

    public static final Object then$34(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        List<TrustUserResponseModel> listLIZ;
        if (C0VO9.LJ(task) && ((C0VE2) task.getResult()).LIZIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((C0VEH) aContinuationS668S0100000_19.l0).LIZIZ(jCurrentTimeMillis);
            C0VE4 c0ve4LIZ = ((C0VE2) task.getResult()).LIZ();
            if (c0ve4LIZ != null && (listLIZ = c0ve4LIZ.LIZ()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZ) {
                    if (((TrustUserResponseModel) obj).LJII()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    TrustUserResponseModel trustUserResponseModel = (TrustUserResponseModel) it.next();
                    trustUserResponseModel.LJFF(jCurrentTimeMillis);
                    arrayList2.add(trustUserResponseModel);
                }
                ((C0VEH) aContinuationS668S0100000_19.l0).LIZ(CollectionsKt___CollectionsKt.toList(arrayList2));
            }
        }
        return task.getResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$9(Y.AContinuationS668S0100000_19 r8, bolts.Task r9) {
        /*
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment) r0
            r0.getClass()
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Check phone state result, unusable: "
            r2.append(r0)
            r1 = 0
            r6 = r9
            if (r6 == 0) goto L97
            java.lang.Object r0 = r6.getResult()
            X.0V9S r0 = (X.C0V9S) r0
            if (r0 == 0) goto L97
            X.0V9R r0 = r0.LIZ()
            if (r0 == 0) goto L97
            boolean r0 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L2a:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            boolean r0 = X.C0VO9.LJ(r6)
            if (r0 == 0) goto L86
            java.lang.Object r0 = r6.getResult()
            X.0V9S r0 = (X.C0V9S) r0
            if (r0 == 0) goto L89
            X.0V9R r0 = r0.LIZ()
            if (r0 == 0) goto L89
            int r4 = r0.LIZ()
            if (r4 != 0) goto L8a
            r3 = 0
        L4b:
            java.lang.String r7 = ""
        L4d:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment) r0
            androidx.fragment.app.FragmentActivity r2 = r0.getActivity()
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment) r0
            X.0VB8 r0 = r0.Z
            if (r0 == 0) goto L67
            androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.a
            if (r0 == 0) goto L67
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber r1 = (com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber) r1
        L67:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            X.C0V6G.LIZLLL(r2, r1, r0)
            if (r3 == 0) goto L86
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment) r0
            X.0V6E r0 = r0.f8422X
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.jvm.internal.ALambdaS34S1201000_19 r3 = new kotlin.jvm.internal.ALambdaS34S1201000_19
            java.lang.Object r5 = r8.l0
            com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment r5 = (com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment) r5
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r0.LIZ(r3)
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L89:
            r4 = -1
        L8a:
            r3 = 1
            r0 = 5
            if (r4 == r0) goto L94
            r0 = 6
            if (r4 != r0) goto L4b
            java.lang.String r7 = "ZJ20007"
            goto L4d
        L94:
            java.lang.String r7 = "ZJ20004"
            goto L4d
        L97:
            r0 = r1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS668S0100000_19.then$9(Y.AContinuationS668S0100000_19, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015b A[EDGE_INSN: B:74:0x015b->B:56:0x015b BREAK  A[LOOP:1: B:44:0x012d->B:77:0x012d]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS668S0100000_19 r19, bolts.Task r20) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS668S0100000_19.then$0(Y.AContinuationS668S0100000_19, bolts.Task):java.lang.Object");
    }

    public static final Object then$31(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        int iLIZ;
        RawFindFriendsFragment rawFindFriendsFragment = (RawFindFriendsFragment) aContinuationS668S0100000_19.l0;
        if (rawFindFriendsFragment.isViewValid()) {
            try {
                if (!C19343610fH.LIZIZ.LIZIZ().LIZ()) {
                    C01Z8 c01z8 = C01Z8.LIZIZ;
                    Integer uploadContactsNoticeTimes = c01z8.LIZ.getUploadContactsNoticeTimes();
                    Integer uploadContactsNoticeInterval = c01z8.LIZ.getUploadContactsNoticeInterval();
                    if (uploadContactsNoticeTimes == null || uploadContactsNoticeTimes.intValue() != 0) {
                        if (uploadContactsNoticeInterval == null || uploadContactsNoticeInterval.intValue() != 0) {
                            long jLJII = rawFindFriendsFragment.vV().LJII();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - jLJII >= uploadContactsNoticeInterval.intValue() * 1000) {
                                int iLJI = rawFindFriendsFragment.vV().LJI();
                                if ((jLJII == 0 || iLJI >= uploadContactsNoticeTimes.intValue()) && (iLIZ = rawFindFriendsFragment.vV().LIZ()) < 4) {
                                    rawFindFriendsFragment.vV().LIZJ(jCurrentTimeMillis);
                                    rawFindFriendsFragment.vV().LJFF(iLIZ + 1);
                                    rawFindFriendsFragment.vV().LIZLLL(0);
                                    C19343610fH c19343610fH = C19343610fH.LIZIZ;
                                    if (c19343610fH.LIZIZ().LIZLLL() == 2) {
                                        InterfaceC19333710dg interfaceC19333710dgLIZ = c19343610fH.LIZ();
                                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                                        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                                        TokenCert tokenCertWith = TokenCert.Companion.with(rawFindFriendsFragment.F);
                                        C1146250fpE c1146250fpE = new C1146250fpE();
                                        c1146250fpE.LIZJ("personal_homepage");
                                        c1146250fpE.LJ("find_friends");
                                        C821120W2x c821120W2x = new C821120W2x(validTopActivity, tokenCertWith, c1146250fpE.LIZ());
                                        c821120W2x.LJ = true;
                                        c821120W2x.LJFF = false;
                                        c821120W2x.LJI = false;
                                        interfaceC19333710dgLIZ.LJIIJ(c821120W2x.LIZ());
                                        return null;
                                    }
                                    if (!rawFindFriendsFragment.vV().LJ()) {
                                        FragmentActivity activity = rawFindFriendsFragment.getActivity();
                                        if (activity == null) {
                                            return null;
                                        }
                                        C0W3K c0w3kLIZIZ = c19343610fH.LIZIZ();
                                        TokenCert tokenCertWith2 = TokenCert.Companion.with(rawFindFriendsFragment.F);
                                        C1146250fpE c1146250fpE2 = new C1146250fpE();
                                        c1146250fpE2.LIZJ("find_friends");
                                        C0W32 c0w32 = new C0W32(activity, tokenCertWith2, c1146250fpE2.LIZ());
                                        c0w32.LIZLLL = 2;
                                        c0w32.LJI = false;
                                        c0w32.LJFF = false;
                                        c0w3kLIZIZ.LJI(c0w32.LIZ());
                                        return null;
                                    }
                                    FragmentActivity activity2 = rawFindFriendsFragment.getActivity();
                                    if (activity2 == null) {
                                        return null;
                                    }
                                    InterfaceC19333710dg interfaceC19333710dgLIZ2 = c19343610fH.LIZ();
                                    C1146250fpE c1146250fpE3 = new C1146250fpE();
                                    c1146250fpE3.LIZJ("");
                                    c1146250fpE3.LJ("find_friends");
                                    interfaceC19333710dgLIZ2.LJIIIIZZ(activity2, c1146250fpE3.LIZ());
                                    return null;
                                }
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.raw8", "neespedi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static final Object then$37(AContinuationS668S0100000_19 aContinuationS668S0100000_19, Task task) {
        int i;
        BaseLoginMethod phoneLoginMethod;
        LoginMethodName loginMethodName;
        if (!C0VO9.LJ(task)) {
            return Boolean.FALSE;
        }
        JSONObject jSONObject = new JSONObject((String) task.getResult());
        LoginMethodName loginMethodName2 = null;
        String strQueryString = JsonUtils.queryString(jSONObject, "message", null);
        if (jSONObject.has("message") && !TextUtils.equals(strQueryString, "error")) {
            User userLIZIZ = UserApi.LIZIZ(null, true, "LoginCallbackManager_onAccountBeingRemoved");
            C800460VLl.LIZ().updateCurUser(userLIZIZ, "LoginCallbackManager_onAccountBeingRemoved");
            C0VMS.LIZJ();
            C0VHL c0vhl = (C0VHL) aContinuationS668S0100000_19.l0;
            if (c0vhl.LIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Login method: ");
                BaseLoginMethod baseLoginMethod = c0vhl.LIZLLL;
                if (baseLoginMethod != null) {
                    loginMethodName2 = baseLoginMethod.getLoginMethodName();
                }
                sb.append(loginMethodName2);
                StringBuilderCache.release(sb);
                BaseLoginMethod baseLoginMethod2 = c0vhl.LIZLLL;
                if (baseLoginMethod2 != null && (loginMethodName = baseLoginMethod2.getLoginMethodName()) != null) {
                    i = C799260VGv.LIZ[loginMethodName.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            BaseLoginMethod baseLoginMethod3 = c0vhl.LIZLLL;
                            Intrinsics.checkNotNull(baseLoginMethod3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.TPLoginMethod");
                            TPLoginMethod tPLoginMethod = (TPLoginMethod) baseLoginMethod3;
                            String uid = userLIZIZ.getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            String platform = tPLoginMethod.getPlatform();
                            C0VHI c0vhi = ThirdPartyUserInfo.Companion;
                            Intrinsics.checkNotNull(userLIZIZ);
                            c0vhi.getClass();
                            ThirdPartyUserInfo thirdPartyUserInfoLIZ = C0VHI.LIZ(userLIZIZ);
                            CommonUserInfo.Companion.getClass();
                            phoneLoginMethod = new TPLoginMethod(uid, platform, thirdPartyUserInfoLIZ, false, C799420VHl.LIZ(userLIZIZ));
                        }
                    } else {
                        BaseLoginMethod baseLoginMethod4 = c0vhl.LIZLLL;
                        Intrinsics.checkNotNull(baseLoginMethod4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod");
                        PhoneLoginMethod phoneLoginMethod2 = (PhoneLoginMethod) baseLoginMethod4;
                        String uid2 = userLIZIZ.getUid();
                        if (uid2 == null) {
                            uid2 = "";
                        }
                        LoginMethodName loginMethodName3 = LoginMethodName.PHONE_SMS;
                        PhoneNumberUtil.PhoneNumber phoneNumber = phoneLoginMethod2.getPhoneNumber();
                        C799420VHl c799420VHl = CommonUserInfo.Companion;
                        Intrinsics.checkNotNull(userLIZIZ);
                        c799420VHl.getClass();
                        phoneLoginMethod = new PhoneLoginMethod(uid2, loginMethodName3, phoneNumber, C799420VHl.LIZ(userLIZIZ));
                    }
                } else {
                    BaseLoginMethod baseLoginMethod5 = c0vhl.LIZLLL;
                    Intrinsics.checkNotNull(baseLoginMethod5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod");
                    PhoneLoginMethod phoneLoginMethod3 = (PhoneLoginMethod) baseLoginMethod5;
                    String uid3 = userLIZIZ.getUid();
                    if (uid3 == null) {
                        uid3 = "";
                    }
                    LoginMethodName loginMethodName4 = LoginMethodName.PHONE_NUMBER_PASS;
                    PhoneNumberUtil.PhoneNumber phoneNumber2 = phoneLoginMethod3.getPhoneNumber();
                    C799420VHl c799420VHl2 = CommonUserInfo.Companion;
                    Intrinsics.checkNotNull(userLIZIZ);
                    c799420VHl2.getClass();
                    phoneLoginMethod = new PhoneLoginMethod(uid3, loginMethodName4, phoneNumber2, C799420VHl.LIZ(userLIZIZ));
                }
                LoginMethodManager.LJIIJJI(phoneLoginMethod);
            }
            C0VHQ.LIZ.LJIIJ(0, ((C0VHL) aContinuationS668S0100000_19.l0).LJFF, "", true);
            C0VHL c0vhl2 = (C0VHL) aContinuationS668S0100000_19.l0;
            InterfaceC799370VHg interfaceC799370VHg = c0vhl2.LJ;
            if (interfaceC799370VHg != null) {
                ((AuthorizeActivity) interfaceC799370VHg).X3(c0vhl2.LJFF);
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public AContinuationS668S0100000_19(long j, User user, int i) {
        this.$t = i;
        this.l0 = user;
    }
}
