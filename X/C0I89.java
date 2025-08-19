package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0I89, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I89 {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "com.ss.android.ugc.aweme.livewallpaper";
        }
        LIZ = (String) callScope.getCallResult().value;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = "d43920bd93664d2e11378ce43af77dd85d59b9ea6b993661ef9233692e7f3e51";
        }
        LIZIZ = (String) callScope2.getCallResult().value;
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = "com.bytedance.ies.wallpapercaller";
        }
        LIZJ = (String) callScope3.getCallResult().value;
    }
}
