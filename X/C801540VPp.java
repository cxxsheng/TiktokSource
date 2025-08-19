package X;

import O.O;
import Y.AContinuationS668S0100000_19;
import Y.AObjectS303S0100000_12;
import Y.AObjectS310S0100000_19;
import Y.ARunnableS81S0300000_19;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.experiment.AccountKickLogoutKeepLoginOptSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.saas.depend.LogoutParam;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801540VPp implements C0VPK {
    public static final String LIZ;
    public static String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        sb.append("/aweme/v1/check/out/");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = "";
    }

    public static boolean LIZLLL(JSONObject jSONObject) {
        if (!jSONObject.has("message") || !TextUtils.equals(jSONObject.optString("message"), "success")) {
            return false;
        }
        C0VQG c0vqg = (C0VQG) GsonProtectorUtils.fromJson(new Gson(), jSONObject.optString("data"), C0VQG.class);
        if (c0vqg.LIZ.size() != 1 || c0vqg.LIZ.get(0) == null || !TextUtils.equals(c0vqg.LIZ.get(0).LIZJ, "qzone_sns")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.account.saas.depend.LogoutParam r6, final X.C0VPJ r7) {
        /*
            r5 = this;
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r3 = r0.getCurrentActivity()
            if (r3 == 0) goto L76
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L76
        Le:
            X.0VPO r4 = new X.0VPO
            r4.<init>()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "launchActivity called, url="
            r1.append(r0)
            java.lang.String r0 = r6.getUrl()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = X.C0VMC.LIZ()
            if (r0 != 0) goto L75
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountKickLogoutWhenDialogShowSettings.LIZ()
            if (r0 == 0) goto L42
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            android.graphics.drawable.Drawable r0 = X.C801580VPt.LIZ()
            r1.<init>(r0)
            com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity.i = r1
        L42:
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity> r0 = com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity.class
            r2.<init>(r3, r0)
            java.lang.String r0 = "saas_logout_param"
            r2.putExtra(r0, r6)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "uuid"
            r2.putExtra(r0, r1)
            java.util.Map<java.lang.String, X.0VQI> r0 = com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity.h
            r0.put(r1, r4)
            boolean r0 = r3 instanceof android.app.Activity
            if (r0 != 0) goto L6e
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r0)
        L6e:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r2)
            r0 = 1
            X.C0VMC.LIZIZ(r0)
        L75:
            return
        L76:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r3 = r0.getApplicationContext()
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C801540VPp.LJ(com.ss.android.ugc.aweme.account.saas.depend.LogoutParam, X.0VPJ):void");
    }

    @Override // X.C0VPK
    public final void LIZ(final LogoutParam logoutParam, final C0VPM c0vpm) throws Throwable {
        String from;
        LogoutManager.inst().computeNumOfUidsOnDevice();
        final AvoidRestartData avoidRestartDataLIZ = C801670VQc.LIZ();
        if (logoutParam.isKickLogout()) {
            avoidRestartDataLIZ = C801660VQb.LIZ(avoidRestartDataLIZ);
        }
        if (logoutParam.getDialog() != null && Objects.equals(Integer.valueOf(logoutParam.getDialog().getBtnType()), 2) && ((Boolean) AccountKickLogoutKeepLoginOptSettings.LIZ.getValue()).booleanValue()) {
            avoidRestartDataLIZ = C801660VQb.LIZIZ(avoidRestartDataLIZ);
        }
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZJ.LIZ(logoutParam.getFrom(), logoutParam.getLogoutType());
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            User curUser = iAccountUserServiceUserService.getCurUser();
            LIZIZ = curUser.getUid();
            AccountLog.LIZJ("SaasLogoutProcessor", O.C("current kickLogout uid = ", LIZIZ));
            LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).onSuccess(new AContinuationS668S0100000_19(jCurrentTimeMillis, curUser, 6));
        }
        try {
            String from2 = logoutParam.getFrom();
            String logoutType = logoutParam.getLogoutType();
            boolean zEquals = true;
            if (!TextUtils.equals(from2, "user_logout")) {
                if (TextUtils.isEmpty(logoutType)) {
                    zEquals = false;
                } else {
                    zEquals = true ^ TextUtils.equals(logoutType, "user_logout");
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_logout_from_right", zEquals);
            jSONObject.put("logout_from", logoutParam.getLogoutType());
            if (TextUtils.isEmpty(logoutParam.getFrom())) {
                from = "other";
            } else {
                from = logoutParam.getFrom();
            }
            jSONObject.put("type", from);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(new Exception()));
            TerminalMonitor.monitorStatusRate("dmt_logout", 0, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.DySaasLogoutProcessor", "beforeLogout", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        AccountSwitcher.LJI = iAccountUserServiceUserService.getCurUserId();
        Keva.getRepo("login").storeLong("last_logout_time", System.currentTimeMillis());
        final C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/aweme/v1/check/out/");
        Single.create(new SingleOnSubscribe() { // from class: X.0VQ3
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                AccountLog.LIZJ("SaasLogoutProcessor checkUser", "start, start network get");
                NetworkProxyAccount.LIZ.LJ(C801540VPp.LIZ);
                singleEmitter.onSuccess("sdk_expired_logout");
            }
        }).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<String>() { // from class: X.0VPu
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                if (th instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) th;
                    C0VQ5.LIZ(1, apiServerException.getErrorCode(), "checkout", apiServerException.getErrorMsg());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed, errorMsg is ");
                    sb.append(apiServerException.getErrorMsg());
                    AccountLog.LIZJ("SaasLogoutProcessor checkUser", StringBuilderCache.release(sb));
                }
                C801540VPp.LIZJ(c0vpm, logoutParam, avoidRestartDataLIZ);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str) {
                c795740V3h.LIZIZ();
                LogoutParam logoutParam2 = logoutParam;
                try {
                    ARunnableS81S0300000_19 aRunnableS81S0300000_19 = new ARunnableS81S0300000_19(logoutParam2, avoidRestartDataLIZ, c0vpm, 0);
                    if (!logoutParam2.isKickLogout()) {
                        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(new AObjectS303S0100000_12(aRunnableS81S0300000_19, 1), 6));
                    } else {
                        aRunnableS81S0300000_19.run();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.log9.DySaasLogoutProcessor", "dooawlog4su", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                }
            }
        });
    }

    public static void LIZJ(C0VPM c0vpm, LogoutParam logoutParam, AvoidRestartData avoidRestartData) {
        Object obj;
        AccountTimeConsumingMonitor.LIZ().LJ.LIZ("/user/logout/");
        boolean zIsLogin = C800460VLl.LIZ().isLogin();
        HashMap map = new HashMap();
        String str = "0";
        if (!zIsLogin) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("user_was_login", obj);
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            str = ProfileManager.VERSION;
        }
        map.put("adolescent_model", str);
        if (!TextUtils.isEmpty(logoutParam.getUrl())) {
            String path = Uri.parse(logoutParam.getUrl()).getPath();
            if (!TextUtils.isEmpty(path)) {
                map.put("from_path", path);
            }
        }
        if (!TextUtils.equals(logoutParam.getFrom(), "settings_logout") || !C3250017t.LIZ()) {
            map.put("abn_block", ProfileManager.VERSION);
        }
        c0vpm.LIZ(avoidRestartData, map);
    }

    public final void LIZIZ(C798910VFm c798910VFm, LogoutParam logoutParam, Object obj) throws JSONException {
        AvoidRestartData avoidRestartData;
        String str;
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LJ.LIZIZ();
        if (obj instanceof AvoidRestartData) {
            avoidRestartData = (AvoidRestartData) obj;
        } else {
            avoidRestartData = null;
        }
        if (c798910VFm.success) {
            C0VPS c0vps = C793460Uxh.LIZ().LIZJ;
            if (c0vps.LJ) {
                c0vps.LIZIZ = System.currentTimeMillis();
            }
            AppLog.setUserId(0L);
            AppLog.setSessionKey("");
            C0VQV.LIZLLL.LIZLLL(AppContextManager.INSTANCE.getApplicationContext());
            String str2 = UserManager.c;
            C0VMX.LIZ.LJI();
            C0VQ5.LIZ(0, 0, "", "");
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("status", "success");
            c793650Uy0.LJFF("params_for_special", "uc_login");
            c793650Uy0.LJFF("fail_info", "");
            c793650Uy0.LIZ(0, "error_code");
            c793650Uy0.LJFF("uid", logoutParam.getUserId());
            c793650Uy0.LJFF("logout_from", logoutParam.getLogoutType());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.logout.DySaasLogoutProcessor", "com.ss.android.ugc.aweme.account.business.logout.DySaasLogoutProcessor", "afterLogout", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;Lcom/ss/android/ugc/aweme/account/saas/depend/LogoutParam;Ljava/lang/Object;)V", "0");
            if (c0vps.LJ) {
                c0vps.LIZJ++;
            }
            if (!TextUtils.isEmpty(logoutParam.getUserId()) && MultiAccountsDataManager.LJIIJJI(logoutParam.getUserId())) {
                AccountLog.LIZJ("SaasLogoutProcessor switchLogout", "logout current user, login anotherOne, lastUid=" + AccountSwitcher.LJI);
                AccountSwitcher.LJIIJ(AccountSwitcher.LJI, avoidRestartData);
            } else {
                AccountLog.LIZJ("SaasLogoutProcessor logout", "logout current user");
                C800460VLl.LJIIIIZZ(true);
                C800380VLd c800380VLdLJIILJJIL = C800460VLl.LJIILJJIL();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("previous_uid", AccountSwitcher.LJI);
                c0vss.LIZ.putString("logoutFrom", logoutParam.getLogoutType());
                c0vss.LIZ.putSerializable("avoid_restart_data", avoidRestartData);
                Bundle bundle = c0vss.LIZ;
                c800380VLdLJIILJJIL.getClass();
                C800380VLd.LIZIZ(bundle);
                AccountSwitcher.LJI = "";
                c0vps.LIZIZ(false);
                Keva.getRepo("aweme_account_keva").storeLong("last_logout_time", System.currentTimeMillis());
            }
        } else {
            C793650Uy0 c793650Uy02 = new C793650Uy0();
            c793650Uy02.LJFF("status", "fail");
            if (TextUtils.isEmpty(c798910VFm.errorMsg)) {
                str = "";
            } else {
                str = c798910VFm.errorMsg;
            }
            c793650Uy02.LJFF("fail_info", str);
            c793650Uy02.LIZ(c798910VFm.error, "error_code");
            c793650Uy02.LJFF("params_for_special", "uc_login");
            c793650Uy02.LJFF("uid", logoutParam.getUserId());
            c793650Uy02.LJFF("logout_from", logoutParam.getLogoutType());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_result", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.logout.DySaasLogoutProcessor", "com.ss.android.ugc.aweme.account.business.logout.DySaasLogoutProcessor", "afterLogout", "(Lcom/bytedance/sdk/account/api/call/LogoutApiResponse;Lcom/ss/android/ugc/aweme/account/saas/depend/LogoutParam;Ljava/lang/Object;)V", "0");
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(c798910VFm.errorMsg)) {
                sb.append(c798910VFm.errorMsg);
                sb.append("|");
            }
            if (!TextUtils.isEmpty(c798910VFm.mDetailErrorMsg)) {
                String strSubstring = c798910VFm.mDetailErrorMsg;
                if (sb.length() > 300) {
                    strSubstring = strSubstring.substring(0, 300);
                }
                sb.append(strSubstring);
            }
            C0VQ5.LIZ(1, c798910VFm.error, "passport logout", sb.toString());
            AccountLog.LIZJ("SaasLogoutProcessorlogout", "getIBDAccountApi.logout failed, errorCode: " + c798910VFm.error + ", " + ((Object) sb));
            C800460VLl.LJIIIIZZ(false);
            if (c798910VFm.error != 2050) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), C793570Uxs.LIZ(c798910VFm)).show();
            }
        }
        LIZIZ = "";
    }
}
