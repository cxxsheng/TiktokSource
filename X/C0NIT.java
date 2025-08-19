package X;

import com.ss.android.ugc.aweme.commerce.service.models.BottomThemeConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* renamed from: X.0NIT, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIT implements Runnable {
    public static final C0NIT a = new C0NIT();
    public CallbackRunnable _d_p;

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // java.lang.Runnable
    public final void run() {
        BottomThemeConfig bottomThemeConfigLIZIZ = C616680O0p.LIZIZ();
        if (bottomThemeConfigLIZIZ != null) {
            C0NIQ.LJ = bottomThemeConfigLIZIZ;
            long jLIZLLL = C616680O0p.LIZLLL();
            C0NIQ.LIZ.getClass();
            C0NIQ.LIZJ(jLIZLLL);
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C0NIQ.LJIIIIZZ = false;
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
