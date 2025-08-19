package X;

import com.ss.android.ugc.aweme.commerce.service.models.ThemeConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* renamed from: X.0NIU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIU implements Runnable {
    public static final C0NIU a = new C0NIU();
    public CallbackRunnable _d_p;

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // java.lang.Runnable
    public final void run() {
        ThemeConfig themeConfigLJ = C616680O0p.LJ();
        if (themeConfigLJ != null) {
            C0NIQ.LIZLLL = themeConfigLJ;
            long jLIZLLL = C616680O0p.LIZLLL();
            C0NIQ.LIZ.getClass();
            C0NIQ.LIZLLL(jLIZLLL);
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C0NIQ.LJI = false;
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
