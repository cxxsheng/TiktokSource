package X;

import Y.ACallableS22S1200000_19;
import Y.AContinuationS668S0100000_19;
import android.os.Bundle;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800370VLc {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Task<Bundle> LIZ(Bundle bundle) {
        if (bundle == null) {
            Task<Bundle> taskForError = Task.forError(new Exception("Bundle is empty"));
            Intrinsics.checkNotNullExpressionValue(taskForError, "forError(...)");
            return taskForError;
        }
        AccountLog.LIZJ("AuthSequenceManager", "auth manager start login success");
        C0VM7.LIZ.getClass();
        User userLIZJ = C800420VLh.LIZJ(C0VM7.LIZIZ(), bundle);
        if (userLIZJ != null) {
            LoginMethodManager loginMethodManager = LoginMethodManager.LIZ;
            String uid = userLIZJ.getUid();
            loginMethodManager.getClass();
            LoginMethodManager.LJIILIIL(uid);
        }
        AccountLog.LIZJ("UserUtils", "refreshAwemeUser");
        Task taskCallInBackground = Task.callInBackground(new ACallableS22S1200000_19(bundle, userLIZJ, "AuthSequenceManager_startLoginSuccess", 1));
        C800440VLj c800440VLj = new C800440VLj(bundle, userLIZJ, "AuthSequenceManager_startLoginSuccess", true);
        Executor executor = Task.UI_THREAD_EXECUTOR;
        Task taskContinueWith = taskCallInBackground.continueWith(c800440VLj, executor);
        ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LIZIZ().getClass();
        Task<Bundle> taskContinueWithTask = taskContinueWith.continueWithTask((Continuation) C442050HEy.a, (Executor) Task.BACKGROUND_EXECUTOR).continueWithTask(new AContinuationS668S0100000_19(bundle, 26), executor);
        Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        return taskContinueWithTask;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final void LIZIZ(Function0 onSuccess, Bundle bundle, Function0 onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (bundle == null) {
            return;
        }
        AccountLog.LIZJ("AuthSequenceManager", "auth manager startLoginSuccessWithTask login success");
        C0VM7.LIZ.getClass();
        User userLIZJ = C800420VLh.LIZJ(C0VM7.LIZIZ(), bundle);
        if (userLIZJ != null) {
            LoginMethodManager loginMethodManager = LoginMethodManager.LIZ;
            String uid = userLIZJ.getUid();
            loginMethodManager.getClass();
            LoginMethodManager.LJIILIIL(uid);
        }
        C800450VLk.LIZJ(bundle, userLIZJ);
        ALambdaS544S0200000_19 aLambdaS544S0200000_19 = new ALambdaS544S0200000_19(bundle, (Bundle) onSuccess, (Function0<Unit>) 44);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            aLambdaS544S0200000_19.invoke();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final bolts.Task<android.os.Bundle> LIZJ(X.C795340V1t r11, android.os.Bundle r12, X.C0VQK r13) {
        /*
            java.lang.String r0 = "switch success"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZIZ(r0)
            if (r12 != 0) goto L18
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "Bundle is empty"
            r1.<init>(r0)
            bolts.Task r1 = bolts.Task.forError(r1)
            java.lang.String r0 = "forError(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L18:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r3 = X.C800460VLl.LIZ()
            r0 = 0
            if (r11 == 0) goto L21
            X.0VjK r0 = r11.LIZ
        L21:
            X.C800460VLl.LJIILIIL(r0)
            X.C800460VLl.LJIIJ()
            X.0VM7 r0 = X.C0VM7.LIZ
            r0.getClass()
            X.0VjP r0 = X.C0VM7.LIZIZ()
            com.ss.android.ugc.aweme.profile.model.User r5 = X.C800420VLh.LIZJ(r0, r12)
            r4 = 0
            if (r5 == 0) goto L73
            com.ss.android.ugc.aweme.account.business.common.LoginMethodManager r0 = com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LIZ
            java.lang.String r6 = r5.getUid()
            r0.getClass()
            if (r6 == 0) goto Lbc
            int r0 = r6.length()
            if (r0 == 0) goto Lbc
            java.util.List<com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod> r0 = com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LIZJ
            java.util.Iterator r2 = r0.iterator()
        L4e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod r0 = (com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            if (r0 == 0) goto L4e
            if (r1 == 0) goto Lbc
        L67:
            com.ss.android.ugc.aweme.account.business.common.LoginMethodManager r1 = com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LIZ
            java.lang.String r0 = r5.getUid()
            r1.getClass()
            com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LJIILIIL(r0)
        L73:
            java.lang.String r1 = "UserUtils"
            java.lang.String r0 = "refreshAwemeUser"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r1, r0)
            Y.ACallableS22S1200000_19 r1 = new Y.ACallableS22S1200000_19
            java.lang.String r2 = "AuthSequenceManager_startSwitchSuccess"
            r0 = 1
            r1.<init>(r12, r5, r2, r0)
            bolts.Task r1 = bolts.Task.callInBackground(r1)
            X.0VLj r0 = new X.0VLj
            r0.<init>(r12, r5, r2, r4)
            java.util.concurrent.Executor r4 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task r2 = r1.continueWith(r0, r4)
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService> r0 = com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService r0 = (com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService) r0
            X.0VhH r0 = r0.LIZIZ()
            r0.getClass()
            X.0HEy<TTaskResult, TContinuationResult> r1 = X.C442050HEy.a
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR
            bolts.Task r2 = r2.continueWithTask(r1, r0)
            Y.AContinuationS186S0300000_19 r1 = new Y.AContinuationS186S0300000_19
            r0 = 1
            r1.<init>(r12, r13, r3, r0)
            bolts.Task r1 = r2.continueWithTask(r1, r4)
            java.lang.String r0 = "continueWithTask(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Lbc:
            com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod r11 = new com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod
            java.lang.String r10 = r5.getUid()
            if (r10 != 0) goto Lc6
            java.lang.String r10 = ""
        Lc6:
            com.ss.android.ugc.aweme.account.business.common.LoginMethodName r9 = com.ss.android.ugc.aweme.account.business.common.LoginMethodName.SWITCH_ACCOUNT
            X.0VHl r0 = com.ss.android.ugc.aweme.account.model.CommonUserInfo.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.account.model.CommonUserInfo r8 = X.C799420VHl.LIZ(r5)
            java.util.Date r2 = new java.util.Date
            long r0 = java.lang.System.currentTimeMillis()
            r6 = 2592000000(0x9a7ec800, double:1.280618154E-314)
            long r0 = r0 + r6
            r2.<init>(r0)
            r11.<init>(r10, r9, r8, r2)
            com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LJIIJJI(r11)
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C800370VLc.LIZJ(X.0V1t, android.os.Bundle, X.0VQK):bolts.Task");
    }
}
