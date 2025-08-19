package Y;

import X.C0VE2;
import X.C0VNG;
import X.C0VO9;
import X.C0VYM;
import X.C793650Uy0;
import X.C800460VLl;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthActivity;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment;
import com.ss.android.ugc.aweme.account.common.GlobalListener;
import com.ss.android.ugc.aweme.account.lego.FetchUserInfoRequest;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AContinuationS305S0200000_19 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object then$1(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        return ((LogoutManager) aContinuationS305S0200000_19.l0).lambda$handleHotsoonCallback$7((Function1) aContinuationS305S0200000_19.l1, task);
    }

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
            default:
                return null;
        }
    }

    public static final Object then$6(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        LifecycleHelpersKt.LIZIZ((LifecycleOwner) aContinuationS305S0200000_19.l0, new ALambdaS544S0200000_19((Function1) aContinuationS305S0200000_19.l1, (Function1<? super C0VE2, Unit>) task, (Task<C0VE2>) 93));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Vht] */
    public static final Object then$4(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        if (TTTokenManager.LIZ) {
            ((FetchUserInfoRequest) aContinuationS305S0200000_19.l0).LIZJ((Context) aContinuationS305S0200000_19.l1);
        } else {
            AccountLog.LIZJ("FetchUserInfoRequest", "TTTokenManager not init");
            final FetchUserInfoRequest fetchUserInfoRequest = (FetchUserInfoRequest) aContinuationS305S0200000_19.l0;
            if (fetchUserInfoRequest.a == null) {
                final Context context = (Context) aContinuationS305S0200000_19.l1;
                fetchUserInfoRequest.a = new C0VYM() { // from class: X.0Vht
                    @Override // X.C0VYM
                    public final void onInitComplete() {
                        AccountLog.LIZJ("FetchUserInfoRequest", "TTTokenManager after init");
                        fetchUserInfoRequest.LIZJ(context);
                        AccountProxyService.get().removeTokenInitListener(fetchUserInfoRequest.a);
                    }
                };
            }
            AccountProxyService.get().addTokenInitListener(((FetchUserInfoRequest) aContinuationS305S0200000_19.l0).a);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aContinuationS305S0200000_19.l0;
        if (lifecycleOwner == null) {
            ((Function1) aContinuationS305S0200000_19.l1).invoke(task.getResult());
        } else {
            LifecycleHelpersKt.LIZIZ(lifecycleOwner, new ALambdaS544S0200000_19((Function1) aContinuationS305S0200000_19.l1, (Function1<? super C0VE2, Unit>) task, (Task<C0VE2>) 94));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aContinuationS305S0200000_19.l0;
        if (lifecycleOwner == null) {
            ((Function1) aContinuationS305S0200000_19.l1).invoke(task.getResult());
        } else {
            LifecycleHelpersKt.LIZIZ(lifecycleOwner, new ALambdaS544S0200000_19((Function1) aContinuationS305S0200000_19.l1, (Function1<? super C0VE2, Unit>) task, (Task<C0VE2>) 95));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS305S0200000_19 r4, bolts.Task r5) {
        /*
            boolean r0 = r5.isFaulted()
            if (r0 == 0) goto Lc
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        Lb:
            return r0
        Lc:
            com.ss.android.ugc.aweme.profile.model.User r3 = X.C800460VLl.LIZJ()
            java.lang.String r2 = r3.getNickname()
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatarThumb()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatarThumb()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = r0.getUrlList()
            r1 = 0
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L42
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.getAvatarThumb()
            if (r0 == 0) goto L42
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L44
        L42:
            java.lang.String r0 = ""
        L44:
            com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager.LJIILIIL(r2, r0)
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity r1 = (com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity) r1
            java.lang.Object r0 = r4.l1
            android.os.Bundle r0 = (android.os.Bundle) r0
            r1.J4(r0)
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity r1 = (com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity) r1
            java.lang.Object r0 = r4.l1
            android.os.Bundle r0 = (android.os.Bundle) r0
            r1.E4(r0)
            java.lang.Object r0 = r5.getResult()
            if (r0 != 0) goto Lb
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS305S0200000_19.then$0(Y.AContinuationS305S0200000_19, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$2(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        if (C0VO9.LJ(task)) {
            TwoStepAuthFragment twoStepAuthFragment = (TwoStepAuthFragment) aContinuationS305S0200000_19.l0;
            C0VNG c0vng = twoStepAuthFragment.Q;
            if (c0vng != null) {
                c0vng.g = twoStepAuthFragment.T;
                c0vng.LIZJ();
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", ((TwoStepAuthFragment) aContinuationS305S0200000_19.l0).T);
            c793650Uy0.LJFF("verify_way", (String) ((Ref.ObjectRef) aContinuationS305S0200000_19.l1).element);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_request", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment", "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthFragment$setupViews$3", "then", "(Lbolts/Task;)Ljava/lang/Object;", "0");
            return Unit.INSTANCE;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$3(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        if (C0VO9.LJ(task)) {
            TwoStepAuthActivity twoStepAuthActivity = (TwoStepAuthActivity) aContinuationS305S0200000_19.l0;
            C0VNG c0vng = twoStepAuthActivity.e;
            if (c0vng != null) {
                c0vng.g = twoStepAuthActivity.h;
                c0vng.LIZJ();
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_url", ((TwoStepAuthActivity) aContinuationS305S0200000_19.l0).h);
            c793650Uy0.LJFF("verify_way", (String) ((Ref.ObjectRef) aContinuationS305S0200000_19.l1).element);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_request", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthActivity", "com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthActivity$setupViews$3", "then", "(Lbolts/Task;)V", "0");
        } else {
            ((TwoStepAuthActivity) aContinuationS305S0200000_19.l0).getClass();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS305S0200000_19 aContinuationS305S0200000_19, Task task) {
        String strOptString;
        if (!task.isFaulted()) {
            C800460VLl.LJII(C800460VLl.LIZJ());
            GlobalListener.LIZ(5);
        }
        JSONObject jSONObject = (JSONObject) aContinuationS305S0200000_19.l0;
        String str = "";
        if (jSONObject != null) {
            strOptString = jSONObject.optString("action", "");
        } else {
            strOptString = null;
        }
        if (TextUtils.equals(strOptString, "set_password")) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "操作成功，已为你自动登录").show();
        } else if (((Bundle) aContinuationS305S0200000_19.l1).getBoolean("is_from_email_login", false)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f1108a5);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            String nickname = C800460VLl.LIZJ().getNickname();
            if (nickname != null) {
                str = nickname;
            }
            objArr[0] = str;
            String str2 = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, str2, null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS305S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
