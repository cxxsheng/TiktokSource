package X;

import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* renamed from: X.0q0Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537680q0Z {
    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LuckyDogSDK.ensureSDKInit();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
