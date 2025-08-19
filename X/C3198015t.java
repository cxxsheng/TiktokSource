package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@NoCache
@ABKey("enable_detail_feed_live_prepull_stream")
/* renamed from: X.015t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3198015t {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "enable_detail_feed_live_prepull_stream", 31744, false));
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
