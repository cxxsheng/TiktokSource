package X;

import com.bytedance.android.xrsdk.api.ApiServiceProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* renamed from: X.0xT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824460xT7 {
    public final int LIZ;
    public final Set<Integer> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
    public C1824460xT7() {
        int iIntValue;
        if (ApiServiceProxy.LIZ().isBOEEnable()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 20158;
            }
            iIntValue = ((Number) callScope.getCallResult().value).intValue();
        } else {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = 20200;
            }
            iIntValue = ((Number) callScope2.getCallResult().value).intValue();
        }
        this.LIZ = iIntValue;
        this.LIZIZ = SetsKt__SetsJVMKt.setOf(1);
    }
}
