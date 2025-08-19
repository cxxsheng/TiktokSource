package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.03bZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C917803bZ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public static int LIZ(Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(UIUtils.getScreenHeight(context));
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }
}
