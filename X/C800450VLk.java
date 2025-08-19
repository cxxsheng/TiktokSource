package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.utils.LoginSuccessUtils$refreshAwemeUser$1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import java.util.List;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* renamed from: X.0VLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800450VLk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLoginThreadOpt notify login, uid: ");
        sb.append(user.getUid());
        AccountLog.LIZJ("AccountLoginSuccessThreadPart2Experiment", StringBuilderCache.release(sb));
        AccountLoginConsumeSettings.LIZ.LIZ("module_store_login", new ALambdaS111S0201000_19((List) C800460VLl.LIZ, (List<IAccountService.ILoginOrLogoutListener>) 0, (int) user, (User) 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.List<com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener> r0 = X.C800460VLl.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r9 = r0.iterator()
        L15:
            boolean r0 = r9.hasNext()
            r8 = 0
            java.lang.String r6 = "getListenerTag(...)"
            if (r0 == 0) goto L57
            java.lang.Object r5 = r9.next()
            r4 = r5
            com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener r4 = (com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener) r4
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r4.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r3 = com.ss.android.ugc.aweme.account.model.AccountListenerWorkType.AFTER_LOGIN_WORKER_THREAD
            if (r0 != r3) goto L44
            java.lang.String r2 = r4.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r1 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.LOGIN
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r4.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZIZ(r2, r1, r0)
            if (r0 != 0) goto L53
        L44:
            java.lang.String r1 = r4.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.LOGIN
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZ(r1, r0, r3)
            if (r0 == 0) goto L15
        L53:
            r7.add(r5)
            goto L15
        L57:
            java.util.Iterator r5 = r7.iterator()
        L5b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.account.service.IAccountService$ILoginOrLogoutListener r4 = (com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener) r4
            com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings r0 = com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings.LIZ
            java.lang.String r3 = r4.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r4.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            java.lang.String r2 = r0.toString()
            kotlin.jvm.internal.ALambdaS111S0201000_19 r1 = new kotlin.jvm.internal.ALambdaS111S0201000_19
            r0 = 3
            r1.<init>(r4, r8, r10, r0)
            java.lang.String r0 = "module_store_login_listener"
            com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings.LIZIZ(r0, r3, r2, r1)
            goto L5b
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C800450VLk.LIZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.ss.android.ugc.aweme.profile.model.User] */
    public static void LIZJ(Bundle bundle, User user) {
        String str;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String str2 = "AuthSequenceManager_startLoginSuccess";
        AccountLog.LIZJ("LoginSuccessUtils", "refreshAwemeUser");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z = false;
        Exception e = null;
        try {
            if (user != 0) {
                AccountLog.LIZJ("LoginSuccessUtils", "refreshAwemeUser, hit experiment, don't fetch user.");
                C800460VLl.LIZ().queryUser("NewLoginSuccessUtils_refreshAwemeUser");
            } else {
                AccountLog.LIZJ("LoginSuccessUtils", "userFromPassport is null, start fetch user.");
                BuildersKt__BuildersKt.runBlocking$default(null, new LoginSuccessUtils$refreshAwemeUser$1(objectRef, "AuthSequenceManager_startLoginSuccess", bundle, null), 1, null);
            }
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.LoginSuccessUtils", "refreshAwemeUser", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "refreshAwemeUser");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshAwemeUser failed, errorCode: ");
            sb.append(C21237017wz.LIZ(e));
            sb.append(", errorMsg: ");
            sb.append(ErrorUtilsKt.errorMsg(e));
            AccountLog.LIZJ("LoginSuccessUtils", StringBuilderCache.release(sb));
            C0VHQ.LIZ.LJIIJ(C21237017wz.LIZ(e), bundle, ErrorUtilsKt.errorMsg(e), false);
        }
        User user2 = (User) objectRef.element;
        if (e != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshAwemeUser failed, errorCode: ");
            sb2.append(C21237017wz.LIZ(e));
            sb2.append(", errorMsg: ");
            sb2.append(ErrorUtilsKt.errorMsg(e));
            AccountLog.LIZJ("LoginSuccessUtils", StringBuilderCache.release(sb2));
        } else {
            if (user2 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("refreshAwemeUser success, uid:");
                sb3.append(user2.getUid());
                AccountLog.LIZJ("LoginSuccessUtils", StringBuilderCache.release(sb3));
            } else {
                AccountLog.LIZJ("LoginSuccessUtils", "refreshAwemeUser failed, because of user == null");
            }
            if (objectRef.element != 0) {
                z = true;
            }
        }
        int i = bundle.getInt("lite_user_info_demotion", -1);
        if (Intrinsics.areEqual("AuthSequenceManager_startLoginSuccess", "AuthSequenceManager_startLoginSuccess")) {
            str2 = "after_login";
        } else if (Intrinsics.areEqual("AuthSequenceManager_startLoginSuccess", "AuthSequenceManager_startSwitchSuccess")) {
            str2 = "after_switch";
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c793650Uy0.LJFF("status", str);
        c793650Uy0.LJFF("query_from", str2);
        c793650Uy0.LIZ(i, "demotion");
        c793650Uy0.LJFF("combine_ab", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("query_self_user_after_login", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.LoginSuccessUtils", "com.ss.android.ugc.aweme.account.utils.LoginSuccessUtils", "mobAwemeUserRequest", "(ZLandroid/os/Bundle;Ljava/lang/String;)V", "0");
        if (e != null || objectRef.element == 0) {
            objectRef.element = user;
            if (user == 0) {
                String str3 = UserManager.c;
                String strLIZJ = C0VMX.LIZ.LIZJ();
                AccountLog.LIZJ("LoginSuccessUtils", "refreshAwemeUser() user = null, uid: ".concat(strLIZJ));
                objectRef.element = C0VMP.LJIIIIZZ.LIZ(strLIZJ);
            }
        }
        String str4 = UserManager.c;
        C0VMX.LIZ.LJIIIZ((User) objectRef.element, true);
    }
}
