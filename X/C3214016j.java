package X;

import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;

/* renamed from: X.016j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3214016j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    @JvmStatic
    public static final int LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.layout.__res_0x7f0d153e);
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }
}
