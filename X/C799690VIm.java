package X;

import Y.AContinuationS305S0200000_19;
import android.content.Context;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799690VIm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str, JSONObject params, boolean z) {
        C799710VIo c799710VIo;
        C810030VjK c810030VjK;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Calling with params: ");
        sb.append(params);
        AccountLog.LIZJ("LoginFromH5Method", StringBuilderCache.release(sb));
        try {
            c799710VIo = new C799710VIo("", params);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.log31", "hlogsufh5met", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            c799710VIo = null;
        }
        AccountLog.LIZJ("LoginFromH5Method", "FindAccountBackEvent: " + c799710VIo);
        if (c799710VIo != null && (c810030VjK = c799710VIo.LIZIZ) != null) {
            AccountLog.LIZJ("LoginFromH5Method", "userinfo id: " + c810030VjK.LIZ);
            C800460VLl.LJIILIIL(c810030VjK);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            IBDAccount iBDAccountLIZ = C0VM8.LIZ(appContextManager.getApplicationContext());
            String str2 = UserManager.c;
            iBDAccountLIZ.LJII(C0VMX.LIZ.LJ());
            BDAccountDelegate.createBDAccountApi(context).LJIILL("login", null);
            EnterpriseUserKeva.LJI(c810030VjK);
            Bundle bundle = new Bundle();
            bundle.putBoolean("block_bind_phone", true);
            bundle.putBoolean("need_restart", true);
            bundle.putString("auth_from_app", "for do not alert contact");
            if (z && str != null && str.length() > 0) {
                SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), str).open();
                AvoidRestartData.Companion.getClass();
                bundle.putSerializable("avoid_restart_data", C801660VQb.LIZJ(null));
            }
            String strOptString = params.optString("request_url", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "/passport/mobile/bind_email_login/", false, 2, (Object) null)) {
                bundle.putBoolean("is_from_email_login", true);
            }
            IBDAccount iBDAccountLIZ2 = C0VM8.LIZ(appContextManager.getApplicationContext());
            iBDAccountLIZ2.LJIIIZ();
            if (!z) {
                iBDAccountLIZ2.LIZJ(c810030VjK);
            }
            MultiAccountsDataManager.LJIIJ(c810030VjK);
            C800370VLc.LIZ(bundle).continueWith((Continuation<Bundle, TContinuationResult>) new Continuation() { // from class: X.0VHJ
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (!task.isFaulted()) {
                        User userLIZJ = C800460VLl.LIZJ();
                        MultiAccountsDataManager.LJIILIIL(userLIZJ.getNickname(), C800420VLh.LIZ(userLIZJ));
                        String uid = userLIZJ.getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        LoginMethodName loginMethodName = LoginMethodName.DEFAULT;
                        PhoneNumberUtil.PhoneNumber phoneNumber = new PhoneNumberUtil.PhoneNumber();
                        C799420VHl c799420VHl = CommonUserInfo.Companion;
                        Intrinsics.checkNotNull(userLIZJ);
                        c799420VHl.getClass();
                        LoginMethodManager.LJIIJJI(new PhoneLoginMethod(uid, loginMethodName, phoneNumber, C799420VHl.LIZ(userLIZJ)));
                    }
                    Object result = task.getResult();
                    if (result == null) {
                        return new Bundle();
                    }
                    return result;
                }
            }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS305S0200000_19(bundle, params, 5), Task.UI_THREAD_EXECUTOR);
        }
    }
}
