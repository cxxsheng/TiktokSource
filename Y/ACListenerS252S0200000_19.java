package Y;

import X.AbstractActivityC817670Vve;
import X.AbstractC798930VFo;
import X.C0V05;
import X.C0VHL;
import X.C0VHP;
import X.C0VHQ;
import X.C0VI5;
import X.C0VK1;
import X.C0VOL;
import X.C0VW3;
import X.C197347123a;
import X.C800460VLl;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.sdk.account.utils.ToastUtils;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.lark.LarkAuthCodeLoginFragment;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACListenerS252S0200000_19 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS252S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$4(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        ((AuthorizeActivity) aCListenerS252S0200000_19.l0).Y3(0, (Intent) aCListenerS252S0200000_19.l1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        C197347123a.LIZ("PreCheckUtils", "openCloudGame, multiLink confirm reOpen");
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS252S0200000_19.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        ((Function0) aCListenerS252S0200000_19.l1).invoke();
    }

    public static final void onClick$1(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS252S0200000_19.l0).invoke();
        C0VW3 c0vw3 = C0VW3.LIZ;
        C0VK1 c0vk1 = (C0VK1) aCListenerS252S0200000_19.l1;
        c0vw3.getClass();
        C0VW3.LIZ("keep_login", c0vk1);
    }

    public static final void onClick$10(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        AbstractActivityC817670Vve abstractActivityC817670Vve = (AbstractActivityC817670Vve) aCListenerS252S0200000_19.l1;
        SslErrorHandler sslErrorHandler = (SslErrorHandler) aCListenerS252S0200000_19.l0;
        if (sslErrorHandler != null) {
            abstractActivityC817670Vve.l.sendEmptyMessageDelayed(100, 8000L);
            sslErrorHandler.proceed();
        } else {
            abstractActivityC817670Vve.getClass();
        }
    }

    public static final void onClick$11(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        AbstractActivityC817670Vve abstractActivityC817670Vve = (AbstractActivityC817670Vve) aCListenerS252S0200000_19.l1;
        SslErrorHandler sslErrorHandler = (SslErrorHandler) aCListenerS252S0200000_19.l0;
        if (sslErrorHandler != null) {
            abstractActivityC817670Vve.getClass();
            sslErrorHandler.cancel();
        }
        abstractActivityC817670Vve.LJIIIIZZ(-15);
        abstractActivityC817670Vve.j = true;
    }

    public static final void onClick$2(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((BaseAccountFlowActivity) aCListenerS252S0200000_19.l0).finish();
        C0VW3 c0vw3 = C0VW3.LIZ;
        C0VK1 c0vk1 = (C0VK1) aCListenerS252S0200000_19.l1;
        c0vw3.getClass();
        C0VW3.LIZ("exit", c0vk1);
    }

    public static final void onClick$6(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS252S0200000_19.l0).invoke();
        BottomSheetDialog bottomSheetDialog = ((CreateSubAccountLogicHandler) aCListenerS252S0200000_19.l1).LJFF;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    public static final void onClick$7(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        ((C0VOL) aCListenerS252S0200000_19.l0).a = "confirm";
        ((TaskCompletionSource) aCListenerS252S0200000_19.l1).LIZJ(Boolean.TRUE);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        ((C0VOL) aCListenerS252S0200000_19.l0).a = "cancel";
        ((TaskCompletionSource) aCListenerS252S0200000_19.l1).LIZJ(Boolean.FALSE);
        dialogInterface.dismiss();
    }

    public static final void onClick$3(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        String strOptString = ((JSONObject) aCListenerS252S0200000_19.l0).optString("lark_employee_login_ticket");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            Dialog dialog = (Dialog) ((LarkAuthCodeLoginFragment) aCListenerS252S0200000_19.l1).T.getValue();
            if (dialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
            }
            Bundle arguments = ((LarkAuthCodeLoginFragment) aCListenerS252S0200000_19.l1).getArguments();
            if (arguments != null) {
                arguments.putBoolean("need_restart", true);
                arguments.putBoolean("is_switching_account", true);
                arguments.putString("multi_current_uid", C800460VLl.LIZLLL());
            }
            LarkAuthCodeLoginFragment larkAuthCodeLoginFragment = (LarkAuthCodeLoginFragment) aCListenerS252S0200000_19.l1;
            C0V05 c0v05 = new C0V05(null, strOptString, 5);
            larkAuthCodeLoginFragment.getClass();
            NetworkHelper.LJIILL(larkAuthCodeLoginFragment, c0v05).doOnComplete(new AActionS583S0100000_19(larkAuthCodeLoginFragment, 1)).LJIIL();
            return;
        }
        FragmentActivity activity = ((LarkAuthCodeLoginFragment) aCListenerS252S0200000_19.l1).getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    public static final void onClick$5(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        String strOptString;
        JSONObject jSONObject = (JSONObject) aCListenerS252S0200000_19.l0;
        if (jSONObject != null && jSONObject.has("unlock_url")) {
            AccountLog.LIZJ("UserIdLockHandler", "has unlock url");
        }
        JSONObject jSONObject2 = (JSONObject) aCListenerS252S0200000_19.l0;
        if (jSONObject2 == null || (strOptString = jSONObject2.optString("unlock_url")) == null) {
            strOptString = C0VI5.LIZ;
        }
        String string = Uri.parse(strOptString).buildUpon().appendQueryParameter("aid", String.valueOf(AppContextManager.INSTANCE.getAppId())).appendQueryParameter("did", AppLog.getServerDeviceId()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aCListenerS252S0200000_19.l1, "//webview/");
        smartRouteBuildRoute.withParam("url", string);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.open();
        dialogInterface.dismiss();
    }

    public static final void onClick$9(ACListenerS252S0200000_19 aCListenerS252S0200000_19, DialogInterface dialogInterface, int i) {
        Task<String> taskLoginDuringAccountRemoval;
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        String strQueryString = JsonUtils.queryString((JSONObject) aCListenerS252S0200000_19.l0, "token", "");
        String str = AccountApiInModule.LIZ;
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJIIIZ(strQueryString, new AbstractC798930VFo() { // from class: X.0VFu
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    JSONObject jSONObject = baseApiResponse.result;
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                    }
                    taskCompletionSource.trySetResult(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i2) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    JSONObject jSONObject = baseApiResponse.result;
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                    }
                    taskCompletionSource.trySetResult(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            });
            taskLoginDuringAccountRemoval = taskCompletionSource.getTask();
        } else {
            try {
                AccountApiInModule.Api api = AccountApiInModule.LIZIZ;
                C800460VLl.LJ().LJIILIIL();
                taskLoginDuringAccountRemoval = api.loginDuringAccountRemoval(strQueryString, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.n.acc4", "logdur2acc1rem8", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
        }
        if (taskLoginDuringAccountRemoval != null) {
            taskLoginDuringAccountRemoval.continueWith(new AContinuationS668S0100000_19((C0VHL) aCListenerS252S0200000_19.l1, 37)).continueWith(new AContinuationS668S0100000_19((C0VHL) aCListenerS252S0200000_19.l1, 38), Task.UI_THREAD_EXECUTOR);
        } else {
            C0VHP c0vhp = C0VHQ.LIZ;
            C0VHL c0vhl = (C0VHL) aCListenerS252S0200000_19.l1;
            c0vhp.LJIIJ(c0vhl.LIZIZ, c0vhl.LJFF, "cancel_login: Error occurred when requesting AccountApiInModule.loginDuringAccountRemoval", false);
            ToastUtils.showToast(((C0VHL) aCListenerS252S0200000_19.l1).LIZ, R.string.__res_0x7f11549a);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("deleted_account_login_cancel", (Map<String, String>) MapsKt__MapsKt.emptyMap(), "com.ss.android.ugc.aweme.account.business.login.authorize.callback.LoginCallbackManager", "com.ss.android.ugc.aweme.account.business.login.authorize.callback.LoginCallbackManager$onAccountBeingRemoved$dmtDialog$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }
}
