package X;

import O.O;
import Y.AContinuationS668S0100000_19;
import Y.AObjectS303S0100000_12;
import Y.AObjectS310S0100000_19;
import Y.ARunnableS156S0200000_19;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.experiment.AccountKickLogoutWhenDialogShowSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import org.json.JSONObject;

/* renamed from: X.0VPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801550VPq {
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

    public static void LIZ(C0VPW c0vpw, InterfaceC801320VOt interfaceC801320VOt) {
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
        if (!TextUtils.isEmpty(c0vpw.LJFF)) {
            String path = Uri.parse(c0vpw.LJFF).getPath();
            if (!TextUtils.isEmpty(path)) {
                map.put("from_path", path);
            }
        }
        if (!TextUtils.equals(c0vpw.LIZJ, "settings_logout") || !C3250017t.LIZ()) {
            map.put("abn_block", ProfileManager.VERSION);
        }
        ((C801270VOo) interfaceC801320VOt).LIZ(c0vpw, map);
    }

    public static C0VPW LIZIZ(Object obj, String str) {
        C0VPW c0vpw;
        try {
            c0vpw = (C0VPW) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.log14", "glog4pnot1nu", "java/lang/Exception", ProfileManager.VERSION);
            AccountLog.LIZLLL("LogoutManagerV2", e);
        }
        if (c0vpw == null) {
            c0vpw = new C0VPW(C800460VLl.LIZLLL());
            if ("frontier".equals(str) || "sdk_expired_logout".equals(str)) {
                c0vpw.LIZIZ = true;
                c0vpw.LJ = true;
            }
        }
        if (c0vpw.LIZ() == null) {
            c0vpw.LIZIZ(C801630VPy.LIZ("{}"));
        }
        return c0vpw;
    }

    public static void LIZJ(final C0VPW c0vpw, final InterfaceC801320VOt interfaceC801320VOt, boolean z) throws Throwable {
        String str;
        LogoutManager.inst().computeNumOfUidsOnDevice();
        AvoidRestartData avoidRestartDataLIZ = C801670VQc.LIZ();
        if (z) {
            avoidRestartDataLIZ = C801660VQb.LIZIZ(avoidRestartDataLIZ);
        }
        if (c0vpw.LJ && AccountKickLogoutWhenDialogShowSettings.LIZ()) {
            avoidRestartDataLIZ = C801660VQb.LIZ(avoidRestartDataLIZ);
        }
        c0vpw.LJIIIIZZ = avoidRestartDataLIZ;
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZJ.LIZ(c0vpw.LIZJ, c0vpw.LIZLLL);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService.isLogin()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            User curUser = iAccountUserServiceUserService.getCurUser();
            LIZIZ = curUser.getUid();
            AccountLog.LIZJ("LogoutManagerV2", O.C("current kickLogout uid = ", LIZIZ));
            LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).onSuccess(new AContinuationS668S0100000_19(jCurrentTimeMillis, curUser, 5));
        }
        try {
            String str2 = c0vpw.LIZJ;
            String str3 = c0vpw.LIZLLL;
            boolean zEquals = true;
            if (!TextUtils.equals(str2, "user_logout")) {
                if (TextUtils.isEmpty(str3)) {
                    zEquals = false;
                } else {
                    zEquals = true ^ TextUtils.equals(str3, "user_logout");
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_logout_from_right", zEquals);
            jSONObject.put("logout_from", c0vpw.LIZLLL);
            if (TextUtils.isEmpty(c0vpw.LIZJ)) {
                str = "other";
            } else {
                str = c0vpw.LIZJ;
            }
            jSONObject.put("type", str);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(new Exception()));
            TerminalMonitor.monitorStatusRate("dmt_logout", 0, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log9.log14", "innbepas3log4", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        AccountSwitcher.LJI = iAccountUserServiceUserService.getCurUserId();
        Keva.getRepo("login").storeLong("last_logout_time", System.currentTimeMillis());
        final C795740V3h c795740V3h = C793460Uxh.LIZ().LJ;
        c795740V3h.LIZ("/aweme/v1/check/out/");
        Single.create(new SingleOnSubscribe() { // from class: X.0VQ2
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                AccountLog.LIZJ("LogoutManagerV2 checkUser", "start, start network get");
                NetworkProxyAccount.LIZ.LJ(C801550VPq.LIZ);
                singleEmitter.onSuccess("sdk_expired_logout");
            }
        }).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<String>() { // from class: X.0VPv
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
                    AccountLog.LIZJ("LogoutManagerV2 checkUser", StringBuilderCache.release(sb));
                }
                C801550VPq.LIZ(c0vpw, interfaceC801320VOt);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String str4) {
                c795740V3h.LIZIZ();
                C0VPW c0vpw2 = c0vpw;
                try {
                    ARunnableS156S0200000_19 aRunnableS156S0200000_19 = new ARunnableS156S0200000_19(c0vpw2, interfaceC801320VOt, 1);
                    if (!c0vpw2.LIZIZ) {
                        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(new AObjectS303S0100000_12(aRunnableS156S0200000_19, 0), 5));
                    } else {
                        aRunnableS156S0200000_19.run();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.log9.log14", "dooawlog4su", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                }
            }
        });
    }
}
