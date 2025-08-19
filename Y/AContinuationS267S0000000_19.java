package Y;

import X.C0V2W;
import X.C800460VLl;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AContinuationS267S0000000_19 implements Continuation {
    public final int $t;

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
            default:
                return null;
        }
    }

    public AContinuationS267S0000000_19(int i) {
        this.$t = i;
    }

    public AContinuationS267S0000000_19(String str, int i) {
        this.$t = i;
    }

    public static final Object then$2(AContinuationS267S0000000_19 aContinuationS267S0000000_19, Task task) {
        AccountProxyService.loginService().LJJIJIIJI(true);
        return task.getResult();
    }

    public static final Object then$3(AContinuationS267S0000000_19 aContinuationS267S0000000_19, Task task) {
        if (task != null && !task.isFaulted()) {
            task.isCancelled();
            return null;
        }
        return null;
    }

    public static final Object then$4(AContinuationS267S0000000_19 aContinuationS267S0000000_19, Task task) {
        if (task != null && !task.isFaulted()) {
            task.isCancelled();
            return null;
        }
        return null;
    }

    public static final Object then$5(AContinuationS267S0000000_19 aContinuationS267S0000000_19, Task task) {
        if (task != null && !task.isFaulted()) {
            task.isCancelled();
            return null;
        }
        return null;
    }

    public static final Object then$6(AContinuationS267S0000000_19 aContinuationS267S0000000_19, Task task) {
        CrashlyticsWrapper.log("TokenSdkTask finished, start to fetch IM token");
        IMProxy.get().ensureIMState();
        return null;
    }

    public static final Object then$1(AContinuationS267S0000000_19 aContinuationS267S0000000_19, Task task) {
        if (task.isCompleted()) {
            C800460VLl.LJIILIIL(C0V2W.LIZ(new JSONObject((String) task.getResult())));
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS267S0000000_19 r3, bolts.Task r4) {
        /*
            boolean r0 = X.C0VO9.LJ(r4)
            if (r0 != 0) goto L9
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L9:
            com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod r1 = com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LIZLLL()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.account.business.common.TPLoginMethod
            java.lang.String r4 = "qzone_sns"
            java.lang.String r3 = "weixin"
            r2 = 1
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.account.business.common.TPLoginMethod r1 = (com.ss.android.ugc.aweme.account.business.common.TPLoginMethod) r1
            java.lang.String r1 = r1.getPlatform()
            boolean r0 = android.text.TextUtils.equals(r1, r3)
            if (r0 != 0) goto L28
            boolean r0 = android.text.TextUtils.equals(r1, r4)
            if (r0 == 0) goto L47
        L28:
            r1 = 1
        L29:
            X.0VQV r0 = X.C0VQV.LIZLLL
            boolean r0 = r0.LIZ(r3)
            if (r0 != 0) goto L45
            X.0VQV r0 = X.C0VQV.LIZLLL
            boolean r0 = r0.LIZ(r4)
            if (r0 != 0) goto L45
            r0 = 0
        L3a:
            if (r1 == 0) goto L43
            if (r0 == 0) goto L43
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L43:
            r2 = 0
            goto L3e
        L45:
            r0 = 1
            goto L3a
        L47:
            r1 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS267S0000000_19.then$0(Y.AContinuationS267S0000000_19, bolts.Task):java.lang.Object");
    }
}
