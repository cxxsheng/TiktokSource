package com.bytedance.android.live.openplatform.api.utils;

import X.C970820bGH;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class OpenPlatformHostInfoPresenter {
    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Unit] */
    public static boolean LIZ() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        CallScope callScope = new CallScope();
        C970820bGH.LIZ(callScope, new ALambdaS854S0100000_23(booleanRef, 8));
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        booleanRef.element = true;
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            booleanRef.element = true;
            callResult2.value = r1;
        }
        callScope.getCallResult();
        return booleanRef.element;
    }
}
