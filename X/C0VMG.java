package X;

import Y.AContinuationS267S0000000_19;
import Y.AContinuationS668S0100000_19;
import Y.AOSubscribeS768S0100000_19;
import Y.ARunnableS3S1210000_19;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountRebindSamePersonExp;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYModifyMobileActivity;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.Executor;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0VMG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VMG implements IBindService {
    public boolean LIZ;
    public LifecycleOwner LIZIZ;
    public IAccountService.OnLoginAndLogoutResult LIZJ;
    public LifecycleOwner LIZLLL;
    public final RenamedArrayMap LJ = new RenamedArrayMap();

    public final boolean LJIIIIZZ() {
        if (!C0VQV.LIZLLL.LIZ("toutiao") && !C0VQV.LIZLLL.LIZ("toutiao_v2")) {
            return false;
        }
        return true;
    }

    public final Intent LJI(Context context) {
        return new Intent(context, (Class<?>) AuthorizeActivity.class);
    }

    public final void LIZLLL(Function<Boolean, Unit> function) {
        if (C800460VLl.LIZJ().isPhoneBinded()) {
            function.apply(Boolean.FALSE);
        } else {
            Executor executor = Task.UI_THREAD_EXECUTOR;
            LoginMethodManager.LJFF(executor).continueWith(new AContinuationS267S0000000_19(0), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS668S0100000_19(function, 29), executor);
        }
    }

    public final void LJIIJ(Activity activity, String str) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "aweme://aweme/unbind_phone");
        smartRouteBuildRoute.withParam(new Bundle());
        smartRouteBuildRoute.withParam("enter_from", str);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC802420VSz LJII(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.LJ) {
            AbstractC802420VSz c802170VSa = (AbstractC802420VSz) this.LJ.get(str);
            if (c802170VSa == null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1134307907) {
                    if (iHashCode != 1099602696) {
                        if (iHashCode == 2004052507 && str.equals("toutiao_avatar")) {
                            c802170VSa = new C802350VSs(context);
                            this.LJ.put(str, c802170VSa);
                        }
                        return null;
                    }
                    if (str.equals("hotsoon")) {
                        c802170VSa = new C0VT1(context);
                        this.LJ.put(str, c802170VSa);
                    }
                    return null;
                }
                if (str.equals("toutiao")) {
                    c802170VSa = new C802170VSa(context);
                    this.LJ.put(str, c802170VSa);
                }
                return null;
            }
            return c802170VSa;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Activity activity, C748060TFx c748060TFx, InterfaceC802200VSd interfaceC802200VSd) {
        if (activity instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            this.LIZLLL = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0VMH
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    LifecycleOwner lifecycleOwner2 = this.a.LIZLLL;
                    if (lifecycleOwner2 != null) {
                        lifecycleOwner2.getLifecycle().removeObserver(this);
                    }
                    C0VMG c0vmg = this.a;
                    c0vmg.LIZLLL = null;
                    c0vmg.LJ.clear();
                }
            });
        }
        AbstractC802420VSz abstractC802420VSzLJII = LJII(activity, c748060TFx.LIZ);
        if (abstractC802420VSzLJII != null) {
            abstractC802420VSzLJII.LIZ(interfaceC802200VSd);
        }
    }

    public final Observable LJFF(final Bundle bundle, final String str, final boolean z) {
        if (((Number) AccountRebindSamePersonExp.LIZ.getValue()).intValue() > 0) {
            return Observable.create(new ObservableOnSubscribe() { // from class: X.0VJv
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter observableEmitter) {
                    C0VMG c0vmg = this.LIZ;
                    final String str2 = str;
                    final boolean z2 = z;
                    final Bundle bundle2 = bundle;
                    c0vmg.getClass();
                    BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/user/manual_review/result/", new HashMap(), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VJu
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse) {
                            JSONObject jSONObject;
                            CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                            if (commonRequestResponse != null && commonRequestResponse.success && (jSONObject = commonRequestResponse.data) != null && jSONObject.optInt("audit_status", 0) == 1) {
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(ActivityStack.getTopActivity(), "//rebind_phone_status");
                                smartRouteBuildRoute.withParam("enter_from", str2);
                                observableEmitter.onNext(smartRouteBuildRoute.buildIntent());
                                return;
                            }
                            Intent intent = new Intent(ActivityStack.getTopActivity(), (Class<?>) DYModifyMobileActivity.class);
                            if (!TextUtils.isEmpty(str2)) {
                                intent.putExtra("ENTER_REASON", str2);
                                intent.putExtra("enter_from", str2);
                            }
                            intent.putExtra("is_safe_mobile", z2);
                            intent.putExtra("need_rebind_rules", true);
                            Bundle bundle3 = bundle2;
                            if (bundle3 != null) {
                                intent.putExtras(bundle3);
                            }
                            observableEmitter.onNext(intent);
                        }
                    });
                }
            });
        }
        return Observable.create(new AOSubscribeS768S0100000_19(this, 1));
    }

    public final void LJIIIZ(Activity activity, String str, Bundle bundle, IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult) {
        LJ(activity, str, bundle, onLoginAndLogoutResult, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Activity activity, String str, Bundle bundle, IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult) {
        this.LIZJ = onLoginAndLogoutResult;
        if (!this.LIZ && (activity instanceof LifecycleOwner)) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            this.LIZIZ = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(new C0VMI(this));
        }
        this.LIZ = false;
        Intent intent = new Intent(activity, (Class<?>) DYBindMobileActivity.class);
        intent.putExtra("next_page_need_to_jump", Step.SAFE_MOBILE_BIND.getValue());
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ENTER_REASON", str);
            intent.putExtra("enter_from", str);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Activity activity, String str, Bundle bundle, IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult) {
        if (bundle != null && bundle.containsKey("enter_method") && TextUtils.equals(bundle.getString("enter_method", ""), "phone_bind_tutorial")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind mobile with phone_bind_tutorial, stack:");
            sb.append(Log.getStackTraceString(new Exception()));
            AccountLog.LIZ(6, "AccountAlogHelper-BindDialog", StringBuilderCache.release(sb));
        }
        this.LIZJ = onLoginAndLogoutResult;
        if (!this.LIZ && (activity instanceof LifecycleOwner)) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            this.LIZIZ = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(new C0VMI(this));
        }
        this.LIZ = false;
        Intent intent = new Intent(activity, (Class<?>) DYBindMobileActivity.class);
        if (bundle != null && bundle.getBoolean("enter_from_after_login", false)) {
            intent = new Intent(activity, (Class<?>) DYBindMobileActivity.class);
            intent.putExtra("the_flow_can_be_jumped_over", true);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ENTER_REASON", str);
            intent.putExtra("enter_from", str);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(final Activity activity, String str, Bundle bundle, IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult, boolean z) {
        this.LIZJ = onLoginAndLogoutResult;
        if (!this.LIZ && (activity instanceof LifecycleOwner)) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            this.LIZIZ = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(new C0VMI(this));
        }
        this.LIZ = false;
        final ARunnableS3S1210000_19 aRunnableS3S1210000_19 = new ARunnableS3S1210000_19(activity, str, z, bundle, 1);
        if ((bundle == null || !bundle.getBoolean("ignore_schema_fetch", false)) && !AccountProxyService.userService().isBusinessAccount() && !z) {
            LJFF(bundle, str, z).subscribe(new Observer<Intent>() { // from class: X.0BHz
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                    aRunnableS3S1210000_19.run();
                }

                @Override // io.reactivex.Observer
                public final void onNext(Intent intent) {
                    Intent intent2 = intent;
                    if (intent2 == null) {
                        aRunnableS3S1210000_19.run();
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent2);
                    }
                }
            });
        } else {
            aRunnableS3S1210000_19.run();
        }
    }
}
